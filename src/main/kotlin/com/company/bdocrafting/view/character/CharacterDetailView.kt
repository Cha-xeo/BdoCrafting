package com.company.bdocrafting.view.character

import com.company.bdocrafting.entity.Character
import com.company.bdocrafting.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.EditedEntityContainer
import io.jmix.flowui.view.StandardDetailView
import io.jmix.flowui.view.ViewController
import io.jmix.flowui.view.ViewDescriptor

@Route(value = "characters/:id", layout = MainView::class)
@ViewController(id = "Character_.detail")
@ViewDescriptor(path = "character-detail-view.xml")
@EditedEntityContainer("characterDc")
class CharacterDetailView : StandardDetailView<Character>() {
}