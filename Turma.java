public class Turma{
    private int codigo;
    private String turno;
    private String dataInicio;
    private String dataFim;
    private int horaInicio;
    private int horaFim;
    private int quantidadeVagas;

    public Turma(int codigo, String turno, String dataInicio, String dataFim, int horaInicio, int horaFim, int quantidadeVagas) {
        this.codigo = codigo;
        this.turno = turno;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.horaInicio = horaInicio;
        this.horaFim = horaFim;
        this.quantidadeVagas = quantidadeVagas;
    }

    public int getCodigo() {
        return codigo;
    }
    public String getTurno() {
        return turno;
    }
    public String getDataInicio() {
        return dataInicio;
    }
    public String getDataFim() {
        return dataFim;
    }
    public int getHoraInicio() {
        return horaInicio;
    }
    public int getHoraFim() {
        return horaFim;
    }
    public int getQuantidadeVagas() {
        return quantidadeVagas;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public void setTurno(String turno) {
        this.turno = turno;
    }
    public void setDataInicio(String dataInicio) {
        this.dataInicio = dataInicio;
    }
    public void setDataFim(String dataFim) {
        this.dataFim = dataFim;
    }
    public void setHoraInicio(int horaInicio) {
        this.horaInicio = horaInicio;
    }
    public void setHoraFim(int horaFim) {
        this.horaFim = horaFim;
    }
    public void setQuantidadeVagas(int quantidadeVagas) {
        this.quantidadeVagas = quantidadeVagas;
    }

    public void incluir(Turma t) {
        // Logica para incluir uma turma
    }
    public void alterar(Turma t) {
        // Logica para alterar uma turma
    }
    public void excluir(Turma t) {
        // Logica para excluir uma turma
    }
    public void pesquisarPeloCodigo(int codigo) {
        // Logica para pesquisar uma turma pelo código
    }
    public void listarTodos() {
        // Logica para listar todas as turmas
    }
}