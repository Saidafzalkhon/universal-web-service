package uz.java.dev.universalwebservice.service;

import uz.java.dev.universalwebservice.dto.GetInformationCommand;
import uz.java.dev.universalwebservice.dto.GetInformationResult;

public interface GetInformationService {

    GetInformationResult handle(GetInformationCommand command);
}
