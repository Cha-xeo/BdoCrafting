package com.company.bdocrafting.view.character

import com.company.bdocrafting.entity.Character
import com.company.bdocrafting.view.main.MainView
import com.vaadin.flow.router.Route
import io.jmix.flowui.view.*


@Route(value = "characters", layout = MainView::class)
@ViewController(id = "Character_.list")
@ViewDescriptor(path = "character-list-view.xml")
@LookupComponent("charactersDataGrid")
@DialogMode(width = "64em")
class CharacterListView : StandardListView<Character>() {
}