package br.com.superdev;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadorPedidoTest {
    @Test
    void deveCalcularSubtotalQuandoPrecoDezEQunatidadeTres(){
        // O q sao os 3 AAA dos Testes?
        //Arrange: preprar e organiza o cenario de test
        CalculadoraPedido calculadora =  new CalculadoraPedido();

        //Act : executar o cenario de teste
        double subtotal = calculadora.calcularSubtotal(10.0, 3);
        //Assert: verificar o resultado do cenario de teste
        assertEquals(30.00, subtotal,0.001);
    }
    @Test
    void deveCalcularSubtotalQuandoPrecoDezenoveENoventaQuantidade(){
        CalculadoraPedido calculadora =  new CalculadoraPedido();
        double subtotal = calculadora.calcularSubtotal(19.90, 2);
        assertEquals(39.80, subtotal,0.001);
    }
    @Test
    void deveCalcularSubtotalQuandoPrecoDozeCinquentaQuantidadeTres(){
        CalculadoraPedido calculadora =  new CalculadoraPedido();
        double subtotal = calculadora.calcularSubtotal(12.50, 3);
        assertEquals(37.50, subtotal,0.001);
    }

    @Test

    void deveCalcularDescontoQuandoPercentualForVinteECinco() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double desconto = calculadora.calcularDesconto(80.00, 25);

        assertEquals(20.00, desconto, 0.001);
    }

        @Test
        void deveCalcularDescontoDeVinteReaisQuandoValorDuzentosEPercentualDez() {
            CalculadoraPedido calculadora = new CalculadoraPedido();
            double desconto = calculadora.calcularDesconto(200.00, 10);

            assertEquals(20.00, desconto, 0.001);
        }
        @Test
        void deveRetornarDescontoZeroQuandoPercentualZero() {
            CalculadoraPedido calculadora = new CalculadoraPedido();
            double desconto = calculadora.calcularDesconto(150.00, 0);

            assertEquals(0.00, desconto, 0.001);
        }
}

