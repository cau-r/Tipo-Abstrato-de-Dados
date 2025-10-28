package Questao4;

public class Racional implements IRacional {
    private int numerador;
    private int denominador;

    public Racional(int numerador, int denominador) {
        if (denominador == 0) {
            throw new IllegalArgumentException("Denominador não pode ser zero.");
        }
        this.numerador = numerador;
        this.denominador = denominador;
    }

    public int getNumerador() {
        return numerador;
    }

    public int getDenominador() {
        return denominador;
    }

    @Override
    public void CriarRacional() {
    }

    @Override
    public void SomarRacional() {

    }

    @Override
    public void MultiplicarRacional() {

    }

    @Override
    public void TestarIgualdade() {

    }
}
