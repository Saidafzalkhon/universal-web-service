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
import uz.java.dev.universalwebservice.service.PerformTransactionService;
import uz.java.dev.universalwebservice.service.WalletLimitService;
import uz.java.dev.universalwebservice.service.WalletService;
import uz.java.dev.universalwebservice.util.DateTimeUtil;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class PerformTransactionServiceImpl implements PerformTransactionService {

    private final PaymentTransactionRepository paymentTransactionRepository;
    private final WalletService walletService;
    private final WalletLimitService walletLimitService;

    @Override
    @Transactional
    public PerformTransactionResult handle(PerformTransactionCommand cmd) {
        Wallet wallet = walletService.resolveWallet(cmd.getClientId(), cmd.getPhone(), cmd.getWalletNumber());

        WalletLimit limit = walletLimitService.findLatestLimit(wallet);
        if (cmd.getAmount() > limit.getLimitAmount()) {
            throw new BusinessException(ErrorCode.LIMIT_EXCEEDED, "Amount exceeds limit");
        }

        wallet = walletService.updateBalance(wallet, cmd.getAmount());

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
        balanceParam.setParamValue(String.valueOf(wallet.getBalance()));

        GenericParam dateParam = new GenericParam();
        dateParam.setParamKey("date");
        dateParam.setParamValue(LocalDateTime.now().toString());

        GenericParam trafficParam = new GenericParam();
        trafficParam.setParamKey("traffic");
        trafficParam.setParamValue("25600");

        result.setParameters(List.of(balanceParam, trafficParam, dateParam));

        return result;
    }
}
