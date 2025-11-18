package uz.java.dev.universalwebservice.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@Setter
public class TransactionStatement {

    @XmlElement(name = "amount")
    private Long amount;

    @XmlElement(name = "providerTrnId")
    private Long providerTrnId;

    @XmlElement(name = "transactionId")
    private Long transactionId;

    @XmlElement(name = "transactionTime")
    private LocalDateTime transactionTime;
}
