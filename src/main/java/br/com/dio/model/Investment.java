package br.com.dio.model;

public record Investment(
        long id, //Identificador do investimento
        long tax, //Taxa de retorno do investimento
        long initialFunds) //Fundos iniciais do investimento
{
    @Override
    public String toString() {
        return "Investment{" +
                "id=" + id +
                ", tax=" + tax + "%" +
                ", initialFunds=" + (initialFunds / 100) + "," + (initialFunds % 100) +
                '}';
    }
}
