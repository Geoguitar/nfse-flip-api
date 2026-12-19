package br.com.nfsecloud.modules.synchronization.repository;
import br.com.nfsecloud.modules.synchronization.entity.SyncJobEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
public interface SyncJobRepository extends JpaRepository<SyncJobEntity,UUID>{}
