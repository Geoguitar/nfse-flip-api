package br.com.nfsecloud.modules.user.repository;
import br.com.nfsecloud.modules.user.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface UserRepository extends JpaRepository<UserEntity,UUID> { Optional<UserEntity> findByEmailIgnoreCase(String email); }
