package com.model;

import javax.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long studentId;

    @Column(name = "student_name", length = 100, unique = true)
    private String name;
    @Column(name = "student_collage",length = 200,unique = true)
    private String collage;
    private String phone;
    private String fathername;
    private boolean active;
    @Lob
    private String about;
}
