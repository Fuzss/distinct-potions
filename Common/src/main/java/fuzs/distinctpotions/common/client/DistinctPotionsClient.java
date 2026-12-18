package fuzs.distinctpotions.common.client;

import fuzs.distinctpotions.common.client.renderer.item.properties.conditional.PotionType;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v1.context.BuiltInClientContentContext;
import net.minecraft.client.core.registries.ClientRegistries;

public class DistinctPotionsClient implements ClientModConstructor {

    @Override
    public void onRegisterBuiltInClientContent(BuiltInClientContentContext context) {
        context.register(ClientRegistries.SELECT_ITEM_MODEL_PROPERTY_TYPE, "potion_type", PotionType.TYPE);
    }
}
