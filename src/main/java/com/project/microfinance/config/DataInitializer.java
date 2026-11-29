package com.project.microfinance.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.project.microfinance.entity.LoanType;
import com.project.microfinance.entity.Role;
import com.project.microfinance.entity.User;
import com.project.microfinance.repository.LoanTypeRepository;
import com.project.microfinance.repository.RoleRepository;
import com.project.microfinance.repository.UserRepository;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initializeDatabase(RoleRepository roles, LoanTypeRepository loanTypes, UserRepository users, PasswordEncoder encoder) {
        return args -> {
            Role adminRole = roles.findByName("ADMIN").orElseGet(() -> roles.save(new Role(null, "ADMIN")));
            roles.findByName("BORROWER").orElseGet(() -> roles.save(new Role(null, "BORROWER")));
            roles.findByName("LENDER").orElseGet(() -> roles.save(new Role(null, "LENDER")));

            if (loanTypes.count() == 0) {
                loanTypes.save(new LoanType(null, "Business Loan", 200000.0, 24, 12.0));
                loanTypes.save(new LoanType(null, "Agriculture Loan", 150000.0, 18, 10.0));
                loanTypes.save(new LoanType(null, "Personal Loan", 100000.0, 12, 14.0));
            }

            if (users.findByEmail("admin@gmail.com").isEmpty()) {
                User admin = new User();
                admin.setName("Admin");
                admin.setEmail("admin@gmail.com");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole(adminRole);
                users.save(admin);
            }
        };
    }
}
