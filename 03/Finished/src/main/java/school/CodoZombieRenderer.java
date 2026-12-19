package school;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Zombie;

public class CodoZombieRenderer extends ZombieRenderer {
    private static final ResourceLocation TEXTURE =
        new ResourceLocation("codomod", "textures/entity/codo_zombie.png");

    public CodoZombieRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(Zombie zombie) {
        return TEXTURE;
    }
}
