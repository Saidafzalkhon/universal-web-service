package uz.java.dev.universalwebservice.mapper;

import org.mapstruct.Mapper;
import uz.java.dev.universalwebservice.dto.GenericParam;
import uz.java.dev.universalwebservice.dto.GetInformationResult;
import uz.java.dev.universalwebservice.entity.Wallet;
import uz.java.dev.universalwebservice.util.DateTimeUtil;

import java.util.Arrays;

@Mapper(componentModel = "spring")
public interface WalletMapper {

    default GetInformationResult toGetInformationResult(
            Wallet wallet,
            long limit,
            int status,
            String errorMsg
    ) {
        GetInformationResult result = new GetInformationResult();
        result.setStatus(status);
        result.setErrorMsg(errorMsg);
        result.setTimeStamp(DateTimeUtil.now());

        GenericParam balance = new GenericParam();
        balance.setParamKey("balance");
        balance.setParamValue(String.valueOf(wallet.getBalance()));

        GenericParam name = new GenericParam();
        name.setParamKey("name");
        name.setParamValue(wallet.getOwnerName());

        GenericParam limitParam = new GenericParam();
        limitParam.setParamKey("limit");
        limitParam.setParamValue(String.valueOf(limit));

        GenericParam clientId = new GenericParam();
        clientId.setParamKey("client_id");
        clientId.setParamValue(wallet.getClientId());

        result.setParameters(Arrays.asList(balance, name, limitParam, clientId));
        return result;
    }
}
