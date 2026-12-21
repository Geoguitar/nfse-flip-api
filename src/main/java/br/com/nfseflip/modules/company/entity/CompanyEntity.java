
package br.com.nfseflip.modules.company.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "companies",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_company_org_cnpj",
                columnNames = {"organization_id", "cnpj"}
        )
)
public class CompanyEntity {

 @Id
 private UUID id;

 @Column(name = "organization_id", nullable = false)
 private UUID organizationId;

 @Column(nullable = false, length = 14)
 private String cnpj;

 @Column(nullable = false, length = 200)
 private String legalName;

 @Column(nullable = false)
 private boolean active = true;

 @Column(name = "created_at", nullable = false)
 private Instant createdAt = Instant.now();

 protected CompanyEntity() {
 }

 public CompanyEntity(UUID organizationId, String cnpj, String legalName) {
  this.id = UUID.randomUUID();
  this.organizationId = organizationId;
  this.cnpj = cnpj;
  this.legalName = legalName;
  this.active = true;
  this.createdAt = Instant.now();
 }

 public UUID getId() {
  return id;
 }

 public UUID getOrganizationId() {
  return organizationId;
 }

 public String getCnpj() {
  return cnpj;
 }

 public String getLegalName() {
  return legalName;
 }

 public boolean isActive() {
  return active;
 }

 public Instant getCreatedAt() {
  return createdAt;
 }
}




//package br.com.nfseflip.modules.company.entity;
//import jakarta.persistence.*;
//import java.time.Instant;
//import java.util.UUID;
//
//@Entity
//@Table(name="companies", uniqueConstraints=@UniqueConstraint(name="uk_company_org_cnpj",columnNames={"organization_id","cnpj"}))
//public class CompanyEntity {
// @Id
// private UUID id;
// @Column(name="organization_id",nullable=false)
// private UUID organizationId;
// @Column(nullable=false,length=14)
// private String cnpj;
// @Column(nullable=false,length=200)
// private String legalName;
// @Column(nullable=false)
// private boolean active=true;
// @Column(name="created_at",nullable=false)
// private Instant createdAt=Instant.now();
// protected CompanyEntity(){
//
// }
// public UUID getId(){return id;
// }
// public UUID getOrganizationId(){
//  return organizationId;
// }
// public String getCnpj(){
//  return cnpj;
// }
// public String getLegalName(){
//  return legalName;
// }
// public boolean isActive(){
//  return active;
// }
//}
