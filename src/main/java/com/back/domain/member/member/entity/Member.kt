package com.back.domain.member.member.entity;

import com.back.global.jpa.entity.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity

@Entity
class Member(
    @Column(unique = true)
    val username : String,
    val password : String,
    val nickname : String
) : BaseEntity()