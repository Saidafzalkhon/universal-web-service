package uz.java.dev.universalwebservice.service;

import uz.java.dev.universalwebservice.dto.PerformTransactionCommand;
import uz.java.dev.universalwebservice.dto.PerformTransactionResult;

public interface PerformTransactionService {

    PerformTransactionResult handle(PerformTransactionCommand command);
}
