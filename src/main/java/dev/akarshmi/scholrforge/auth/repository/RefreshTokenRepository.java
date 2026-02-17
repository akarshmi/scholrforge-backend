package dev.akarshmi.scholrforge.auth.repository;

import dev.akarshmi.scholrforge.auth.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, UUID> {
}
