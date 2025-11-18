package uz.java.dev.universalwebservice.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@Getter
@Setter
public abstract class GenericResult {

    @XmlElement(name = "errorMsg")
    private String errorMsg;

    @XmlElement(name = "status")
    private int status;

    @XmlElement(name = "timeStamp")
    private XMLGregorianCalendar timeStamp;

}
