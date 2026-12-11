package com.demo;
import org.springframework.boot.SpringApplication;import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.*;import org.springframework.security.config.annotation.web.builders.HttpSecurity;import org.springframework.security.web.SecurityFilterChain;import org.springframework.security.core.userdetails.*;import org.springframework.security.provisioning.InMemoryUserDetailsManager;import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
@SpringBootApplication public class Application {public static void main(String[] args){SpringApplication.run(Application.class,args);}
@Bean SecurityFilterChain security(HttpSecurity h)throws Exception{return h.authorizeHttpRequests(a->a.requestMatchers("/login","/style.css").permitAll().anyRequest().authenticated()).formLogin(f->f.loginPage("/login").defaultSuccessUrl("/",true).permitAll()).logout(l->l.logoutSuccessUrl("/login?logout")).build();}
@Bean UserDetailsService users(){return new InMemoryUserDetailsManager(User.withUsername(System.getenv().getOrDefault("APP_USER","admin")).password(new BCryptPasswordEncoder().encode(System.getenv().getOrDefault("APP_PASSWORD","Demo@12345"))).roles("ADMIN").build());}
@Bean BCryptPasswordEncoder encoder(){return new BCryptPasswordEncoder();}}
