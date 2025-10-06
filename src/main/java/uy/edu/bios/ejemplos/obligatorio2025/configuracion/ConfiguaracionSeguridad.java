package uy.edu.bios.ejemplos.obligatorio2025.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.expression.WebExpressionAuthorizationManager;

@Configuration
@EnableWebSecurity

public class ConfiguaracionSeguridad {
    

@Bean
public PasswordEncoder PasswordEncoder(){

return new BCryptPasswordEncoder();
}
  

 /* @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(autorize -> autorize
                
                .requestMatchers("/", "/postulantes/registro", "/areas/listado").permitAll()
                
               
                .requestMatchers("/ofertas/listado", "/ofertas/detalle/**").access(new WebExpressionAuthorizationManager("isAnonymous() or hasAuthority('POSTULANTE')"))
                
                .requestMatchers("/ofertas/postular/**", "/ofertas/cancelar-postulacion/**").hasAnyAuthority("POSTULANTE")
                
                .requestMatchers("/micuenta/editar", "/micuenta/eliminar").hasAnyAuthority("POSTULANTE")

                
                .requestMatchers("/ofertas/agregar", "/ofertas/modificar/**", "/ofertas/eliminar/**").hasAnyAuthority("CLIENTE")
                .requestMatchers("/ofertas/postulantes/**", "/postulantes/cv/**").hasAnyAuthority("CLIENTE")

                
                .requestMatchers("/areas/**").hasAnyAuthority("CONSULTOR")
                .requestMatchers("/clientes/agregar", "/clientes/modificar/**", "/clientes/baja-logica/**", "/clientes/listado/**").hasAnyAuthority("CONSULTOR")

                
                .requestMatchers("/consultores/**").hasAnyAuthority("ADMIN") 
                
                
                .anyRequest().authenticated()
            )
            .formLogin(login -> login
                .permitAll());
           

        return http.build();
    }

    @Bean
    public WebSecurityCustomizer webSecurityCustomizer(){
        return (web) -> web.ignoring()
        // Rutas para recursos estáticos (CSS, imágenes, scripts, etc.)
        .requestMatchers("/css/**", "/js/**", "/imagenes/**", "/recursos-estaticos/**");
    } */
}