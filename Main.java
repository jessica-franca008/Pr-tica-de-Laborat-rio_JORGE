public class Main{
    public static void main(String[] args) {
        //CURSOS

        Curso curso1 = new Curso();
        Curso curso2 = new Curso();
        Curso curso3 = new Curso();
        Curso curso4 = new Curso();
        Curso curso5 = new Curso();

        curso1.setCodigo(101);
        curso1.setNome("Matemática");
        curso1.setPreRequisito("Nenhum");
        curso1.setCargaHora(60);
        curso1.setValor(300);

        curso2.setCodigo(102);
        curso2.setNome("Português");
        curso2.setPreRequisito("Nenhum");
        curso2.setCargaHora(60);
        curso2.setValor(350);

        curso3.setCodigo(103);
        curso3.setNome("História");
        curso3.setPreRequisito("Nenhum");
        curso3.setCargaHora(60);
        curso3.setValor(400);

        curso4.setCodigo(104);
        curso4.setNome("Geografia");
        curso4.setPreRequisito("Nenhum");
        curso4.setCargaHora(60);
        curso4.setValor(450);

        curso5.setCodigo(105);
        curso5.setNome("Ciências");
        curso5.setPreRequisito("Nenhum");
        curso5.setCargaHora(60);
        curso5.setValor(500);

        //TURMAS
        Turma turma1 = new Turma(
                1,
                "Manhã",
                "01/08/2025",
                "30/11/2025",
                8,
                12,
                30
        );

        Turma turma2 = new Turma(
                2,
                "Tarde",
                "01/08/2025",
                "30/11/2025",
                13,
                17,
                25
        );

        Turma turma3 = new Turma(
                3,
                "Noite",
                "01/08/2025",
                "30/11/2025",
                18,
                22,
                40
        );

        Turma turma4 = new Turma(
                4,
                "Manhã",
                "01/09/2025",
                "15/12/2025",
                8,
                12,
                20
        );

        Turma turma5 = new Turma(
                5,
                "Noite",
                "01/09/2025",
                "15/12/2025",
                18,
                22,
                90
        );

        //ALUNOS

        Aluno aluno1 = new Aluno(
                "847.231.120-11",
                "1234567",
                "Jessica",
                "Rua A",
                "99999-1111"
        );

        Aluno aluno2 = new Aluno(
                "529.874.320-22",
                "2345678",
                "Joseane",
                "Rua B",
                "99999-2222"
        );

        Aluno aluno3 = new Aluno(
                "741.963.850-33",
                "3456789",
                "João",
                "Rua J",
                "99999-3333"
        );

        Aluno aluno4 = new Aluno(
                "963.258.140-44",
                "4567890",
                "Julia",
                "Rua J",
                "99999-4444"
        );

        Aluno aluno5 = new Aluno(
                "258.741.960-55",
                "5678901",
                "Luiz",
                "Rua L",
                "99999-5555"
        );

        //EXIBIÇÃO

        System.out.println("-- CURSOS ---");

        System.out.println(
                curso1.getCodigo() + " - " + curso1.getNome()
        );

        System.out.println(
                curso2.getCodigo() + " - " + curso2.getNome()
        );

        System.out.println(
                curso3.getCodigo() + " - " + curso3.getNome()
        );

        System.out.println(
                curso4.getCodigo() + " - " + curso4.getNome()
        );

        System.out.println(
                curso5.getCodigo() + " - " + curso5.getNome()
        );

        System.out.println("\n--- TURMAS -");

        System.out.println(
                "Código: " + turma1.getCodigo() +
                " | Turno: " + turma1.getTurno()
        );

        System.out.println(
                "Código: " + turma2.getCodigo() +
                " | Turno: " + turma2.getTurno()
        );

        System.out.println(
                "Código: " + turma3.getCodigo() +
                " | Turno: " + turma3.getTurno()
        );

        System.out.println(
                "Código: " + turma4.getCodigo() +
                " | Turno: " + turma4.getTurno()
        );

        System.out.println(
                "Código: " + turma5.getCodigo() +
                " | Turno: " + turma5.getTurno()
        );

        System.out.println("\n---ALUNOS ---");

        System.out.println(
                aluno1.getNome() +
                " - CPF: " + aluno1.getCpf()
        );

        System.out.println(
                aluno2.getNome() +
                " - CPF: " + aluno2.getCpf()
        );

        System.out.println(
                aluno3.getNome() +
                " - CPF: " + aluno3.getCpf()
        );

        System.out.println(
                aluno4.getNome() +
                " - CPF: " + aluno4.getCpf()
        );

        System.out.println(
                aluno5.getNome() +
                " - CPF: " + aluno5.getCpf()
        );
    }
}