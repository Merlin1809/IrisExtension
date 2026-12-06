package merlin1809.irisextension.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.world.entity.projectile.FishingHook;

@Mixin(FishingHook.class)
public interface FishingHookMixin {
    @Accessor ("biting")
    boolean isBiting();

    @Accessor ("fishAngle")
    float getFishAngle();

    @Accessor ("timeUntilHooked")
    int getTimeUntilHooked();
}
