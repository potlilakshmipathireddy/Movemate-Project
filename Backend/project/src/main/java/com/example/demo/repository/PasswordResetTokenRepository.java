package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.PasswordResetToken;
import com.example.demo.entity.UserInfo;
@Repository
public interface PasswordResetTokenRepository  extends JpaRepository<PasswordResetToken , Long>{
 Optional<PasswordResetToken >findByToken(String token);
 Optional<PasswordResetToken> findByUser(UserInfo user);
 void deleteByuser(UserInfo user);
}
