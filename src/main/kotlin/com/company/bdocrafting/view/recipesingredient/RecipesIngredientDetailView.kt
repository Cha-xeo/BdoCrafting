package com.company.bdocrafting.view.recipesingredient

import com.company.bdocrafting.entity.RecipesIngredient
import com.company.bdocrafting.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.EditedEntityContainer
import io.jmix.flowui.view.StandardDetailView
import io.jmix.flowui.view.ViewController
import io.jmix.flowui.view.ViewDescriptor

@Route(value = "recipes-ingredients/:id", layout = MainView::class)
@ViewController(id = "RecipesIngredient.detail")
@ViewDescriptor(path = "recipes-ingredient-detail-view.xml")
@EditedEntityContainer("recipesIngredientDc")
class RecipesIngredientDetailView : StandardDetailView<RecipesIngredient>() {
}