package com.practice.practice.model;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Twitter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String UserName;

    @Column(length = 500)
    private String SentMessage;

    private LocalDateTime sentAt;



}
