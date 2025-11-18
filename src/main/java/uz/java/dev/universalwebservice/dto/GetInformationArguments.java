package uz.java.dev.universalwebservice.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "GetInformationArguments", namespace = "http://uws.provider.com/")
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@Setter
public class GetInformationArguments extends GenericArguments {

    @XmlElement(name = "parameters")
    private List<GenericParam> parameters = new ArrayList<>();

    @XmlElement(name = "serviceId", required = true)
    private Long serviceId;
}
