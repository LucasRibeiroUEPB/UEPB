package introducaoPOO;

public class ComponenteCurricular {
	String codigo;
	String nome;
	int cargaHoraria;
	Matricula[] matriculas;
	int totalMatriculas;
	
	ComponenteCurricular(String codigo, String nome, int cargaHoraria, int capacidadeDeMatriculas){
		this.codigo = codigo;
		this.nome = nome;
		this.cargaHoraria = cargaHoraria;
		matriculas = new Matricula[capacidadeDeMatriculas];
		totalMatriculas = 0;
	}
	String matricularEstudante(Estudante estudante, double nota1, double nota2) {
		Matricula novaMatricula = new Matricula(estudante, nota1, nota2);
		matriculas[totalMatriculas] = novaMatricula;
		totalMatriculas++;
		return("Aluno Matriculado com Sucesso");
	}
	boolean estudanteJaMatricula(Estudante estudante) {
		for(Matricula minhasMatriculas: matriculas) {
			if(minhasMatriculas.estudante == estudante) {
				return true;
			}
		}return false;
	}
	
	String listarMatriculas() {
		String resultado = "";
		for(Matricula minhasMatriculas : matriculas) {
			resultado += "Matricula: " + minhasMatriculas.estudante.matricula + " - Nome: " + minhasMatriculas.estudante.nome + "\n";
		}return resultado;
	}
	
	public String toString() {
		return "Codigo: " +codigo+ " Nome: " + nome + "Carga Horaria: " + cargaHoraria + " Total de Matriculas: " + totalMatriculas;
	}
}
