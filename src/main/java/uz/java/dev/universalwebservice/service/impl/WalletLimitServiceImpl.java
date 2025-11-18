package uz.java.dev.universalwebservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.java.dev.universalwebservice.entity.Wallet;
import uz.java.dev.universalwebservice.entity.WalletLimit;
import uz.java.dev.universalwebservice.exception.BusinessException;
import uz.java.dev.universalwebservice.exception.ErrorCode;
import uz.java.dev.universalwebservice.repository.WalletLimitRepository;
import uz.java.dev.universalwebservice.service.WalletLimitService;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class WalletLimitServiceImpl implements WalletLimitService {
    @Value("${uws.limit.max-amount}")
    private long maxLimit;
    private final WalletLimitRepository walletLimitRepository;

    @Override
    @Transactional
    public WalletLimit create(Wallet wallet) {
        WalletLimit walletLimit = new WalletLimit();
        walletLimit.setWallet(wallet);
        walletLimit.setLimitAmount(generateLimit());
        return walletLimitRepository.save(walletLimit);
    }

    @Override
    @Transactional(readOnly = true)
    public WalletLimit findLatestLimit(Wallet wallet) {
        return walletLimitRepository.findTopByWalletOrderByCreatedDateDesc(wallet).orElseThrow(() -> new BusinessException(ErrorCode.LIMIT_EXCEEDED, "No limit found for wallet"));
    }

    private long generateLimit() {
        if (maxLimit <= 0) {
            maxLimit = 124500000L;
        }
        return new Random().nextLong(maxLimit);
    }
}
