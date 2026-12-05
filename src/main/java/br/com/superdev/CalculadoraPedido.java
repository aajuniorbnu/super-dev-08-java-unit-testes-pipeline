package br.com.superdev;

public class CalculadoraPedido {
    public double calcularSubtotal(double precoUnitario, int quantidade){

        double subtotal = precoUnitario * quantidade;
        //Arredonda para 2 casas decimais(centavos)
        return Math.round(subtotal * 100) / 100.0;
    }
    public double calcularDesconto(double valor, double percentual){
        double desconto = valor * percentual / 100;
        return Math.round(desconto * 100) / 100.0;
    }
    public double calcularValorFinal(double precoUnitario, int quantidade, double percentualDesconto){
        double percentualAplicado = percentualDesconto;
        if(quantidade >= 10){
            percentualAplicado = percentualAplicado + 5;
        }
        if(percentualAplicado > 50){
            percentualAplicado = 50;
        }
        double subtotal = calcularSubtotal(precoUnitario, quantidade);
        double desconto = calcularDesconto(subtotal, percentualAplicado);
        double valorTotal = subtotal - desconto;
        return Math.round(valorTotal * 100) / 100.0;
    }

}
