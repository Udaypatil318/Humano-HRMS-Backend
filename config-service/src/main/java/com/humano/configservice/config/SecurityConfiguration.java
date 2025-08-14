//package com.palakmantri.configservice.config;
//
//import java.util.Arrays;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.AuthenticationProvider;
//import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//import org.springframework.web.servlet.config.annotation.CorsRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//@Configuration
//@EnableWebSecurity
//@EnableMethodSecurity(prePostEnabled = true)
//public class SecurityConfiguration {
//
//	@Value("${bypassArray}")
//	private String[] bypassArray;
//
//	@Value("${allowedOrigins}")
//	private String[] allowedOrigins;
//
//	private JWTFilter jwtFilter;
//	private UserDetailsService userDetailsService;
//
//	public SecurityConfiguration(JWTFilter jwtFilter, UserDetailsService userDetailsService) {
//		this.jwtFilter = jwtFilter;
//		this.userDetailsService = userDetailsService;
//	}
//
//	@Bean
//	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//		System.out.println("bypassArray : " + Arrays.toString(bypassArray));
//		return http.csrf(customizer -> customizer.disable())
//				.authorizeHttpRequests(
//						request -> request.requestMatchers(bypassArray).permitAll().requestMatchers(HttpMethod.OPTIONS, "/**").permitAll().anyRequest().authenticated())
//				.httpBasic(Customizer.withDefaults())
//				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class).build();
//
//	}
//
//	@Bean
//	AuthenticationProvider authenticationProvider() {
//		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//		provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
//		provider.setUserDetailsService(userDetailsService);
//
//		return provider;
//	}
//
//	@Bean
//	AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
//		return config.getAuthenticationManager();
//
//	}
//
//	@Bean
//	public PasswordEncoder getDefaulPasswordEncoder() {
//		return new BCryptPasswordEncoder(12);
//	}
//
//	@Bean
//	WebMvcConfigurer getCorsConfig() {
//		return new WebMvcConfigurer() {
//			@Override
//			public void addCorsMappings(CorsRegistry registry) {
//
//				System.out.println("allowedOrigins : " + Arrays.toString(allowedOrigins));
//
//				registry.addMapping("/**").allowedHeaders("*").allowedOrigins(allowedOrigins).allowedMethods("GET",
//						"PUT", "POST", "DELETE", "OPTIONS");
//
//			}
//		};
//	}
//
//}

