package com.company.bdocrafting.view.item

import com.company.bdocrafting.entity.Item
import com.company.bdocrafting.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.EditedEntityContainer
import io.jmix.flowui.view.StandardDetailView
import io.jmix.flowui.view.ViewController
import io.jmix.flowui.view.ViewDescriptor

@Route(value = "items/:id", layout = MainView::class)
@ViewController(id = "Item.detail")
@ViewDescriptor(path = "item-detail-view.xml")
@EditedEntityContainer("itemDc")
class ItemDetailView : StandardDetailView<Item>() {
}