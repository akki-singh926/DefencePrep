package com.defenceprep.defenceprep_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "test_entity")

public class TestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}