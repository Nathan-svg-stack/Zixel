package com.zixel.core;

public interface MotorControlavel {
    int VELOCIDADE_MAXIMA = 100;
    int VELOCIDADE_MINIMA = -100;
    void definirVelocidade(int velocidadeEscolhida);

    int getVelocidade();
}
