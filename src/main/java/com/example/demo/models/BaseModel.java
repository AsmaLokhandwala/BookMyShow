package com.example.demo.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;

@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public class BaseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Auto increment
    private int id;

    @CreatedDate
    @Temporal(TemporalType.DATE)   // to update it automatically
    private Date createdAt;

    @LastModifiedDate
    @Temporal(TemporalType.DATE)  // to update it automatically
    private Date lastModifiedAt;
}

/*
No need to create this model in db so no annottation @Entity
 */