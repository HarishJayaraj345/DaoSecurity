package com.security.DaoSecurity.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.security.DaoSecurity.model.Users;
import com.security.DaoSecurity.repo.userRepository;

@Configuration
@EnableWebSecurity
public class UserConfig {
    
	
	@Bean
	public SecurityFilterChain modifyFilterChain(HttpSecurity http) {

		SecurityFilterChain customchain =	http.csrf(csrf ->csrf.disable())
				.sessionManagement(sesstion -> sesstion.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.httpBasic(Customizer.withDefaults())
				.formLogin(Customizer.withDefaults())
				.authorizeHttpRequests(request -> 
				 request.requestMatchers("/user").hasAnyRole("USER","ADMIN")
						.requestMatchers("/admin").hasRole("ADMIN")
						.requestMatchers("/home","/register","/authenticate").permitAll()
						.anyRequest().authenticated())
				.build();
		return customchain;

	}
	
	@Bean
	public PasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationProvider authenticationManager(UserDetailsService  detailsService, PasswordEncoder encoder) {
		
		DaoAuthenticationProvider provider=	 new DaoAuthenticationProvider(detailsService);
		provider.setPasswordEncoder(encoder);
		
		return  provider;
		
	}
	
	@Bean
	public UserDetailsService detailsService(userRepository repo) {
	
		UserDetailsService service = new UserDetailsService() {
			
			@Override
			public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
			Users user =	repo.findByname(username);
			UserDetails userdetail =User.builder().password(user.getPaswd()).username(user.getName()).roles(user.getRole().toUpperCase()).build();
				return userdetail;
			}
		};
		
		return  service;
	  
	}
	
@Bean
 public AuthenticationManager manager() {
	 return new AuthenticationManager() {
		
		@Override
		public Authentication authenticate(Authentication authentication) throws AuthenticationException {
			return null;
		}
	};
 }
	
	

}
