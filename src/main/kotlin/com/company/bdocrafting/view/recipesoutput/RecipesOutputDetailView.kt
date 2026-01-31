package com.company.bdocrafting.view.recipesoutput

import com.company.bdocrafting.entity.RecipesOutput
import com.company.bdocrafting.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.EditedEntityContainer
import io.jmix.flowui.view.StandardDetailView
import io.jmix.flowui.view.ViewController
import io.jmix.flowui.view.ViewDescriptor

@Route(value = "recipes-outputs/:id", layout = MainView::class)
@ViewController(id = "RecipesOutput.detail")
@ViewDescriptor(path = "recipes-output-detail-view.xml")
@EditedEntityContainer("recipesOutputDc")
class RecipesOutputDetailView : StandardDetailView<RecipesOutput>() {
}