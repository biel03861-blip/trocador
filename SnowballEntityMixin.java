package br.com.trocador.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SnowballEntity.class)
public abstract class SnowballEntityMixin {
    @Inject(method = "onEntityHit", at = @At("HEAD"))
    private void trocador$swapPlayers(EntityHitResult hit, CallbackInfo ci) {
        SnowballEntity snowball = (SnowballEntity) (Object) this;
        if (snowball.getWorld().isClient()) return;

        var stack = ((ThrownItemEntity) (Object) this).getStack();
        if (!stack.hasCustomName() || !"Trocador".equals(stack.getName().getString())) return;

        Entity owner = ((ProjectileEntity) (Object) this).getOwner();
        Entity target = hit.getEntity();
        if (!(owner instanceof PlayerEntity) || !(target instanceof PlayerEntity)) return;
        if (owner == target || owner.getWorld() != target.getWorld()) return;

        double ownerX = owner.getX();
        double ownerY = owner.getY();
        double ownerZ = owner.getZ();
        double targetX = target.getX();
        double targetY = target.getY();
        double targetZ = target.getZ();

        owner.requestTeleport(targetX, targetY, targetZ);
        target.requestTeleport(ownerX, ownerY, ownerZ);
    }
}
