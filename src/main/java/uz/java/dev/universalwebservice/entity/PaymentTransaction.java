package uz.java.dev.universalwebservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "payment_transactions")
@Getter
@Setter
public class PaymentTransaction extends BaseEntity{

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id", nullable = false)
    private Wallet wallet;

    @Column(name = "amount", nullable = false)
    private Long amount;

    @Column(name = "client_transaction_id", nullable = false)
    private Long clientTransactionId;

    @Column(name = "provider_transaction_id", nullable = false)
    private Long providerTransactionId;

    @Column(name = "transaction_time", nullable = false)
    private LocalDateTime transactionTime;
}
