package com.company.bdocrafting.view.charactersinventory

import com.company.bdocrafting.entity.CharactersInventory
import com.company.bdocrafting.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.*


@Route(value = "characters-inventories", layout = MainView::class)
@ViewController(id = "CharactersInventory.list")
@ViewDescriptor(path = "characters-inventory-list-view.xml")
@LookupComponent("charactersInventoriesDataGrid")
@DialogMode(width = "64em")
class CharactersInventoryListView : StandardListView<CharactersInventory>() {
}