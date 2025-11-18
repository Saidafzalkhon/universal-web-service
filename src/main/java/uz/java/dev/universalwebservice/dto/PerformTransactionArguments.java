package uz.java.dev.universalwebservice.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "PerformTransactionArguments", namespace = "http://uws.provider.com/")
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@Setter
public class PerformTransactionArguments extends GenericArguments {

    @XmlElement(name = "amount", required = true)
    @NotNull(message = "amount is null")
    @Min(value = 1,message = "amount min 1")
    @Max(value = Long.MAX_VALUE, message = "amount max " + Long.MAX_VALUE)
    private Long amount;

    @XmlElement(name = "parameters")
    private List<GenericParam> parameters = new ArrayList<>();

    @XmlElement(name = "serviceId", required = true)
    @NotNull(message = "service-id is null")
    private Long serviceId;

    @XmlElement(name = "transactionId", required = true)
    @NotNull(message = "transaction-id is null")
    private Long transactionId;

    @XmlElement(name = "transactionTime", required = true)
    @NotNull(message = "transaction-time is null")
    private XMLGregorianCalendar transactionTime;

}
