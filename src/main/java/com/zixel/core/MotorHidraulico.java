package com.zixel.core;

public class MotorHidraulico implements MotorControlavel{
    private int velocidade = 0;

    @Override
    public void definirVelocidade(int velocidadeEscolhida){
        if (velocidadeEscolhida > VELOCIDADE_MAXIMA ||
            velocidadeEscolhida < VELOCIDADE_MINIMA) {
        throw new IllegalArgumentException("velocidade invalida");
    }
        this.velocidade = velocidadeEscolhida;
    }
    @Override
    public int getVelocidade(){
        return velocidade;
    }
}