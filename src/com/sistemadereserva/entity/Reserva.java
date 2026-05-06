package com.sistemadereserva.entity;

public class Reserva {
    private  String nomeHospede;
    private String tipoQuarto;
    private int numeroDiasDiaria;
    private double valorDiaria;

    // construct with four parameter
    public Reserva(String nomeHospede, String tipoQuarto, int numeroDiasDiaria){

        this.nomeHospede = nomeHospede;
        this.tipoQuarto = tipoQuarto;
        this.numeroDiasDiaria = numeroDiasDiaria;
        this.valorDiaria = valorDiaria;


    }

    public String getNomeHospede(){
        return nomeHospede;
    }

    public void setNomeHospede (String nomeHospede){
        this.nomeHospede = nomeHospede;
    }

    public String getTipoQuarto(){
        return tipoQuarto;
    }

    public void setTipoQuarto (String tipoQuarto){
        this.tipoQuarto = tipoQuarto;
    }

    public int getNumeroDiasDiaria(){
        return numeroDiasDiaria;
    }

    public void setNumeroDiasDiaria (int numeroDiasDiaria){
        this.numeroDiasDiaria = numeroDiasDiaria;
    }

    public double getValorDiaria(){
        return valorDiaria;
    }

    public void setValorDiaria (double valorDiaria){
        this.valorDiaria = valorDiaria;
    }

    public double calcularValorTotal (){
        return numeroDiasDiaria * valorDiaria;
    }

}
