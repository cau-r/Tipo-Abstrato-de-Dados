package Questao7;

public class PetShop implements IPetShop{
    private String nomePet;
    private String telefoneTutor;
    private String dataNascimentoPet;
    private String raca;
    public String getNomePet() {
        return nomePet;
    }
    public void setNomePet(String nomePet) {
        this.nomePet = nomePet;
    }
    public String getTelefoneTutor() {
        return telefoneTutor;
    }
    public void setTelefoneTutor(String telefoneTutor) {
        this.telefoneTutor = telefoneTutor;
    }
    public String getDataNascimentoPet() {
        return dataNascimentoPet;
    }
    public void setDataNascimentoPet(String dataNascimentoPet) {
        this.dataNascimentoPet = dataNascimentoPet;
    }
    public String getRaca() {
        return raca;
    }
    public void setRaca(String raca) {
        this.raca = raca;
    }
    public PetShop(String nomePet, String telefoneTutor, String dataNascimentoPet, String raca) {
        this.nomePet = nomePet;
        this.telefoneTutor = telefoneTutor;
        this.dataNascimentoPet = dataNascimentoPet;
        this.raca = raca;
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
    public void Remover() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Remover'");
    }

}
