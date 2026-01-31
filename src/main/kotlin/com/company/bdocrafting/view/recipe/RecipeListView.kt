package com.company.bdocrafting.view.recipe

import com.company.bdocrafting.entity.Recipe
import com.company.bdocrafting.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.*


@Route(value = "recipes", layout = MainView::class)
@ViewController(id = "Recipe.list")
@ViewDescriptor(path = "recipe-list-view.xml")
@LookupComponent("recipesDataGrid")
@DialogMode(width = "64em")
class RecipeListView : StandardListView<Recipe>() {
}