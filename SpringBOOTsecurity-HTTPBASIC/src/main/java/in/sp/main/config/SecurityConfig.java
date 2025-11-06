package in.sp.main.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig
{
	//we provide two authentication here.
	   //start authentication process using this method:(not use in realworld)
	@Bean
	public SecurityFilterChain securitychain(HttpSecurity http) throws Exception
	{
		http
		   .authorizeHttpRequests()
		     .requestMatchers("/guest").permitAll()       //access guest all
	         .requestMatchers("/admin").authenticated()   //but authenticate admin
	         .and()
	         .httpBasic();  //httpbasic type we use
		
		return http.build();
	}
 
}
