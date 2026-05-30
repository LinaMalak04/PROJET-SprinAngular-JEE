package com.malak.ebankingbackend.repositories;

import com.malak.ebankingbackend.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountReposetory extends JpaRepository<BankAccount,String> {
}
