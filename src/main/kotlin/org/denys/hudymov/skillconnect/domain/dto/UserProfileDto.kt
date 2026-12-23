package org.denys.hudymov.skillconnect.domain.dto

import org.denys.hudymov.skillconnect.enums.AccountType

data class UserProfileDto(
    val displayName: String,
    val email: String,
    val accountType: AccountType
) {
}