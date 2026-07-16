package com.back.global.jpa.entity

import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate


@jakarta.persistence.MappedSuperclass // 엔티티의 부모 클래스에는 이걸 달아야 한다.
abstract class BaseEntity {
    @jakarta.persistence.Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id = 0

    @CreatedDate
    private val createDate: java.time.LocalDateTime? = null

    @LastModifiedDate
    private val modifyDate: java.time.LocalDateTime? = null
}