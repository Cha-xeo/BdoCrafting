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
@Table(name = "users")
@Entity
open class User1 {
    @Column(name = "`idUser`", nullable = false)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var idUser: Int? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "`CreatedAt`", nullable = false)
    var createdAt: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "`DeletedAt`")
    var deletedAt: Date? = null

    @Column(name = "`Email`", nullable = false, unique = true, length = 45)
    var email: String? = null

    @Column(name = "`Pass_hash`", nullable = false, length = 256)
    var passHash: String? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "`UpdatedAt`")
    var updatedAt: Date? = null
}