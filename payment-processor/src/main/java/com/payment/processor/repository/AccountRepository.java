package com.payment.processor.repository;

import com.payment.processor.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<AccountEntity, String> {

    // Optional custom query methods (useful later)

    boolean existsByAccountId(String accountId);
    //findById()

}
