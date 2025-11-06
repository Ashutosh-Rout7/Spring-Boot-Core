package in.sp.main.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig
{
	//we use form based authentication here:
	  //by default logut concept present in it.
	
	@Bean
	public SecurityFilterChain securitychain(HttpSecurity http) throws Exception
	{
		http
		   .authorizeHttpRequests()
		   .requestMatchers("/guest").permitAll()      //permit guest
		   .requestMatchers("/admin").authenticated()   //authenticate admin
		   .and()
		   .formLogin();
		
		return http.build();
	}
 
}
