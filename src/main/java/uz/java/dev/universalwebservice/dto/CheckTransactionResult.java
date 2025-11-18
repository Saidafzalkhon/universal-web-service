package uz.java.dev.universalwebservice.dto;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "CheckTransactionResult", namespace = "http://uws.provider.com/")
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@Setter
public class CheckTransactionResult extends GenericResult {

    @XmlElement(name = "parameters")
    private List<GenericParam> parameters = new ArrayList<>();
}
