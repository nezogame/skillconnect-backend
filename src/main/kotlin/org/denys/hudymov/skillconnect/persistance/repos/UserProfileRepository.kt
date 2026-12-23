package org.denys.hudymov.skillconnect.persistance.repos

import org.denys.hudymov.skillconnect.persistance.entities.UserProfile
import org.springframework.data.jpa.repository.JpaRepository

interface UserProfileRepository : JpaRepository<UserProfile, Long> {
    fun findByKeycloakSubject(keycloakSubject: String): UserProfile?
}