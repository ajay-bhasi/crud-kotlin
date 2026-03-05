package com.akb.crud.service

import com.akb.crud.dto.CreateUserRequest
import com.akb.crud.dto.UpdateUserRequest
import com.akb.crud.dto.UserDto
import com.akb.crud.mapper.toDto
import com.akb.crud.mapper.toEntity
import com.akb.crud.repository.UserRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

import com.akb.crud.exception.ResourceNotFoundException

@Service
class UserService(
    private val repository: UserRepository
) {

    private val log = LoggerFactory.getLogger(javaClass)

    fun create(request: CreateUserRequest): UserDto {
        log.info("Creating user with email: {}", request.email)
        return repository.save(request.toEntity()).toDto()
    }

    fun getAll(): List<UserDto> =
        repository.findAll().map { it.toDto() }

    fun getById(id: Long): UserDto =
        repository.findById(id)
            .orElseThrow { ResourceNotFoundException("User not found with id $id") }
            .toDto()

    fun update(id: Long, request: UpdateUserRequest): UserDto {
        val user = repository.findById(id)
            .orElseThrow { ResourceNotFoundException("User not found with id $id") }

        user.name = request.name
        user.email = request.email
        user.age = request.age

        log.info("Updating user id: {}", id)
        return repository.save(user).toDto()
    }

    fun delete(id: Long) {
        val user = repository.findById(id)
            .orElseThrow { ResourceNotFoundException("User not found with id $id") }

        repository.delete(user)
        log.info("Deleted user id: {}", id)
    }
}