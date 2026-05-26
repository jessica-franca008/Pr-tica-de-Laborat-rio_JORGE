public class Aluno {
    private String cpf;
    private String rg;
    private String nome;
    private String endereco;
    private String telefone;

    public Aluno(String cpf, String rg, String nome, String endereco, String telefone) {
        this.cpf = cpf;
        this.rg = rg;
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public String getCpf() {
        return cpf;
    }
    public String getRg() {
        return rg;
    }
    public String getNome() {
        return nome;
    }
    public String getEndereco() {
        return endereco;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public void setRg(String rg) {
        this.rg = rg;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void incluir(Aluno a) {
        // logica para incluir um aluno
    }
    public void alterar(Aluno a) {
        // Logica para alterar um aluno
    }
    public void excluir(Aluno a) {
        // Lógica para excluir um aluno
    }
    public void pesquisarPeloNome(String nome) {
        // Logica para pesquisar um aluno pelo nome
    }
    public void listarTodos() {
        // Lógica para listar todos os alunos
    }
    

}