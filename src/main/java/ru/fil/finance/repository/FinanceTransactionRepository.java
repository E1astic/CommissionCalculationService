package ru.fil.finance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.fil.finance.model.entity.FinanceTransaction;

@Repository
public interface FinanceTransactionRepository extends JpaRepository<FinanceTransaction, Long> {

}
