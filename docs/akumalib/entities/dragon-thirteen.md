# Dragon Number Thirteen

`DragonThirteenModel` is the red dragon of Punk Hazard, ready to draw: standing on its four legs, a heavy pear-shaped body with a cream ringed belly, a short thick neck, a big low head with cream horns, bat wings spread over the shoulders, black spikes from the skull to the tail and a long tail that rises in a curve. It is built like a vanilla mob: 51 boxes, the roundness, scales and wing fingers painted in the texture. It is a model only: the library ships no entity for it. Your addon draws it from its own renderer, on whatever entity it likes.

| What | Value |
|---|---|
| Class | `com.inovactio.akumalib.client.models.DragonThirteenModel<T extends Entity>` |
| Layer | `DragonThirteenModel.LAYER_LOCATION` (`akumalib:dragon_thirteen#main`), registered by AkumaLib |
| Texture | `DragonThirteenModel.TEXTURE` (`akumalib:textures/entity/dragon_thirteen.png`) |
| Height at rest | `DragonThirteenModel.HEIGHT_PX` = 68 model pixels, ground to the top of the head and horns (the wings reach about as high) |
| Texture size | 256 x 320 declared, 2 texels per model pixel |
| Render type | `RenderType.entityTranslucent` by default |

## Drawing it

Bake the layer once, then scale the model to the height you want. The model's ground is at y = 24, like any vanilla mob, so the usual `scale(-1, -1, 1)` and `translate(0, -1.501, 0)` put its feet on the entity's position.

```java title="MyDragonRenderer.java"
public class MyDragonRenderer extends EntityRenderer<MyDragonEntity> {
    private final DragonThirteenModel<MyDragonEntity> model;

    public MyDragonRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
        this.model = new DragonThirteenModel<>(ctx.bakeLayer(DragonThirteenModel.LAYER_LOCATION));
    }

    @Override
    public void render(MyDragonEntity dragon, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light) {
        pose.pushPose();
        pose.mulPose(Axis.YP.rotationDegrees(180.0F - dragon.getYRot()));
        float s = dragon.getBbHeight() * 16.0F / DragonThirteenModel.HEIGHT_PX;   // as tall as the entity's box
        pose.scale(s, s, s);
        pose.scale(-1.0F, -1.0F, 1.0F);
        pose.translate(0.0F, -1.501F, 0.0F);
        this.model.roar = dragon.roarWeight(partialTick);       // 0 to 1, your own values
        this.model.strike = dragon.strikeWeight(partialTick);
        this.model.setupAnim(dragon, 0, 0, dragon.tickCount + partialTick, 0, 0);
        this.model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityTranslucent(DragonThirteenModel.TEXTURE)),
                light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 0.55F);   // alpha < 1: a phantom
        pose.popPose();
        super.render(dragon, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(MyDragonEntity dragon) {
        return DragonThirteenModel.TEXTURE;
    }
}
```

Pass an alpha of 1 for a solid dragon. Under a lower alpha the faces of boxes that sit inside others show faintly through, as a ghost's would.

## Animation

The model moves on the age you give it alone (wings beating, tail swaying, breathing), plus two weights from 0 to 1:

| Field | Pose at 1 |
|---|---|
| `roar` | rears up, neck and head raised, jaw wide open, wings spread and held still |
| `strike` | the trunk, neck and head come down in front, jaw open |

Set the fields and call `setupAnim(entity, 0, 0, ageInTicks, 0, 0)`, or call `animate(age, roar, strike)` directly; neither reads the entity. Your code decides how the weights rise and fall (an ease in, a hold, an ease out); both at 0 is the idle pose.
