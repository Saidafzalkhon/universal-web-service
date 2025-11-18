package uz.java.dev.universalwebservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@Setter
public class GenericParam {

    @XmlElement(name = "paramKey", required = true)
    @NotBlank(message = "param-key is blank")
    private String paramKey;

    @XmlElement(name = "paramValue", required = true)
    @NotBlank(message = "param-value is blank")
    private String paramValue;
}
