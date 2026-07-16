package com.back.domain.post.post.entity

import com.back.domain.member.member.entity.Member
import com.back.global.jpa.entity.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.ManyToOne

@Entity
class Post(
    author: Member,
    title: String,
    content: String
) : BaseEntity() {

    @ManyToOne(fetch = FetchType.LAZY)
    val author: Member = author

    var title: String = title
        protected set

    @Column(columnDefinition = "TEXT")
    var content: String = content
        protected set

    fun modify(title: String, content: String) {
        require(title.isNotBlank()) { "title cannot be blank" }
        require(content.isNotBlank()) { "content cannot be blank" }
        this.title = title
        this.content = content
    }
}