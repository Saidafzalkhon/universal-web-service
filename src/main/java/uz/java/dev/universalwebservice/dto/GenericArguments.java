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
public abstract class GenericArguments {

    @XmlElement(name = "password", required = true)
    @NotBlank(message = "password is blank")
    private String password;

    @XmlElement(name = "username", required = true)
    @NotBlank(message = "username is blank")
    private String username;
}
