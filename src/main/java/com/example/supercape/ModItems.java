package com.example.supercape;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.DamageResistant;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;

public final class ModItems {
    public static final ResourceKey<Item> RED_CAPE_KEY =
            ResourceKey.create(Registries.ITEM, SuperCape.id("red_cape"));

    /**
     * Same recipe as the elytra item, minus durability:
     *  - GLIDER component   -> lets the wearer fall-fly (elytra physics/animations)
     *  - EQUIPPABLE (chest) -> rendered through the "wings" layer, like the elytra
     *  - no MAX_DAMAGE      -> it can never break
     *  - DAMAGE_RESISTANT   -> immune to fire and lava as an item entity
     */
    public static final Item RED_CAPE = Registry.register(
            BuiltInRegistries.ITEM,
            RED_CAPE_KEY,
            new Item(new Item.Properties()
                    .setId(RED_CAPE_KEY)
                    .stacksTo(1)
                    .rarity(Rarity.EPIC)
                    .component(DataComponents.GLIDER, Unit.INSTANCE)
                    .component(DataComponents.DAMAGE_RESISTANT, new DamageResistant(DamageTypeTags.IS_FIRE))
                    .component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.CHEST)
                            .setEquipSound(SoundEvents.ARMOR_EQUIP_ELYTRA)
                            .setAsset(ResourceKey.create(EquipmentAssets.ROOT_ID, SuperCape.id("red_cape")))
                            .setDamageOnHurt(false)
                            .build())));

    public static void init() {
        // Loading this class registers the item.
    }

    private ModItems() {}
}
