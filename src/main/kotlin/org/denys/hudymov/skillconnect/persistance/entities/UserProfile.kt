package org.denys.hudymov.skillconnect.persistance.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.denys.hudymov.skillconnect.enums.AccountType
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes

@Entity
@Table(name = "user_profiles")
class UserProfile(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var email: String? = null,
    @Column(name = "keycloak_subject", nullable = false, unique = true)
    val keycloakSubject: String,
    @Column(name = "display_name")
    var displayName: String? = null,
    @Column(name = "account_type")
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    var accountType: AccountType? = AccountType.CUSTOMER,
)
