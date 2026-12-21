
package br.com.nfseflip.modules.company.repository;

import br.com.nfseflip.modules.company.entity.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface CompanyRepository
        extends JpaRepository<CompanyEntity, UUID> {

 List<CompanyEntity> findAllByOrganizationId(UUID organizationId);

 boolean existsByOrganizationIdAndCnpj(
         UUID organizationId,
         String cnpj
 );
}




//package br.com.nfseflip.modules.company.repository;
//import br.com.nfseflip.modules.company.entity.CompanyEntity;
//import org.springframework.data.jpa.repository.JpaRepository;
//import java.util.*;
//public interface CompanyRepository extends JpaRepository<CompanyEntity,UUID> {
// List<CompanyEntity> findAllByOrganizationId(UUID organizationId);
//}
