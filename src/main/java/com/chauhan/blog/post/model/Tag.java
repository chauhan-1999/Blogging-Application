package com.chauhan.blog.post.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "tags", uniqueConstraints = @UniqueConstraint(name="uk_tags_name", columnNames="name"))
@Getter
@Setter
public class Tag {
    @Id
    @GeneratedValue
    private UUID id;
    @Column(nullable=false, length=50) private String name;
}
