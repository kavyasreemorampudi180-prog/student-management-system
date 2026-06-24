package com.example.studentmanagement.config;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.studentmanagement.model.Users;
import com.example.studentmanagement.repository.UsersRepository;

@Configuration
public class DataIntializer {
	@Bean
   CommandLineRunner loadSample(UsersRepository usersRepository,PasswordEncoder passwordEncoder) {
		return args -> {
			if(!usersRepository.existsByUsername("admin")) {
			Users users=new Users();
			users.setUsername("admin");
			users.setPassword(passwordEncoder.encode("Admin@123"));
		    users.setRole("ADMIN");
			users.setActive(true);
			usersRepository.save(users);
			}
		};
	}
}
