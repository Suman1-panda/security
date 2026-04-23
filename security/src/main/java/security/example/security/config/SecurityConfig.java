package security.example.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;   // ✅ fixed
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http)
	throws Exception {
		http
	      .authorizeHttpRequests(auth -> auth 
	    		  .requestMatchers("/hi","/helo").authenticated() //private
	    		  .anyRequest().permitAll()
	      )
//	      .httpBasic(Customizer.withDefaults())   // works now
	      .formLogin(Customizer.withDefaults());

		return http.build();
	}
}
	

