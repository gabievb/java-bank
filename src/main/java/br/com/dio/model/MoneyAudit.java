package br.com.dio.model;

import java.time.OffsetDateTime;
import java.util.UUID;

public record MoneyAudit(
    UUID transactionId,
    BankService targetService, //Serviço de transação
    String description,        //Descrição da transação
    OffsetDateTime createdAt  //Data e hora da transação
) {
}
