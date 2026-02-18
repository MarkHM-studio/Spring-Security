package com.pe.idat.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // Define que se trata de una clase de configuración
@EnableWebSecurity //
public class SecurityConfig {

    @Bean /*Colocamos @Bean para que el archivo/clase de configuración,
     el método lo registre o lo detecte*/

    // con Throws Define que lance una exception que perdura durante la ejecución de la toda clase
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        //por buenas practicas se llama del mismo nombre

        //Definir autorizaciones (request)
        http.authorizeHttpRequests(
                authorize ->
                        authorize.requestMatchers("/listar_public").permitAll()
                                .requestMatchers("/listar_admin").hasRole("ADMIN")
                                .requestMatchers("/listar_user").hasRole("USER")

                //podemos definir estos roles en una bd
        ).httpBasic(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable()); //por que no vamos a pasar un token de seguridad, vamos a usar el endpoint directamente
        return http.build();
    }

    @Bean
    //Creamos otro para definir a los USUARIOS
    public UserDetailsService userDetailsService(){
        UserDetails admin = User.builder() //defino el rol admin, con el nombre
                .username("administrador")
                //.password("123456"); //el password me pide que este encryptado
                .password(passwordEndcoder().encode("123456"))
                .roles("ADMIN")
                .build();

        UserDetails user = User.builder() //defino el rol user, con el nombre y password
                .username("user")
                .password(passwordEndcoder().encode("123456"))
                .roles("USER")
                .build();
                return new InMemoryUserDetailsManager(admin, user);
                //guardo en memoria en cada deploy estos usuarios creados
    }

    @Bean
    //encriptamos el password
    public PasswordEncoder passwordEndcoder(){
        return new BCryptPasswordEncoder();
    }


}
