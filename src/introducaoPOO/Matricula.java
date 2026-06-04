package introducaoPOO;

public class Matricula {
	Estudante estudante;
	double nota1,nota2;
	
	Matricula(Estudante estudante, double nota1, double nota2){
		this.estudante=estudante;
		this.nota1=nota1;
		this.nota2=nota2;
	}
	double calcularMedia() {
		return (nota1 + nota2)/2;
	}
	String obterSituacao() {
		if(calcularMedia()>=7) {
			return "Aprovado";
		}else {
			return "Reprovado";
		}
	}
	public String toString() {
		return "Matricula: "+estudante.matricula+" Nome: "+estudante.nome+"Nota 1:" + nota1 + " Nota 2" + nota2 + " Média: " + calcularMedia() + " Situação: " + obterSituacao();
	}
}
