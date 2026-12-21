
package br.com.nfseflip.modules.company.api;

import br.com.nfseflip.modules.company.entity.CompanyEntity;
import br.com.nfseflip.modules.company.repository.CompanyRepository;
import br.com.nfseflip.modules.company.service.CompanyService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/companies")
public class CompanyController {

 private final CompanyRepository repository;
 private final CompanyService service;

 public CompanyController(
         CompanyRepository repository,
         CompanyService service) {
  this.repository = repository;
  this.service = service;
 }

 public record CreateCompanyRequest(
         @NotNull UUID organizationId,
         @NotBlank @Size(max = 18) String cnpj,
         @NotBlank @Size(max = 200) String legalName
 ) {}

 @PostMapping
 public ResponseEntity<Map<String, Object>> create(
         @RequestBody @Valid CreateCompanyRequest request,
         Authentication authentication) {

  CompanyEntity company = service.create(
          request.organizationId(),
          request.cnpj(),
          request.legalName(),
          authentication.getName()
  );

  URI location = ServletUriComponentsBuilder
          .fromCurrentRequest()
          .path("/{id}")
          .buildAndExpand(company.getId())
          .toUri();

  return ResponseEntity.created(location).body(
          Map.of(
                  "id", company.getId(),
                  "organizationId", company.getOrganizationId(),
                  "cnpj", company.getCnpj(),
                  "legalName", company.getLegalName(),
                  "active", company.isActive()
          )
  );
 }

 @GetMapping("/{id}")
 public Map<String, Object> get(@PathVariable UUID id) {
  var c = repository.findById(id).orElseThrow(
          () -> new java.util.NoSuchElementException(
                  "Empresa não encontrada"
          )
  );

  return Map.of(
          "id", c.getId(),
          "organizationId", c.getOrganizationId(),
          "cnpj", c.getCnpj(),
          "legalName", c.getLegalName(),
          "active", c.isActive()
  );
 }
}



//package br.com.nfseflip.modules.company.api;
//import br.com.nfseflip.modules.company.repository.CompanyRepository;
//import org.springframework.web.bind.annotation.*;
//import java.util.*;
//
//@RestController @RequestMapping("/api/v1/companies")
//public class CompanyController {
// private final CompanyRepository repository;
//
// public CompanyController(CompanyRepository repository){
//  this.repository=repository;
// }
//
// @GetMapping("/{id}")
// public Map<String,Object> get(@PathVariable UUID id){
//  var c=repository.findById(id).orElseThrow(()->new NoSuchElementException("Empresa não encontrada")
//  );
//  return Map.of("id",c.getId(),"organizationId",c.getOrganizationId(),"cnpj",c.getCnpj(),"legalName",c.getLegalName(),"active",c.isActive());
// }
//}
