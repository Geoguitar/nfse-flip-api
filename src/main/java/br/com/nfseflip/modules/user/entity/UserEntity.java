//package br.com.nfseflip.modules.user.entity;
//import jakarta.persistence.*;
//import java.time.Instant;
//import java.util.UUID;
//
//@Entity @Table(name="users")
//public class UserEntity {
//
// @Id
// private UUID id;
//
// @Column(nullable=false, unique=true, length=180)
// private String email;
//
// @Column(name="password_hash", nullable=false)
// private String passwordHash;
//
// @Column(nullable=false)
// private boolean active=true;
//
// @Column(name="created_at", nullable=false)
// private Instant createdAt=Instant.now();
// protected UserEntity(){
//
// }
// public UUID getId(){
//  return id;
// }
// public String getEmail(){
//  return email;
// }
// public String getPasswordHash(){
//  return passwordHash;
// }
// public boolean isActive(){
//  return active;
// }
//}



package br.com.nfseflip.modules.user.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "users")
public class UserEntity {

 @Id
 private UUID id;

 @Column(nullable = false, unique = true, length = 180)
 private String email;

 @Column(name = "password_hash", nullable = false)
 private String passwordHash;

 @Column(nullable = false)
 private boolean active = true;

 @Column(name = "created_at", nullable = false)
 private Instant createdAt = Instant.now();

 protected UserEntity() {
 }

 public UserEntity(String email, String passwordHash) {
  this.id = UUID.randomUUID();
  this.email = email;
  this.passwordHash = passwordHash;
  this.active = true;
  this.createdAt = Instant.now();
 }

 public UUID getId() {
  return id;
 }

 public String getEmail() {
  return email;
 }

 public String getPasswordHash() {
  return passwordHash;
 }

 public boolean isActive() {
  return active;
 }

 public Instant getCreatedAt() {
  return createdAt;
 }
}
