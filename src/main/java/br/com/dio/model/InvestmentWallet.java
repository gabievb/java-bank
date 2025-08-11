package br.com.dio.model;

import lombok.Getter;
import lombok.ToString;

import java.time.OffsetDateTime;
import java.util.UUID;
import java.util.stream.Stream;

import static br.com.dio.model.BankService.INVESTMENT;

@ToString
@Getter
public class InvestmentWallet extends Wallet{

    private final Investment investment; //Investimento
    private final AccountWallet account; //Conta associada ao investimento

    //O investimento tem que começar com um valor inicial em conta
    public InvestmentWallet(final Investment investment, final AccountWallet account, final long amount) {
        super(INVESTMENT);
        this.investment = investment;
        this.account = account;
        addMoney(account.reduceMoney(amount), getServiceType(), "Investimento"); //Reduz o dinheiro da conta e adiciona ao investimento
    }

    //Simulando um reajuste no investimento (dinheiro rendendo em conta)
    public void updateAmount(final long percent) {
       var amount = getFunds() * percent / 100; //Calcula o valor do reajuste
       var history = new MoneyAudit(UUID.randomUUID(), getServiceType(), "Rendimentos", OffsetDateTime.now());
        var money = Stream.generate(() -> new Money(history))
                .limit(amount)
                .toList();
        this.money.addAll(money); //Adiciona o dinheiro ao investimento
    }

    @Override
    public String toString() {
        return super.toString() + "InvestmentWallet{" +
                "investment=" + investment +
                ", account=" + account +
                '}';
    }
}
