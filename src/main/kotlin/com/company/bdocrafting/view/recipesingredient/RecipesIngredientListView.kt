package com.company.bdocrafting.view.recipesingredient

import com.company.bdocrafting.entity.RecipesIngredient
import com.company.bdocrafting.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.*


@Route(value = "recipes-ingredients", layout = MainView::class)
@ViewController(id = "RecipesIngredient.list")
@ViewDescriptor(path = "recipes-ingredient-list-view.xml")
@LookupComponent("recipesIngredientsDataGrid")
@DialogMode(width = "64em")
class RecipesIngredientListView : StandardListView<RecipesIngredient>() {
}