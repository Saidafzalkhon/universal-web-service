package uz.java.dev.universalwebservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "wallet_limit")
@Getter
@Setter
public class WalletLimit extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id", nullable = false)
    private Wallet wallet;

    @Column(name = "limit_amount", nullable = false)
    private Long limitAmount;

}
