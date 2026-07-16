package com.back.domain.member.member.entity

import com.back.global.jpa.entity.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity

@Entity
open class Member(
    username: String,
    password: String,
    nickname: String
) : BaseEntity() {
    @Column(unique = true)
    val username: String = username

    var password: String = password
        protected set

    var nickname: String = nickname
        protected set

    fun modify(password: String, nickname: String) {
        require(password.isNotBlank()) { "password cannot be blank." }
        require(nickname.isNotBlank()) { "nickname cannot be blank." }
        this.password = password
        this.nickname = nickname
    }
}