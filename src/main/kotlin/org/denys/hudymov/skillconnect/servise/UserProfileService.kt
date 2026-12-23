package org.denys.hudymov.skillconnect.servise

import jakarta.transaction.Transactional
import org.denys.hudymov.skillconnect.persistance.entities.UserProfile
import org.denys.hudymov.skillconnect.persistance.repos.UserProfileRepository
import org.springframework.security.oauth2.core.oidc.StandardClaimNames
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.stereotype.Service

@Service
class UserProfileService(
    private val userRepo: UserProfileRepository
) {
    @Transactional
    fun findUserOrCreate(jwt: Jwt): UserProfile? {
        val subject = jwt.subject ?: return null

        val name = jwt.getClaimAsString(StandardClaimNames.NAME)
            ?: jwt.getClaimAsString(StandardClaimNames.PREFERRED_USERNAME)
        val email = jwt.getClaimAsString(StandardClaimNames.EMAIL)

        userRepo.findByKeycloakSubject(subject)?.let {
            it.email = email
            it.displayName = name

            return it
        }

        val newUser = UserProfile(
            keycloakSubject = subject,
        ).apply {
            this.email = email
            this.displayName = name
        }

        return userRepo.save(newUser)
    }
}