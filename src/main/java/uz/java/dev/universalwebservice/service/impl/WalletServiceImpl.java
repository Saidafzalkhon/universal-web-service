package uz.java.dev.universalwebservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.java.dev.universalwebservice.entity.Wallet;
import uz.java.dev.universalwebservice.exception.BusinessException;
import uz.java.dev.universalwebservice.exception.ErrorCode;
import uz.java.dev.universalwebservice.repository.WalletRepository;
import uz.java.dev.universalwebservice.service.WalletService;
import uz.java.dev.universalwebservice.util.ValidationUtil;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {
    private final WalletRepository walletRepository;
    private final ValidationUtil validationUtil;


    @Override
    @Transactional(readOnly = true)
    public Wallet resolveWallet(String clientId, String phone, String walletNumber) {
        if (Objects.nonNull(clientId)) {
            return getByClientId(clientId);
        }
        if (Objects.nonNull(phone)) {
            if (!validationUtil.isValidPhone(phone)) {
                throw new BusinessException(ErrorCode.VALIDATION_ERROR, "Invalid phone format");
            }
            return getByPhone(phone);
        }
        if (Objects.nonNull(walletNumber)) {
            if (!validationUtil.isValidWallet(walletNumber)) {
                throw new BusinessException(ErrorCode.VALIDATION_ERROR, "Invalid wallet number");
            }
            return getByWalletNumber(walletNumber);
        }
        throw new BusinessException(ErrorCode.VALIDATION_ERROR, "No identifier provided (client_id/phone/wallet)");
    }

    @Override
    @Transactional(readOnly = true)
    public Wallet getByClientId(String clientId) {
        return walletRepository.findByClientId(clientId)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "Wallet by client_id not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public Wallet getByPhone(String phone) {
        return walletRepository.findByPhone(phone)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "Wallet by phone not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public Wallet getByWalletNumber(String walletNumber) {
        return walletRepository.findByWalletNumber(walletNumber)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "Wallet by wallet number not found"));
    }

    @Override
    @Transactional
    public Wallet updateBalance(Wallet wallet, Long amount) {
        wallet.setBalance(wallet.getBalance() + amount);
        return walletRepository.save(wallet);
    }
}
