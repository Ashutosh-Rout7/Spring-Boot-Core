package in.sp.main.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class Securityconfig 
{
	@Bean
	public SecurityFilterChain filterchain(HttpSecurity http) throws Exception
	{
		http
		   .authorizeHttpRequests()
		   .requestMatchers("/","register","/regform").permitAll()
		   .requestMatchers("/login").authenticated()
		   .anyRequest().permitAll()
		    .and()
		  .formLogin()
		     .defaultSuccessUrl("/profile").permitAll()
		     .and()
		     .logout()
		        .logoutUrl("/logout")
		        .logoutSuccessUrl("/login")
		        .permitAll();
		   
		return http.build();
	}
	
	@Bean
	public PasswordEncoder passencoder()
	{
		return new BCryptPasswordEncoder();
	}
	

}
