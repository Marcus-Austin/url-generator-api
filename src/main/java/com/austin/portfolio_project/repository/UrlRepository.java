package com.austin.portfolio_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.austin.portfolio_project.entity.UrlEntity;

public interface UrlRepository extends JpaRepository<UrlEntity, Long> {

    UrlEntity findByShortCode(String shortCode);

}
