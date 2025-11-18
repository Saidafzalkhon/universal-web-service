package uz.java.dev.universalwebservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.java.dev.universalwebservice.dto.GetInformationCommand;
import uz.java.dev.universalwebservice.dto.GetInformationResult;
import uz.java.dev.universalwebservice.entity.Wallet;
import uz.java.dev.universalwebservice.entity.WalletLimit;
import uz.java.dev.universalwebservice.exception.ErrorCode;
import uz.java.dev.universalwebservice.mapper.WalletMapper;
import uz.java.dev.universalwebservice.repository.WalletLimitRepository;
import uz.java.dev.universalwebservice.service.GetInformationService;
import uz.java.dev.universalwebservice.service.WalletLimitService;
import uz.java.dev.universalwebservice.service.WalletService;

@Service
@RequiredArgsConstructor
public class GetInformationServiceImpl implements GetInformationService {

    private final WalletMapper walletMapper;
    private final WalletService walletService;
    private final WalletLimitService walletLimitService;

    @Override
    @Transactional
    public GetInformationResult handle(GetInformationCommand cmd) {

        Wallet wallet = walletService.resolveWallet(cmd.getClientId(), cmd.getPhone(), cmd.getWalletNumber());

        WalletLimit walletLimit = walletLimitService.create(wallet);

        return walletMapper.toGetInformationResult(wallet, walletLimit.getLimitAmount(),
                ErrorCode.OK.getCode(), "");
    }


}
