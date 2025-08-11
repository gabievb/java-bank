package br.com.dio.repository;

import br.com.dio.exception.AccountWithInvestmentException;
import br.com.dio.exception.InvestimentNotFoundException;
import br.com.dio.exception.WalletNotFoundException;
import br.com.dio.model.AccountWallet;
import br.com.dio.model.Investment;
import br.com.dio.model.InvestmentWallet;

import java.util.ArrayList;
import java.util.List;

import static br.com.dio.repository.CommonsRepository.checkFundsForTransaction;

public class InvestmentRepository {
    private long nextId = 0; //Identidicador único para cada investimento
    private final List<Investment> investments = new ArrayList<>();
    private final List<InvestmentWallet> wallets = new ArrayList<>();

    //Criando um investimento
    public Investment create(final long tax, final long initialFunds){
        this.nextId ++;
        var investment = new Investment(this.nextId, tax, initialFunds);
        investments.add(investment);
        return investment;
    }

    //Criando uma carteira de investimento
    public InvestmentWallet initInvestment(final AccountWallet account, final long id){
       if(!wallets.isEmpty()) {
           var accountInUse = wallets.stream()
                   .map(InvestmentWallet::getAccount)
                   .toList();
           if (accountInUse.contains(account)) {
               throw new AccountWithInvestmentException("A conta '" + account + "' já possui um investimento");
           }
       }
      var investment= findById(id);
      checkFundsForTransaction(account, investment.initialFunds());
      var wallet = new InvestmentWallet(investment, account, investment.initialFunds());
      wallets.add(wallet);
      return wallet;
    }

    //Depositar dinheiro na carteira de investimento
    public InvestmentWallet deposit(final String pix, final long funds){
       var wallet = findWalletByAccountPix(pix);
       wallet.addMoney(wallet.getAccount().reduceMoney(funds), wallet.getServiceType(), "Investimento");
       return wallet;
    }

    //Sacar dinheiro da carteira de investimento
    public InvestmentWallet withDraw(final String pix, final long funds){
        var wallet = findWalletByAccountPix(pix);
        checkFundsForTransaction(wallet, funds);
        wallet.getAccount().addMoney(wallet.reduceMoney(funds), wallet.getServiceType(), "Saque de investimentos");
        if(wallet.getFunds() == 0){
            wallets.remove(wallet);
        }
        return wallet;
    }

    // Atualiza o valor da carteira de investimento
    public void updateAmount(){
        wallets.forEach(u -> u.updateAmount(u.getInvestment().tax()));
    }

    //Buscar investimento por id
    public Investment findById(final long id){
        return investments.stream()
                .filter(i -> i.id() == id)
                .findFirst()
                .orElseThrow(
                        () -> new InvestimentNotFoundException("O investimento '" + id + "' não foi encontrado!")
                );
    }

    //Buscar carteira de investimento por pix da conta
    public InvestmentWallet findWalletByAccountPix (final String pix){
        return wallets.stream()
                .filter(w -> w.getAccount().getPix().contains(pix))
                .findFirst()
                .orElseThrow(
                        () -> new WalletNotFoundException("A carteira não foi encontrada!")
                );
    }

    //Listar todas as carteiras de investimento
    public List<InvestmentWallet> listWallets() {
        return this.wallets;
    }

    //Listar todos os investimentos
    public List<Investment> list(){
        return this.investments;
    }
}
