package uz.java.dev.universalwebservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

@XmlRootElement(name = "ChangePasswordArguments", namespace = "http://uws.provider.com/")
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@Setter
public class ChangePasswordArguments extends GenericArguments {

    @XmlElement(name = "newPassword", required = true)
    @NotBlank(message = "new-password is blank")
    private String newPassword;

    @XmlElement(name = "serviceId", required = true)
    private Long serviceId;
}
