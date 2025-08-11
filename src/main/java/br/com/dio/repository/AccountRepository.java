package br.com.dio.repository;

import br.com.dio.exception.AccountNotFoundException;
import br.com.dio.exception.PixInUseException;
import br.com.dio.model.AccountWallet;
import br.com.dio.model.MoneyAudit;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static br.com.dio.repository.CommonsRepository.checkFundsForTransaction;
import static java.time.temporal.ChronoUnit.SECONDS;

public class AccountRepository {

    private final List<AccountWallet> accounts = new ArrayList<>();

    //Criar pix
    public AccountWallet create(final List<String> pix, final long initialFunds){
       if (!accounts.isEmpty()) {
           var pixInUse = accounts.stream()
                   .flatMap(a -> a.getPix().stream())
                   .toList();
           for (var p : pix) {
               if (pixInUse.contains(p)) {
                   throw new PixInUseException("A chave PIX '" + p + "' já está em uso");
               }
           }
       }
        var newAccount = new AccountWallet(initialFunds, pix);
        accounts.add(newAccount);
        return newAccount;
    }

    //Depositar dinheiro
    public void deposit(final String pix, final long fundsAmount){
        var target = findByPix(pix);
        target.addMoney(fundsAmount, "Depósito via PIX");
    }

    //Sacar dinheiro
    public long withDraw(final String pix, final long amount){
        var source = findByPix(pix); //Valida se a conta existe
        checkFundsForTransaction(source, amount); //Valida se há fundos suficientes
        source.reduceMoney(amount);
        return amount; // Retorna o valor sacado
    }


    //Transferir dinheiro
    public void transferMoney(final String sourcePix, final String targetPix, final long amount){
        var source = findByPix(sourcePix);
        checkFundsForTransaction(source, amount);
        var target = findByPix(targetPix); //Conta alvo
        //Conta alvo recebe o dinheiro da conta fonte
        var message = "Transferência via PIX para a conta '" + sourcePix + "' para '" + targetPix + "'";
        target.addMoney(source.reduceMoney(amount), source.getServiceType(), message);
    }

    //Buscar conta por pix
    public AccountWallet findByPix(final String pix){
        return accounts.stream()
                .filter(a -> a.getPix().contains(pix))
                .findFirst()
                .orElseThrow(() -> new AccountNotFoundException("A conta com a chave PIX '" + pix + "' não existe ou foi encerrada"));
    }

    //Listar todas as contas
    public List<AccountWallet> list(){
        return this.accounts;
    }

    // Buscar histórico de transações
    public Map<OffsetDateTime, List<MoneyAudit>> getHistory(final String pix){
        var wallet = findByPix(pix);
        var audit = wallet.getFinancialTransactions();
        return audit.stream()
                .collect(Collectors.groupingBy(t -> t.createdAt().truncatedTo(SECONDS)));
    }
}
