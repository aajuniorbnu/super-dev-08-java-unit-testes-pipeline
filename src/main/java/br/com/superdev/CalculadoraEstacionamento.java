package br.com.superdev;

public class CalculadoraEstacionamento {

    public int calcularHorasCobradas(int minutos) {
        if (minutos <= 15) {
            return 0;
        }
        return Math.ceilDiv(minutos, 60);
    }
}