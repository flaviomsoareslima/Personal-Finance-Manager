package pt.flaviolima.manager.finance.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pt.flaviolima.manager.finance.model.TransactionType;
import pt.flaviolima.manager.finance.model.TransactionsModel;
import pt.flaviolima.manager.finance.model.UserModel;
import java.time.Instant;
import java.util.List;

public interface TransactionsRepository extends JpaRepository<TransactionsModel, Long> {

    TransactionsModel findById(long id);

    List<TransactionsModel> findAllByUserOrderByCreatedAtDesc(UserModel user);

    List<TransactionsModel> findAllByUserAndOccurredAtBetweenOrderByOccurredAtDesc(
            UserModel user,
            Instant startDate,
            Instant endDate
    );

    TransactionsModel findByUserAndId(UserModel userModel, long transactionId);

    @Query("""
    SELECT t FROM TransactionsModel t
    WHERE t.user = :user
      AND (:accountId IS NULL OR t.account.id = :accountId)
      AND (:categoryId IS NULL OR t.category.id = :categoryId)
      AND (:type IS NULL OR t.transactionType.typeTransaction = :type)
      AND (:startDate IS NULL OR t.occurredAt >= :startDate)
      AND (:endDate IS NULL OR t.occurredAt <= :endDate)
      AND (
          :search IS NULL
          OR LOWER(t.title) LIKE LOWER(CONCAT('%', :search, '%'))
          OR LOWER(t.transactionDescription) LIKE LOWER(CONCAT('%', :search, '%'))
      )
    """)
    Page<TransactionsModel> findFilteredTransactions(
            @Param("user") UserModel user,
            @Param("accountId") Long accountId,
            @Param("categoryId") Long categoryId,
            @Param("type") TransactionType type,
            @Param("startDate") Instant startDate,
            @Param("endDate") Instant endDate,
            @Param("search") String search,
            Pageable pageable
    );
}
