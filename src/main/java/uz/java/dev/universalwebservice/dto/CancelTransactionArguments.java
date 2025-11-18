package uz.java.dev.universalwebservice.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

@XmlRootElement(name = "CancelTransactionArguments", namespace = "http://uws.provider.com/")
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@Setter
public class CancelTransactionArguments extends GenericArguments {

    @XmlElement(name = "transactionId", required = true)
    @NotNull(message = "transaction-id is null")
    private Long transactionId;

    @XmlElement(name = "serviceId", required = true)
    @NotNull(message = "service-id is null")
    private Long serviceId;
}
