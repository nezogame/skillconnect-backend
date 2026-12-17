package org.denys.hudymov.skillconnect.mapper

import org.denys.hudymov.skillconnect.domain.dto.UserProfileDto
import org.denys.hudymov.skillconnect.persistance.entities.UserProfile
import org.mapstruct.Mapper

@Mapper(componentModel = "spring")
interface UserProfileMapper {

    fun userProfileToUserProfileDto(user: UserProfile): UserProfileDto

    fun userProfileDtoToUserProfile(user: UserProfileDto): UserProfile
}