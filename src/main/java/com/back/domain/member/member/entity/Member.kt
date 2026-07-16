package com.back.domain.member.member.entity

import com.back.global.jpa.entity.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity

@Entity
class Member(
    username: String,

    var password: String,

    var nickname: String
) : BaseEntity() {
    @field:Column(unique = true)
    var username: String = username
    protected set
}