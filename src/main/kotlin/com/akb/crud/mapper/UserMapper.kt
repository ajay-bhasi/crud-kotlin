package com.akb.crud.mapper

import com.akb.crud.dto.CreateUserRequest
import com.akb.crud.dto.UserDto
import com.akb.crud.entity.User

fun User.toDto() = UserDto(
    id = this.id!!,
    name = this.name,
    email = this.email,
    age = this.age
)

fun CreateUserRequest.toEntity() = User(
    name = this.name,
    email = this.email,
    age = this.age
)