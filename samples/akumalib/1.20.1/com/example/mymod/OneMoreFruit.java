package com.example.mymod;

import com.inovactio.akumalib.api.mixins.Protection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.pixelatedw.mineminenomi.entities.mobs.OPEntity;

// --8<-- [start:main]
@Mixin(value = OPEntity.class, remap = false)
public abstract class OneMoreFruit {

    @Protection("a marine keeps the fruit of the pirate it beat")
    @Inject(method = "initEntity", at = @At("TAIL"), require = 0)
    private void mymod$checked(CallbackInfo info) {
        // ...
    }
}
// --8<-- [end:main]
