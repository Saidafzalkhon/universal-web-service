package uz.java.dev.universalwebservice.service;

import uz.java.dev.universalwebservice.entity.Wallet;

public interface WalletService {

    Wallet resolveWallet(String clientId, String phone, String walletNumber);

    Wallet getByClientId(String clientId);

    Wallet getByPhone(String phone);

    Wallet getByWalletNumber(String walletNumber);

    Wallet updateBalance(Wallet wallet, Long amount);
}
