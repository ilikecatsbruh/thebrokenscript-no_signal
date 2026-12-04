package dev.nosignal.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import dev.nosignal.event.EventScheduler;
import dev.nosignal.event.GameEvent;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

public final class NoSignalCommands {
    private NoSignalCommands() {}

    public static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("nosignal")
                .requires(source -> source.hasPermission(2))
                .then(Commands.literal("list").executes(context -> {
                    String ids = String.join(", ", EventScheduler.events().stream().map(GameEvent::id).toList());
                    context.getSource().sendSuccess(() -> Component.literal("No Signal events: " + ids), false);
                    return 1;
                }))
                .then(Commands.literal("trigger")
                        .then(Commands.argument("event", StringArgumentType.word())
                                .executes(context -> {
                                    if (!(context.getSource().getEntity() instanceof ServerPlayer player)) {
                                        context.getSource().sendFailure(Component.literal(
                                                "From console, specify a target player: /nosignal trigger <event> <player>"));
                                        return 0;
                                    }
                                    return trigger(context.getSource(), StringArgumentType.getString(context, "event"), player);
                                })
                                .then(Commands.argument("player", EntityArgument.player())
                                        .executes(context -> trigger(context.getSource(),
                                                StringArgumentType.getString(context, "event"),
                                                EntityArgument.getPlayer(context, "player")))))));
    }

    private static int trigger(net.minecraft.commands.CommandSourceStack source, String id, ServerPlayer target) {
        GameEvent gameEvent = EventScheduler.find(id);
        if (gameEvent == null) {
            source.sendFailure(Component.literal("Unknown No Signal event: " + id));
            return 0;
        }
        if (!EventScheduler.eligible(target)) {
            source.sendFailure(Component.literal("That player is excluded by No Signal settings."));
            return 0;
        }
        if (gameEvent.weight() <= 0) {
            source.sendFailure(Component.literal("That event is disabled in the No Signal config."));
            return 0;
        }
        gameEvent.execute(target);
        source.sendSuccess(() -> Component.literal("Triggered " + id + " for "
                + target.getGameProfile().getName()), false);
        return 1;
    }
}
