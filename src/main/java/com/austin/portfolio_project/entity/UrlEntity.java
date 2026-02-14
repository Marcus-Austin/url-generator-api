package com.austin.portfolio_project.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "url")
public class UrlEntity {

    @Id
    @GeneratedValue
    private Long id;

    @Column(name = "main_url")
    private String mainUrl;
    
    @Column(name = "short_code")
    private String shortCode;



}
