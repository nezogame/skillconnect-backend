package org.denys.hudymov.skillconnect.api.controller

import org.denys.hudymov.skillconnect.domain.dto.UserProfileDto
import org.denys.hudymov.skillconnect.mapper.UserProfileMapper
import org.denys.hudymov.skillconnect.servise.UserProfileService
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController


@RestController
class MeController(
    private val userProfileService: UserProfileService,
    private val userProfileMapper: UserProfileMapper,
) {
    @GetMapping("/me")
    fun getGreeting(@AuthenticationPrincipal jwt: Jwt): ResponseEntity<UserProfileDto> {
        val user = userProfileService.findUserOrCreate(jwt);

        return ResponseEntity.ok()
            .body(user?.let { userProfileMapper.userProfileToUserProfileDto(it) })
    }
}