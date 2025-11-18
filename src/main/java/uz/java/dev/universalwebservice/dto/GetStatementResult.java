package uz.java.dev.universalwebservice.dto;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "GetStatementResult", namespace = "http://uws.provider.com/")
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@Setter
public class GetStatementResult extends GenericResult {

    @XmlElement(name = "statements")
    private List<TransactionStatement> statements = new ArrayList<>();
}
