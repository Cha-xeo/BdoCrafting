package com.company.bdocrafting.view.user1

import com.company.bdocrafting.entity.User1
import com.company.bdocrafting.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.EditedEntityContainer
import io.jmix.flowui.view.StandardDetailView
import io.jmix.flowui.view.ViewController
import io.jmix.flowui.view.ViewDescriptor

@Route(value = "user1s/:id", layout = MainView::class)
@ViewController(id = "User1.detail")
@ViewDescriptor(path = "user1-detail-view.xml")
@EditedEntityContainer("user1Dc")
class User1DetailView : StandardDetailView<User1>() {
}