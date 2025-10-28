package Questao13;

import java.util.ArrayList;
import java.util.List;

public class Campeonato implements ICampeonato {
    private String nome;
    private List<List> timesParticipantes;
    private ArrayList<List> sistemaPontuacao;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<List> getTimesParticipantes() {
        return timesParticipantes;
    }

    public void setTimesParticipantes(List<List> timesParticipantes) {
        this.timesParticipantes = timesParticipantes;
    }

    public ArrayList<List> getSistemaPontuacao() {
        return sistemaPontuacao;
    }

    public void setSistemaPontuacao(ArrayList<List> sistemaPontuacao) {
        this.sistemaPontuacao = sistemaPontuacao;
    }

    public Campeonato(String nome, List<List> timesParticipantes, ArrayList<List> sistemaPontuacao) {
        this.nome = nome;
        this.timesParticipantes = timesParticipantes;
        this.sistemaPontuacao = sistemaPontuacao;
    }

    @Override
    public void Adicionar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Adicionar'");
    }

    @Override
    public void Excluir() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Excluir'");
    }

    @Override
    public void Atualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Atualizar'");
    }

    @Override
    public void Listar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Listar'");
    }

}
