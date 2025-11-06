package in.sp.main.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig 
{
	@Bean
  public SecurityFilterChain filterchain(HttpSecurity http) throws Exception
  {
		http
		//.csrf().disable()  ---->our project is risk
		.authorizeHttpRequests()
		.requestMatchers("/").permitAll()
		.requestMatchers("/adminprofile").authenticated()
		.and()
		.formLogin()
		.loginPage("/adminlogin")  //no default open 
		.loginProcessingUrl("/loginform")
		  .defaultSuccessUrl("/adminprofile",true)
		  .permitAll()
		  .and()
		.logout()
		   .logoutUrl("/logout")
		   .logoutSuccessUrl("/adminlogin")  //after logout goes to
		   .permitAll();
		
	  return http.build();
  }
}
