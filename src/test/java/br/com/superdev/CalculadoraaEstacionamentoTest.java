package br.com.superdev;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraaEstacionamentoTest {
    @Test
    void deveCobrar0HorasPara10Minutos(){
        //Arrange
        CalculadoraEstacionamento calculadora = new CalculadoraEstacionamento();
        int minutos = 10;

        //Act
        int horas = calculadora.calcularHorasCobradas(minutos);

        //Assert
        assertEquals(0, horas);
    }
    @Test
    void deveCobrar0HorasPor15Minutos(){
        CalculadoraEstacionamento calculadora = new CalculadoraEstacionamento();
        int minutos = 15;
        int horas = calculadora.calcularHorasCobradas(minutos);
        assertEquals(0, horas);
    }
    @Test
    void deveCobrar1HoraPor16Minutos(){
        CalculadoraEstacionamento calculadora = new CalculadoraEstacionamento();
        int minutos = 16;
        int horas = calculadora.calcularHorasCobradas(minutos);
        assertEquals(1, horas);

    }
    @Test
    void deveCobrar1horaPor60Minutos(){
        CalculadoraEstacionamento calculadora = new CalculadoraEstacionamento();
        int minutos = 60;
        int horas = calculadora.calcularHorasCobradas(minutos);
        assertEquals(1, horas);
    }
    @Test
    void deveCobrar2HorasPor61Minutos(){
        CalculadoraEstacionamento calculadora = new CalculadoraEstacionamento();
        int minutos = 61;
        int horas = calculadora.calcularHorasCobradas(minutos);
        assertEquals(2, horas);
    }



}
