package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.RefreshToken;
import com.example.demo.entity.UserInfo;
@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
 Optional<RefreshToken> findByToken(String token);
 Optional<RefreshToken> findByUser(UserInfo user);
 void deleteByUser(UserInfo user);

}
