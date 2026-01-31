package com.company.bdocrafting.view.charactersinventory

import com.company.bdocrafting.entity.CharactersInventory
import com.company.bdocrafting.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.EditedEntityContainer
import io.jmix.flowui.view.StandardDetailView
import io.jmix.flowui.view.ViewController
import io.jmix.flowui.view.ViewDescriptor

@Route(value = "characters-inventories/:id", layout = MainView::class)
@ViewController(id = "CharactersInventory.detail")
@ViewDescriptor(path = "characters-inventory-detail-view.xml")
@EditedEntityContainer("charactersInventoryDc")
class CharactersInventoryDetailView : StandardDetailView<CharactersInventory>() {
}