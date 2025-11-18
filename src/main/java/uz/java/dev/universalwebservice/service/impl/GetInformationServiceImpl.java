package uz.java.dev.universalwebservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.java.dev.universalwebservice.dto.GetInformationCommand;
import uz.java.dev.universalwebservice.dto.GetInformationResult;
import uz.java.dev.universalwebservice.entity.Wallet;
import uz.java.dev.universalwebservice.entity.WalletLimit;
import uz.java.dev.universalwebservice.exception.BusinessException;
import uz.java.dev.universalwebservice.exception.ErrorCode;
import uz.java.dev.universalwebservice.mapper.WalletMapper;
import uz.java.dev.universalwebservice.repository.WalletLimitRepository;
import uz.java.dev.universalwebservice.repository.WalletRepository;
import uz.java.dev.universalwebservice.service.GetInformationService;
import uz.java.dev.universalwebservice.util.ValidationUtil;

import java.util.Objects;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class GetInformationServiceImpl implements GetInformationService {

    private final WalletRepository walletRepository;
    private final WalletLimitRepository walletLimitRepository;
    private final WalletMapper walletMapper;
    private final ValidationUtil validationUtil;

    @Value("${uws.limit.max-amount}")
    private long maxLimit;

    @Override
    @Transactional
    public GetInformationResult handle(GetInformationCommand cmd) {

        Wallet wallet = resolveWallet(cmd);

        long limit = generateLimit();

        WalletLimit walletLimit = new WalletLimit();
        walletLimit.setWallet(wallet);
        walletLimit.setLimitAmount(limit);
        walletLimitRepository.save(walletLimit);

        return walletMapper.toGetInformationResult(wallet, limit,
                ErrorCode.OK.getCode(), "");
    }

    private Wallet resolveWallet(GetInformationCommand cmd) {
        if (Objects.nonNull(cmd.getClientId())) {
            return walletRepository.findByClientId(cmd.getClientId())
                    .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "Wallet by client_id not found"));
        }
        if (Objects.nonNull(cmd.getPhone())) {
            if (!validationUtil.isValidPhone(cmd.getPhone())) {
                throw new BusinessException(ErrorCode.VALIDATION_ERROR, "Invalid phone format");
            }
            return walletRepository.findByPhone(cmd.getPhone())
                    .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "Wallet by phone not found"));
        }
        if (Objects.nonNull(cmd.getWalletNumber())) {
            if (!validationUtil.isValidWallet(cmd.getWalletNumber())) {
                throw new BusinessException(ErrorCode.VALIDATION_ERROR, "Invalid wallet number");
            }
            return walletRepository.findByWalletNumber(cmd.getWalletNumber())
                    .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "Wallet by wallet number not found"));
        }
        throw new BusinessException(ErrorCode.VALIDATION_ERROR, "No identifier provided (client_id/phone/wallet)");
    }

    private long generateLimit() {
        if (maxLimit <= 0) {
            maxLimit = 124500000L;
        }
        return new Random().nextLong(maxLimit);
    }
}
