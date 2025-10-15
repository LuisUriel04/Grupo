package uy.edu.bios.ejemplos.obligatorio2025.configuracion;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import uy.edu.bios.ejemplos.obligatorio2025.servicios.ServicioDetallesUsuario;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.expression.WebExpressionAuthorizationManager;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.security.web.authentication.logout.SimpleUrlLogoutSuccessHandler;
import org.springframework.security.core.Authentication; // ✅ ESTA ES LA CORRECTA
import org.springframework.web.servlet.FlashMap;
import org.springframework.web.servlet.FlashMapManager;
import org.springframework.web.servlet.support.SessionFlashMapManager;


@Configuration
@EnableWebSecurity
public class ConfiguaracionSeguridad {

  
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }





    /*  @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(autorize -> autorize
                .requestMatchers("/CSS/**").permitAll()
                .requestMatchers("/").permitAll()
                .requestMatchers("/postulantes/agregar", "/postulantes/agregar/**").permitAll()
               // .requestMatchers("/postulantes/registro", "/postulantes/registro/**").permitAll()
               .requestMatchers("/postulantes/**").permitAll() 
                .requestMatchers("/mioferta/anadirOferta").authenticated() 
                .requestMatchers("/clientes/agregar", "/clientes/modificar", "/clientes/eliminar").hasAnyAuthority("gerente")
                .requestMatchers("/clientes/**").hasAnyAuthority("consultor", "gerente")
<<<<<<< HEAD
                .requestMatchers("/consultor/**").hasAnyAuthority("gerente","consultor")
                .requestMatchers("/ofertas/agregar").hasAnyAuthority("cliente")
                .requestMatchers("/ofertas/**").hasAnyAuthority("cliente")
=======
                .requestMatchers("/consultor/**").hasAnyAuthority("gerente")
                .requestMatchers("/ofertas/postulantes/**").hasAnyAuthority("consultor", "gerente")
                .requestMatchers("/ofertas/vigentes/**").hasAnyAuthority("postulante")
                .requestMatchers("/ofertas/**").hasAnyAuthority("empleado", "gerente", "cliente")
>>>>>>> 03a910bcd582454fdc6c68f7e796591e5b602a68
                .requestMatchers("/mioferta/realizar").hasAnyAuthority("postulante")
                .requestMatchers("/mioferta/**").access(new WebExpressionAuthorizationManager("isAnonymous() or hasAuthority('postulante')"))
                //.requestMatchers("/micuenta/agregarPostulante").anonymous()
               // .requestMatchers("/micuenta/**").hasAnyAuthority("cliente")
                .requestMatchers("/error").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(login -> login
                .loginPage("/login").permitAll()
                
                .successHandler(new SimpleUrlAuthenticationSuccessHandler() {
                    @Override
                    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                                        Authentication authentication) throws IOException, ServletException {
                        FlashMap flashMap = new FlashMap();
                        flashMap.put("mensaje", "Has ingresado a tu cuenta.");

                        FlashMapManager flashMapManager = new SessionFlashMapManager();
                        flashMapManager.saveOutputFlashMap(flashMap, request, response);

                        super.onAuthenticationSuccess(request, response, authentication);
                    }
                })
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/")
                .permitAll()
                .logoutSuccessHandler(new SimpleUrlLogoutSuccessHandler() {
                    @Override
                    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response,
                                                Authentication authentication) throws IOException, ServletException {
                        FlashMap flashMap = new FlashMap();
                        flashMap.put("mensaje", "Has salido de tu cuenta.");

                        FlashMapManager flashMapManager = new SessionFlashMapManager();
                        flashMapManager.saveOutputFlashMap(flashMap, request, response);

                        super.onLogoutSuccess(request, response, authentication);
                    }
                })
            );

        return http.build();
    }  */

} 
