package com.SB.SpringSecEX.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.SB.SpringSecEX.Service.UserDetailService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain security(HttpSecurity http ) throws Exception {
		
		return http.csrf(customizer -> customizer.disable())
					.authorizeHttpRequests(request -> request
										   .requestMatchers("register")
										   .permitAll()
										   .anyRequest().authenticated())
					.formLogin(Customizer.withDefaults())
					.httpBasic(Customizer.withDefaults())
					.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
					.build();
	}
	
	
	//This is the hard-coded way to use User-name and Password but not recommending
	/*
	 * @Bean public UserDetailsService userDetails() {
	 * 
	 * UserDetails user1 = User .withDefaultPasswordEncoder() .username("Phantom")
	 * .password("root") .roles("ADMIN") .build();
	 * 
	 * return new InMemoryUserDetailsManager(user1); }
	 */
	
	@Bean
	public AuthenticationProvider authenticationProvider(UserDetailService service) {
		
		DaoAuthenticationProvider provider =  new DaoAuthenticationProvider(service);
		provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
		return provider;
		
	}
	

}
