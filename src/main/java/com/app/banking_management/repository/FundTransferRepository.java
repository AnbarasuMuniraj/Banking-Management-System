
package com.app.banking_management.repository;

import com.app.banking_management.entity.FundTransfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FundTransferRepository extends JpaRepository<FundTransfer, Long> {

    @Query("SELECT f FROM FundTransfer f WHERE f.senderAccount.user.email = :email")
    List<FundTransfer> findSentTransfersByEmail(@Param("email") String email);

    @Query("SELECT f FROM FundTransfer f WHERE f.receiverAccount.user.email = :email")
    List<FundTransfer> findReceivedTransfersByEmail(@Param("email") String email);

}
