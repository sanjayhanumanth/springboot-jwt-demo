package com.demo.app.seeder;

import com.demo.app.entity.Product;
import com.demo.app.entity.User;
import com.demo.app.repository.ProductRepository;
import com.demo.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedUsers();
        seedProducts();
    }

    private void seedUsers() {
        if (userRepository.count() > 0) {
            log.info("Users already seeded — skipping.");
            return;
        }

        List<User> users = List.of(
            User.builder()
                .username("admin")
                .email("admin@demo.com")
                .password(passwordEncoder.encode("admin123"))
                .roles(Set.of("ADMIN", "USER"))
                .build(),
            User.builder()
                .username("alice")
                .email("alice@demo.com")
                .password(passwordEncoder.encode("alice123"))
                .roles(Set.of("USER"))
                .build(),
            User.builder()
                .username("bob")
                .email("bob@demo.com")
                .password(passwordEncoder.encode("bob123"))
                .roles(Set.of("USER"))
                .build()
        );

        userRepository.saveAll(users);
        log.info("✅ Seeded {} users (admin / alice / bob)", users.size());
    }

    private void seedProducts() {
        if (productRepository.count() > 0) {
            log.info("Products already seeded — skipping.");
            return;
        }

        List<Product> products = List.of(
            Product.builder().name("Laptop Pro 15").description("High-performance laptop with M3 chip").price(new BigDecimal("1299.99")).stock(25).build(),
            Product.builder().name("Wireless Mouse").description("Ergonomic wireless mouse with long battery").price(new BigDecimal("39.99")).stock(150).build(),
            Product.builder().name("Mechanical Keyboard").description("RGB mechanical keyboard — Cherry MX switches").price(new BigDecimal("89.99")).stock(75).build(),
            Product.builder().name("4K Monitor 27\"").description("Ultra-HD IPS display with 144Hz refresh rate").price(new BigDecimal("499.99")).stock(40).build(),
            Product.builder().name("USB-C Hub").description("7-in-1 USB-C hub with HDMI and PD charging").price(new BigDecimal("29.99")).stock(200).build()
        );

        productRepository.saveAll(products);
        log.info("✅ Seeded {} products", products.size());
    }
}
