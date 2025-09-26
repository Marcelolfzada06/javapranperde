public class Aluno extends Pessoa {
    private int Matricula;
    private double nota1, nota2, nota3;
    private double media;


    public Aluno() {}

    public Aluno(String nome, int mat) {
        super(nome);
        this.Matricula = mat;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public void setNota3(double nota3) {
        this.nota3 = nota3;
    }

    public void calcularMedia() {
        media = (nota1 + nota2 + nota3) / 3;
    }

    public double getMedia() {
        return media;
    }
    public int getMatricula() {
        return Matricula;
    }
}

