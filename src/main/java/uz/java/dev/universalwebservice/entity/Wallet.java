package uz.java.dev.universalwebservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "wallets")
@Getter
@Setter
public class Wallet extends BaseEntity {


    @Column(name = "client_id", nullable = false, unique = true)
    private String clientId;

    @Column(name = "phone")
    private String phone;

    @Column(name = "wallet_number")
    private String walletNumber;

    @Column(name = "owner_name", nullable = false)
    private String ownerName;

    @Column(name = "balance", nullable = false)
    private Long balance;
}
