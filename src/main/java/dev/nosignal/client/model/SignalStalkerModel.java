package dev.nosignal.client.model;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import dev.nosignal.NoSignal;
import dev.nosignal.entity.SignalStalkerEntity;

public final class SignalStalkerModel extends HierarchicalModel<SignalStalkerEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(NoSignal.MOD_ID, "signal_stalker"), "main");
    private final ModelPart root, body, head, leftArm, rightArm, leftLeg, rightLeg;

    public SignalStalkerModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        CubeDeformation thin = new CubeDeformation(0.0F);
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.0F, -13.0F, -1.5F, 6.0F, 17.0F, 3.0F, thin),
                PartPose.offset(0.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 5.0F, 4.0F, thin),
                PartPose.offset(0.0F, -12.0F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(0, 22).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 19.0F, 2.0F, thin),
                PartPose.offset(4.0F, -8.0F, 0.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(8, 22).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 19.0F, 2.0F, thin),
                PartPose.offset(-4.0F, -8.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(16, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 18.0F, 2.0F, thin),
                PartPose.offset(2.0F, 4.0F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(24, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 18.0F, 2.0F, thin),
                PartPose.offset(-2.0F, 4.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(SignalStalkerEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        head.yRot = netHeadYaw * ((float)Math.PI / 180F);
        head.xRot = headPitch * ((float)Math.PI / 180F);
        float swing = (float)Math.sin(limbSwing * 0.7F) * limbSwingAmount * 0.9F;
        leftArm.xRot = swing;
        rightArm.xRot = -swing;
        leftLeg.xRot = -swing;
        rightLeg.xRot = swing;
        body.zRot = (float)Math.sin(ageInTicks * 0.045F) * 0.025F;
    }
}
