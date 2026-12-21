package br.com.nfseflip.shared.security;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

 private final JwtService jwt;
 private final UserDetailsService users;
 public JwtAuthFilter(JwtService jwt, UserDetailsService users) {
  this.jwt=jwt;
  this.users=users;
 }


// @Override
// protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
//         throws ServletException, IOException {
//  String h=req.getHeader("Authorization");
//  if (h != null && h.startsWith("Bearer ") && SecurityContextHolder.getContext().getAuthentication()==null) {
//   try {
//    var details=users.loadUserByUsername(jwt.subject(h.substring(7)));
//    var auth=new UsernamePasswordAuthenticationToken(details,null,details.getAuthorities());
//    auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(req));
//    SecurityContextHolder.getContext().setAuthentication(auth);
//   } catch (RuntimeException ignored) { SecurityContextHolder.clearContext(); }
//  }
//  chain.doFilter(req,res);
// }


 @Override
 protected void doFilterInternal(HttpServletRequest req,
                                 HttpServletResponse res,
                                 FilterChain chain) throws ServletException, IOException {

  String h = req.getHeader("Authorization");

  if (h != null && h.startsWith("Bearer ")
          && SecurityContextHolder.getContext().getAuthentication() == null) {
   try {
    String subject = jwt.subject(h.substring(7));
    System.out.println("JWT SUBJECT: " + subject);

    var details = users.loadUserByUsername(subject);

    var auth = new UsernamePasswordAuthenticationToken(
            details, null, details.getAuthorities());

    auth.setDetails(
            new WebAuthenticationDetailsSource().buildDetails(req));

    SecurityContextHolder.getContext().setAuthentication(auth);

    System.out.println("JWT AUTENTICADO COM SUCESSO");

   } catch (RuntimeException e) {
    System.out.println("ERRO AO VALIDAR JWT: " + e.getMessage());
    SecurityContextHolder.clearContext();
   }
  } else {
   System.out.println("AUTHORIZATION AUSENTE OU FORMATO INVALIDO");
  }

  chain.doFilter(req, res);
 }


}
