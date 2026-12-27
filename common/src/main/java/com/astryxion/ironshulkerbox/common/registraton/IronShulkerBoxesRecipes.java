package com.astryxion.ironshulkerbox.common.registraton;

import com.astryxion.ironshulkerbox.IronShulkerBoxes;
import com.astryxion.ironshulkerbox.common.recipes.IronShulkerBoxCraftingRecipe;
import com.astryxion.ironshulkerbox.common.recipes.IronShulkerBoxesColoringRecipe;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class IronShulkerBoxesRecipes {

  public static RecipeSerializer<IronShulkerBoxesColoringRecipe> SHULKER_BOX_COLORING;
  public static RecipeSerializer<IronShulkerBoxCraftingRecipe> SHULKER_BOX_CRAFTING;

  static {
    IronShulkerBoxes.registerFabric();
  }

  public static void registerFabric() {
    SHULKER_BOX_COLORING = Registry.register(
        BuiltInRegistries.RECIPE_SERIALIZER,
        Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "shulker_box_coloring"),
        new RecipeSerializer<>(IronShulkerBoxesColoringRecipe.MAP_CODEC, IronShulkerBoxesColoringRecipe.STREAM_CODEC));

    SHULKER_BOX_CRAFTING = Registry.register(
        BuiltInRegistries.RECIPE_SERIALIZER,
        Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "shulker_box_crafting"),
        new RecipeSerializer<>(IronShulkerBoxCraftingRecipe.CODEC, IronShulkerBoxCraftingRecipe.STREAM_CODEC));
  }

  @SuppressWarnings("unchecked")
  public static void bindFromRegistry() {
    SHULKER_BOX_COLORING = (RecipeSerializer<IronShulkerBoxesColoringRecipe>) BuiltInRegistries.RECIPE_SERIALIZER.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "shulker_box_coloring"));
    SHULKER_BOX_CRAFTING = (RecipeSerializer<IronShulkerBoxCraftingRecipe>) BuiltInRegistries.RECIPE_SERIALIZER.getValue(Identifier.fromNamespaceAndPath(IronShulkerBoxes.MODID, "shulker_box_crafting"));
  }
}
