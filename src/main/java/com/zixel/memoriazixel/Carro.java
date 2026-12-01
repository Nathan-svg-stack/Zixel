    package com.zixel.memoriazixel;
    import java.math.BigDecimal;
    public class Carro {
        private int id;
        private String marca;
        private String modelo;
        private int anoFabricacao;
        private int cilindrada;
        private BigDecimal potencia;
        private int velocidadeMaxima;
        private String problemasCronicos;
        public Carro(String marca,String modelo,int anoFabricacao,int cilindrada,
                     BigDecimal potencia, int velocidadeMaxima,String problemasCronicos){
            this.marca = marca;
            this.modelo = modelo;
            this.anoFabricacao = anoFabricacao;
            this.cilindrada = cilindrada;
            this.potencia = potencia;
            this.velocidadeMaxima = velocidadeMaxima;
            this.problemasCronicos = problemasCronicos;
        }

        public int getAnoFabricacao() {
            return anoFabricacao;
        }

        public int getCilindrada() {
            return cilindrada;
        }

        public int getVelocidadeMaxima() {
            return velocidadeMaxima;
        }

        public BigDecimal getPotencia() {
            return potencia;
        }

        public String getProblemasCronicos() {
            return problemasCronicos;
        }

        public String getMarca(){
            return marca;
        }
        public String getModelo(){
            return modelo;
        }
    public void setAnoFabricacao(int anoFabricacao){
    if (anoFabricacao <= 0){
        throw new IllegalArgumentException("ano invalido por favor informar um valor correto");

    }
        this.anoFabricacao = anoFabricacao;
    }
    public void setCilindrada(int cilindrada){
            if(cilindrada < 50 ){
                throw new IllegalArgumentException("informar motos, ciclomotores nao podem ser armazenados");
            }
            this.cilindrada = cilindrada;
        }
    public void setPotencia(BigDecimal potencia){
            if(potencia.compareTo(BigDecimal.ZERO) <= 0){
                throw new IllegalArgumentException("nao pode inserir uma potencia menor ou igual a 0");
            }
            this.potencia = potencia;
    }
    public void setVelocidadeMaxima(int velocidadeMaxima){
            if (velocidadeMaxima <= 0){
                throw new IllegalArgumentException("velocidade maxima nao pode ser menor ou igual a 0");
            }
            this.velocidadeMaxima = velocidadeMaxima;
    }
        public void setProblemasCronicos(String problemasCronicos) {
            this.problemasCronicos = problemasCronicos;
        }
    }

