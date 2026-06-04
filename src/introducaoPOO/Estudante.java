package introducaoPOO;

public class Estudante {
	String nome;
	int matricula;
	Endereco endereco;
	
	Estudante(String nome, int matricula, Endereco endereco){
		this.nome = nome;
		this.matricula = matricula;
		this.endereco = endereco;
	}
	
	
	public String toString() {
		return "Nome: " + nome + " Matrícula: " +matricula+ " Endereço: " +endereco.rua+", "+endereco.numerodarua+" - "+endereco.cidade+"\n"; 
	}
}
