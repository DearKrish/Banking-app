package net.java.banking_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.java.banking_app.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
