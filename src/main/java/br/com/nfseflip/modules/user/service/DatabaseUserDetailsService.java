package br.com.nfseflip.modules.user.service;
import br.com.nfseflip.modules.user.repository.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class DatabaseUserDetailsService implements UserDetailsService {

 private final UserRepository repository;
 public DatabaseUserDetailsService(UserRepository repository){
  this.repository=repository;
 }

 @Override
 public UserDetails loadUserByUsername(String username) {
  var u=repository.findByEmailIgnoreCase(username).orElseThrow(()->new UsernameNotFoundException("Usuário não encontrado")
  );
  return User.withUsername(u.getEmail()).password(u.getPasswordHash()).authorities("ROLE_USER").disabled(!u.isActive()).build();
 }
}
