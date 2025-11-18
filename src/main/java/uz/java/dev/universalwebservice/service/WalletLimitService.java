package uz.java.dev.universalwebservice.service;

import uz.java.dev.universalwebservice.entity.Wallet;
import uz.java.dev.universalwebservice.entity.WalletLimit;

public interface WalletLimitService {

    WalletLimit create(Wallet wallet);

    WalletLimit findLatestLimit(Wallet wallet);
}
