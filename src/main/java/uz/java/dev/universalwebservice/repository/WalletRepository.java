package uz.java.dev.universalwebservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.java.dev.universalwebservice.entity.Wallet;

import java.util.Optional;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {

    Optional<Wallet> findByClientId(String clientId);

    Optional<Wallet> findByPhone(String phone);

    Optional<Wallet> findByWalletNumber(String walletNumber);
}
