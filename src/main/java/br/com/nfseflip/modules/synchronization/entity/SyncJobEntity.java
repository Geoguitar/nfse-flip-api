package br.com.nfseflip.modules.synchronization.entity;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name="sync_jobs")
public class SyncJobEntity {

 @Id
 private UUID id;
 @Column(name="company_id",nullable=false)
 private UUID companyId;
 @Column(nullable=false,length=30)
 private String status;
 @Column(name="sync_type",nullable=false,length=30)
 private String syncType;
 @Column(name="created_at",nullable=false)
 private Instant createdAt=Instant.now();

 protected SyncJobEntity(){

 }
 public UUID getId(){
  return id;
 }
 public UUID getCompanyId(){
  return companyId;
 }
 public String getStatus(){
  return status;
 }
}
