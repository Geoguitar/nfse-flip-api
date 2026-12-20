package br.com.nfseflip.modules.company.api;
import br.com.nfseflip.modules.company.repository.CompanyRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/v1/companies")
public class CompanyController {
 private final CompanyRepository repository;

 public CompanyController(CompanyRepository repository){
  this.repository=repository;
 }

 @GetMapping("/{id}")
 public Map<String,Object> get(@PathVariable UUID id){
  var c=repository.findById(id).orElseThrow(()->new NoSuchElementException("Empresa não encontrada")
  );
  return Map.of("id",c.getId(),"organizationId",c.getOrganizationId(),"cnpj",c.getCnpj(),"legalName",c.getLegalName(),"active",c.isActive());
 }
}
