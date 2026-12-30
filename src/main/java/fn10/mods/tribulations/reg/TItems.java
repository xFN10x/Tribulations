package fn10.mods.tribulations.reg;

import fn10.mods.tribulations.content.items.HalberdItem;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.item.component.Weapon;
import oshi.util.tuples.Pair;

import java.util.function.Function;

import static fn10.mods.tribulations.Tribulations.id;
import static net.minecraft.world.item.Item.BASE_ATTACK_DAMAGE_ID;
import static net.minecraft.world.item.Item.BASE_ATTACK_SPEED_ID;

public class TItems {

    public static final Pair<Item, ResourceKey<Item>> HALBERD = make("halberd", HalberdItem::new,
            new Item.Properties()
                    .rarity(Rarity.EPIC)
                    .durability(1600)
                    .component(DataComponents.TOOL, MaceItem.createToolProperties())
                    .repairable(Items.HEAVY_CORE)
                    .component(DataComponents.ATTACK_RANGE, new AttackRange(2.0F, 5F, 2.0F, 7F, 0.125F, 0.5F))
                    .component(DataComponents.MINIMUM_ATTACK_CHARGE, 1.0F)
                    //.component(DataComponents.ATTACK_ANIMATION, )
                    .attributes(ItemAttributeModifiers.builder()
                            .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 7, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                            .add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, -3.0F, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                            .build())
                    .component(
                            DataComponents.ATTACK_ANIMATION,
                            new SwingAnimation(SwingAnimationType.STAB, 20)
                    )
                    .enchantable(15)
                    .component(DataComponents.WEAPON, new Weapon(1))
    );

    public static void reg() {

    }

    public static Pair<Item, ResourceKey<Item>> make(String id, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        ResourceKey<Item> key = create(id);
        return new Pair<>(register(key, itemFactory, settings), key);
    }

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        // Create the item instance.
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static ResourceKey<Item> create(String name) {
        // Create the item key.
        return ResourceKey.create(Registries.ITEM, id(name));
    }
}
