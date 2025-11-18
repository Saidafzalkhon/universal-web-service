package uz.java.dev.universalwebservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import uz.java.dev.universalwebservice.dto.*;
import uz.java.dev.universalwebservice.exception.BusinessException;
import uz.java.dev.universalwebservice.exception.ErrorCode;
import uz.java.dev.universalwebservice.service.GetInformationService;
import uz.java.dev.universalwebservice.service.PerformTransactionService;
import uz.java.dev.universalwebservice.util.DateTimeUtil;

import java.util.HashMap;
import java.util.Map;

@Endpoint
@RequiredArgsConstructor
@Validated
public class UniversalWebServiceEndpoint {

    private static final String NAMESPACE = "http://uws.provider.com/";

    private final GetInformationService getInformationService;
    private final PerformTransactionService performTransactionService;

    @Value("${uws.auth.username}")
    private String configuredUsername;

    @Value("${uws.auth.password}")
    private String configuredPassword;


    @PayloadRoot(namespace = NAMESPACE, localPart = "GetInformationArguments")
    @ResponsePayload
    public GetInformationResult getInformation(@Valid @RequestPayload GetInformationArguments request) {
        try {
            checkCredentials(request.getUsername(), request.getPassword());

            Map<String, String> params = toParamMap(request.getParameters());
            GetInformationCommand cmd = GetInformationCommand.builder()
                    .username(request.getUsername())
                    .password(request.getPassword())
                    .serviceId(request.getServiceId())
                    .clientId(params.get("client_id"))
                    .phone(params.get("phone"))
                    .walletNumber(params.get("wallet"))
                    .build();

            return getInformationService.handle(cmd);
        } catch (BusinessException ex) {
            GetInformationResult result = new GetInformationResult();
            result.setStatus(ex.getErrorCode().getCode());
            result.setErrorMsg(ex.getMessage());
            result.setTimeStamp(DateTimeUtil.now());
            return result;
        } catch (Exception ex) {
            GetInformationResult result = new GetInformationResult();
            result.setStatus(ErrorCode.INTERNAL_ERROR.getCode());
            result.setErrorMsg("Internal error");
            result.setTimeStamp(DateTimeUtil.now());
            return result;
        }
    }


    @PayloadRoot(namespace = NAMESPACE, localPart = "PerformTransactionArguments")
    @ResponsePayload
    public PerformTransactionResult performTransaction(@Valid @RequestPayload PerformTransactionArguments request) {
        try {
            checkCredentials(request.getUsername(), request.getPassword());

            Map<String, String> params = toParamMap(request.getParameters());

            PerformTransactionCommand cmd = PerformTransactionCommand.builder()
                    .username(request.getUsername())
                    .password(request.getPassword())
                    .serviceId(request.getServiceId())
                    .amount(request.getAmount())
                    .clientTransactionId(request.getTransactionId())
                    .transactionTime(request.getTransactionTime().toGregorianCalendar().toZonedDateTime().toLocalDateTime())
                    .clientId(params.get("client_id"))
                    .phone(params.get("phone"))
                    .walletNumber(params.get("wallet"))
                    .build();

            return performTransactionService.handle(cmd);
        } catch (BusinessException ex) {
            PerformTransactionResult result = new PerformTransactionResult();
            result.setStatus(ex.getErrorCode().getCode());
            result.setErrorMsg(ex.getMessage());
            result.setTimeStamp(DateTimeUtil.now());
            result.setProviderTrnId(null);
            return result;
        } catch (Exception ex) {
            PerformTransactionResult result = new PerformTransactionResult();
            result.setStatus(ErrorCode.INTERNAL_ERROR.getCode());
            result.setErrorMsg("Internal error");
            result.setTimeStamp(DateTimeUtil.now());
            result.setProviderTrnId(null);
            return result;
        }
    }


    @PayloadRoot(namespace = NAMESPACE, localPart = "CheckTransactionArguments")
    @ResponsePayload
    public CheckTransactionResult checkTransaction(@RequestPayload CheckTransactionArguments request) {
        checkCredentials(request.getUsername(), request.getPassword());

        CheckTransactionResult result = new CheckTransactionResult();

        result.setStatus(0);
        result.setErrorMsg("");
        result.setTimeStamp(DateTimeUtil.now());

        GenericParam statusParam = new GenericParam();
        statusParam.setParamKey("transaction_status");
        statusParam.setParamValue("SUCCESS");

        GenericParam amountParam = new GenericParam();
        amountParam.setParamKey("amount");
        amountParam.setParamValue("150000");

        result.setParameters(java.util.List.of(statusParam, amountParam));
        return result;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "CancelTransactionArguments")
    @ResponsePayload
    public CancelTransactionResult cancelTransaction(@RequestPayload CancelTransactionArguments request) {
        checkCredentials(request.getUsername(), request.getPassword());

        CancelTransactionResult result = new CancelTransactionResult();

        result.setStatus(0);
        result.setErrorMsg("");
        result.setTimeStamp(DateTimeUtil.now());

        GenericParam msg = new GenericParam();
        msg.setParamKey("cancel_status");
        msg.setParamValue("CANCELLED");

        result.setParameters(java.util.List.of(msg));
        return result;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "GetStatementArguments")
    @ResponsePayload
    public GetStatementResult getStatement(@RequestPayload GetStatementArguments request) {
        checkCredentials(request.getUsername(), request.getPassword());

        GetStatementResult result = new GetStatementResult();

        result.setStatus(0);
        result.setErrorMsg("");
        result.setTimeStamp(DateTimeUtil.now());

        TransactionStatement st = new TransactionStatement();
        st.setAmount(100000L);
        st.setTransactionId(101L);
        st.setProviderTrnId(555L);
        st.setTransactionTime(java.time.LocalDateTime.now().minusDays(1));

        result.setStatements(java.util.List.of(st));

        return result;
    }


    @PayloadRoot(namespace = NAMESPACE, localPart = "ChangePasswordArguments")
    @ResponsePayload
    public ChangePasswordResult changePassword(@RequestPayload ChangePasswordArguments request) {
        checkCredentials(request.getUsername(), request.getPassword());

        ChangePasswordResult result = new ChangePasswordResult();

        result.setStatus(0);
        result.setErrorMsg("");
        result.setTimeStamp(DateTimeUtil.now());

        GenericParam p = new GenericParam();
        p.setParamKey("message");
        p.setParamValue("Password changed successfully (fake)");

        result.setParameters(java.util.List.of(p));
        return result;
    }

    private void checkCredentials(String username, String password) {
        if (!configuredUsername.equals(username) || !configuredPassword.equals(password)) {
            throw new BusinessException(ErrorCode.INVALID_CREDENTIALS);
        }
    }

    private Map<String, String> toParamMap(java.util.List<GenericParam> params) {
        Map<String, String> map = new HashMap<>();
        if (params != null) {
            for (GenericParam p : params) {
                map.put(p.getParamKey(), p.getParamValue());
            }
        }
        return map;
    }
}
