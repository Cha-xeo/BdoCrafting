package com.company.bdocrafting.entity

import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.data.DdlGeneration
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.Temporal
import jakarta.persistence.TemporalType
import java.util.Date

@DdlGeneration(value = DdlGeneration.DbScriptGenerationMode.DISABLED)
@JmixEntity
@Table(name = "items")
@Entity
open class Item {
    @Column(name = "`idItem`", nullable = false)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var idItem: Int? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "`CreatedAt`", nullable = false)
    var createdAt: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "`DeletedAt`")
    var deletedAt: Date? = null

    @Column(name = "`idRecipe`")
    var idRecipe: Int? = null

    @Column(name = "`ItemName`", length = 45)
    var itemName: String? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "`UpdatedAt`")
    var updatedAt: Date? = null
}