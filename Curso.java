public class Curso {
    private int codigo;
    private String nome;
    private String preRequisito;
    private int cargaHora;
    private double valor;

    public Curso(int codigo, String nome, String preRequisito, int cargaHora, double valor) {
        this.codigo = codigo;
        this.nome = nome;
        this.preRequisito = preRequisito;
        this.cargaHora = cargaHora;
        this.valor = valor;
    }
    
    public Curso(){
      
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getPreRequisito() {
        return preRequisito;
    }

    public int getCargaHora() {
        return cargaHora;
    }

    public double getValor() {
        return valor;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setPreRequisito(String preRequisito) {
        this.preRequisito = preRequisito;
    }
    public void setCargaHora(int cargaHora) {
        this.cargaHora = cargaHora;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }

    public void incluir(Curso c) {

    }
    public void alterar(Curso c) {
        
    }
    public void excluir(Curso c) {
        
    }
    public void pesquisarPeloNome(String nome) {
        
    }
    public void listarTodos() {
        
    }
}
    

