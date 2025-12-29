package com.template.sb.modules.auth.infrastructure.persistence.repositories.jpa;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.template.sb.modules.auth.infrastructure.persistence.entities.UserEntity;

public interface JpaUserRepository extends JpaRepository<UserEntity, UUID> {

}
