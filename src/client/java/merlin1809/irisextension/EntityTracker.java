package merlin1809.irisextension;

import java.util.Comparator;
import java.util.List;

import org.joml.Vector3f;
import org.joml.Vector4f;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.player.Player;

public class EntityTracker {
    private static List<Entity> nearestSwimmingEntities = List.of();

    public static void update() {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;

        if (minecraft.level == null || player == null) {
            nearestSwimmingEntities = List.of();
            return;
        }

        nearestSwimmingEntities = getNearestSwimmingEntities(minecraft.level, player.position(), 20.0, 10);
    }

    public static List<Entity> getNearestSwimmingEntities(Level level, Vec3 center, double radius, int count) {
		AABB box = new AABB(center, center).inflate(radius);
        Player player = Minecraft.getInstance().player;

		return level.getEntitiesOfClass(Entity.class, box).stream()
				.filter(e -> e.distanceToSqr(center) <= radius * radius)
				.filter(e -> e.isInShallowWater())
                .filter(e -> e != player)
                .filter(e -> e.getControllingPassenger() != player)
				.sorted(Comparator.comparingDouble(e -> e.distanceToSqr(center)))
				.limit(count)
				.toList();
	}

    public static Vector4f getRelativeSwimmingPos(int index) {
        List<Entity> list = nearestSwimmingEntities;
        if (index >= list.size()) return new Vector4f(0.0f);

        Entity entity = list.get(index);
        if (!entity.canInteractWithLevel()) return new Vector4f(0.0f);

        Minecraft mc = Minecraft.getInstance();
        float partialTick = mc.getDeltaTracker().getGameTimeDeltaPartialTick(false);

        Vec3 interpolated = entity.getPosition(partialTick);
        Vector3f pos = interpolated.subtract(mc.gameRenderer.mainCamera().position()).toVector3f();

        Vec3 prevPos = new Vec3(entity.xo, entity.yo, entity.zo);
        double blocksPerSecond = entity.position().subtract(prevPos).length() * entity.level().tickRateManager().tickrate();

        pos.y = (float) blocksPerSecond;

        return new Vector4f(pos, entity.getBbWidth());
    }
}
