package com.app.banksimulator.account.AccRepo;

import com.app.banksimulator.account.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccRepository extends JpaRepository<Account, Integer> {
}
