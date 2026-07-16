package com.back.global.jpa.entity

import jakarta.persistence.*
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener


@MappedSuperclass // 엔티티의 부모 클래스에는 이걸 달아야 한다.
@EntityListeners(AuditingEntityListener::class)
abstract class BaseEntity(
) {

    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int = 0
        protected set

    @field:CreatedDate
    lateinit var createDate: java.time.LocalDateTime
        protected set

    @field:LastModifiedDate
    lateinit var modifyDate: java.time.LocalDateTime
        protected set
}