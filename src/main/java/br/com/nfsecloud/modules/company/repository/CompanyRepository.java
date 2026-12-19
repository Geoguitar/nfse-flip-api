package br.com.nfsecloud.modules.company.repository;
import br.com.nfsecloud.modules.company.entity.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface CompanyRepository extends JpaRepository<CompanyEntity,UUID> {
 List<CompanyEntity> findAllByOrganizationId(UUID organizationId);
}
