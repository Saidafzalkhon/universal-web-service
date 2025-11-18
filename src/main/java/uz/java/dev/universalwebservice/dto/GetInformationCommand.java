package uz.java.dev.universalwebservice.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetInformationCommand {

    private String username;
    private String password;
    private Long serviceId;

    private String clientId;
    private String phone;
    private String walletNumber;
}
