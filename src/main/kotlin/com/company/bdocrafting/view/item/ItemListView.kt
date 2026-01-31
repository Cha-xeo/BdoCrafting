package com.company.bdocrafting.view.item

import com.company.bdocrafting.entity.Item
import com.company.bdocrafting.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.*


@Route(value = "items", layout = MainView::class)
@ViewController(id = "Item.list")
@ViewDescriptor(path = "item-list-view.xml")
@LookupComponent("itemsDataGrid")
@DialogMode(width = "64em")
class ItemListView : StandardListView<Item>() {
}