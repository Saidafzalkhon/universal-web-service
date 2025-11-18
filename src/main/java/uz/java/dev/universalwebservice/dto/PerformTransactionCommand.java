package uz.java.dev.universalwebservice.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PerformTransactionCommand {

    private String username;
    private String password;
    private Long serviceId;
    private Long amount;
    private Long clientTransactionId;
    private LocalDateTime transactionTime;

    private String clientId;
    private String phone;
    private String walletNumber;
}
