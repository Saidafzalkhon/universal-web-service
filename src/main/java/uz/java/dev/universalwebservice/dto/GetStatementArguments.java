package uz.java.dev.universalwebservice.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@XmlRootElement(name = "GetStatementArguments", namespace = "http://uws.provider.com/")
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@Setter
public class GetStatementArguments extends GenericArguments {

    @XmlElement(name = "fromDate", required = true)
    @NotNull
    private LocalDateTime fromDate;

    @XmlElement(name = "toDate", required = true)
    @NotNull
    private LocalDateTime toDate;

    @XmlElement(name = "serviceId", required = true)
    @NotNull
    private Long serviceId;
}
