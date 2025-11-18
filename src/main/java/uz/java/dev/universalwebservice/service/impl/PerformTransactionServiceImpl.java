package uz.java.dev.universalwebservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.java.dev.universalwebservice.dto.GenericParam;
import uz.java.dev.universalwebservice.dto.PerformTransactionCommand;
import uz.java.dev.universalwebservice.dto.PerformTransactionResult;
import uz.java.dev.universalwebservice.entity.PaymentTransaction;
import uz.java.dev.universalwebservice.entity.Wallet;
import uz.java.dev.universalwebservice.entity.WalletLimit;
import uz.java.dev.universalwebservice.exception.BusinessException;
import uz.java.dev.universalwebservice.exception.ErrorCode;
import uz.java.dev.universalwebservice.repository.PaymentTransactionRepository;
import uz.java.dev.universalwebservice.repository.WalletLimitRepository;
import uz.java.dev.universalwebservice.repository.WalletRepository;
import uz.java.dev.universalwebservice.service.PerformTransactionService;
import uz.java.dev.universalwebservice.util.DateTimeUtil;
import uz.java.dev.universalwebservice.util.ValidationUtil;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class PerformTransactionServiceImpl implements PerformTransactionService {

    private final WalletRepository walletRepository;
    private final WalletLimitRepository walletLimitRepository;
    private final PaymentTransactionRepository paymentTransactionRepository;
    private final ValidationUtil validationUtil;

    @Override
    @Transactional
    public PerformTransactionResult handle(PerformTransactionCommand cmd) {
        Wallet wallet = resolveWallet(cmd);

        WalletLimit limit = findLatestLimit(wallet)
                .orElseThrow(() -> new BusinessException(ErrorCode.LIMIT_EXCEEDED, "No limit found for wallet"));

        if (cmd.getAmount() > limit.getLimitAmount()) {
            throw new BusinessException(ErrorCode.LIMIT_EXCEEDED, "Amount exceeds limit");
        }

        long newBalance = wallet.getBalance() + cmd.getAmount();
        wallet.setBalance(newBalance);
        walletRepository.save(wallet);

        long providerTrnId = new Random().nextLong(1, Long.MAX_VALUE);

        PaymentTransaction payment = new PaymentTransaction();
        payment.setWallet(wallet);
        payment.setAmount(cmd.getAmount());
        payment.setClientTransactionId(cmd.getClientTransactionId());
        payment.setProviderTransactionId(providerTrnId);
        payment.setTransactionTime(Optional.ofNullable(cmd.getTransactionTime()).orElse(LocalDateTime.now()));
        paymentTransactionRepository.save(payment);

        PerformTransactionResult result = new PerformTransactionResult();
        result.setStatus(ErrorCode.OK.getCode());
        result.setErrorMsg(ErrorCode.OK.getDefaultMessage());
        result.setTimeStamp(DateTimeUtil.now());
        result.setProviderTrnId(providerTrnId);

        GenericParam balanceParam = new GenericParam();
        balanceParam.setParamKey("balance");
        balanceParam.setParamValue(String.valueOf(newBalance));

        GenericParam dateParam = new GenericParam();
        dateParam.setParamKey("date");
        dateParam.setParamValue(LocalDateTime.now().toString());

        GenericParam trafficParam = new GenericParam();
        trafficParam.setParamKey("traffic");
        trafficParam.setParamValue("25600");

        result.setParameters(List.of(balanceParam, trafficParam, dateParam));

        return result;
    }

    private Wallet resolveWallet(PerformTransactionCommand cmd) {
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

    private Optional<WalletLimit> findLatestLimit(Wallet wallet) {
        return walletLimitRepository.findTopByWalletOrderByCreatedDateDesc(wallet);
    }

}
