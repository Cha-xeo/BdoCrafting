package com.company.bdocrafting.view.recipesoutput

import com.company.bdocrafting.entity.RecipesOutput
import com.company.bdocrafting.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.*


@Route(value = "recipes-outputs", layout = MainView::class)
@ViewController(id = "RecipesOutput.list")
@ViewDescriptor(path = "recipes-output-list-view.xml")
@LookupComponent("recipesOutputsDataGrid")
@DialogMode(width = "64em")
class RecipesOutputListView : StandardListView<RecipesOutput>() {
}