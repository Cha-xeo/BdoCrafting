package com.company.bdocrafting.view.user1

import com.company.bdocrafting.entity.User1
import com.company.bdocrafting.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.*


@Route(value = "user1s", layout = MainView::class)
@ViewController(id = "User1.list")
@ViewDescriptor(path = "user1-list-view.xml")
@LookupComponent("user1sDataGrid")
@DialogMode(width = "64em")
class User1ListView : StandardListView<User1>() {
}