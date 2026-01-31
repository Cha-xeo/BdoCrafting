package com.company.bdocrafting.entity

import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.data.DdlGeneration
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import jakarta.persistence.Temporal
import jakarta.persistence.TemporalType
import java.util.Date

@DdlGeneration(value = DdlGeneration.DbScriptGenerationMode.DISABLED)
@JmixEntity
@Table(name = "characters")
@Entity(name = "Character_")
open class Character {
    @Column(name = "`idCharacter`", nullable = false)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var idCharacter: Int? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "`CreatedAt`", nullable = false)
    var createdAt: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "`DeletedAt`")
    var deletedAt: Date? = null

    @JoinColumn(name = "`IdUser`", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    var idUser: User1? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "`UpdatedAt`")
    var updatedAt: Date? = null
}