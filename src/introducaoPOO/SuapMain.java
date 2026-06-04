package introducaoPOO;
import java.util.Scanner;
public class SuapMain {
	static String lerTexto(String mensagem) {
		Scanner leitor = new Scanner(System.in);
		System.out.println(mensagem);
		return leitor.next();
	}
	static int lerInteiro(String mensagem) {
		Scanner leitor = new Scanner(System.in);
		System.out.println(mensagem);
		return leitor.nextInt();
	}
	static double lerDouble(String mensagem) {
		Scanner leitor = new Scanner(System.in);
		System.out.println(mensagem);
		return leitor.nextDouble();
	}
	//teste
	static void mostrarMenu() {
			System.out.println("1 - Cadastrar Estudante");
			System.out.println("2 - Cadastrar Componente");
			System.out.println("3 - Matricular Estudante em Componente");
			System.out.println("4 - Listar Estudantes");
			System.out.println("5 - Listar Componentes");
			System.out.println("6 - Listar Estudantes de Componente");
			System.out.println("0 - SAIR");
			}
	static void telaCadastrarEstudante(SistemaAcademico escola) {
		if(escola.totalEstudantes < escola.estudantes.length) {
			String nome = lerTexto("Digite o nome do aluno: ");
			int matricula = lerInteiro("Digite a matricula");
			String rua = lerTexto("Digite o nome da rua do aluno");
			int numeroDaRua = lerInteiro("Digite o numero da rua");
			String cidade = lerTexto("Digite a cidade");
			System.out.println(escola.cadastrarEstudante(nome, matricula, rua, numeroDaRua, cidade));
		}else {
			System.out.print("Capacidade de Estudantes Cheia");
		}
	}
	
	static void telaCadastrarCoponenteCurricular(SistemaAcademico escola) {
		if(escola.totalComponentes < escola.componentes.length) {
			String codigo = lerTexto("Digite o código do componente:");
			String nome = lerTexto("Digite o nome do componente");
			int cargaHoraria = lerInteiro("Digite a carga horaria:");
			int capacidade = lerInteiro("Digite a capacidade de matriculas do componente");
			System.out.println(escola.cadastrarComponenteCurricular(codigo, nome, cargaHoraria, capacidade));
		}else {
			System.out.println("Capacidaed de Componentes Cheia");
			}
	}
	static void telaMatricularEstudante(SistemaAcademico escola) {
		int matricula = lerInteiro("Digite a matricula: ");
		String codigoComponente = lerTexto("Digite o código do componente: ");
		double nota1 = lerDouble("Digite a nota 01");
		double nota2 = lerDouble("Digite a nota 02");
		System.out.println(escola.matricularEstudanteEmComponente(matricula, codigoComponente, nota1, nota2));
	}
	static void telaListarEstudantes(SistemaAcademico escola) {
	    if(escola.totalEstudantes > 0) {
	        System.out.println(escola.listarEstudantes()); 
	    } else {
	        System.out.println("Não há estudantes cadastrados");
	    }
	}
	static void telaListarComponentes(SistemaAcademico escola)	{
		if(escola.totalComponentes>0) {
			escola.listarComponentes();
		}else {
			System.out.println("Não há componentes cadastrados");
		}
	}
	static void telaListarEstudantesDeComponente(SistemaAcademico escola) {
	    String codigo = lerTexto("Digite o código do componente para a pesquisa: ");
	    // Deixe a classe SistemaAcademico fazer o trabalho de buscar e listar!
	    escola.listarEstudantesDeComponentes(codigo); 
	}
	public static void main(String[] args) {
		int capacidadeEstudantes = lerInteiro("Dgite a capacidade de ESTUDANTES da instituição ");
		int capacidadeComponentes = lerInteiro("Dgite a capacidade de COMPONENTES da instituição ");
		SistemaAcademico suap = new SistemaAcademico(capacidadeEstudantes, capacidadeComponentes);
		int opcao;
		do {
			mostrarMenu();
			opcao = lerInteiro("Digite a opcao: ");
			
			switch (opcao) {
			case 1: {
				telaCadastrarEstudante(suap);
				break;
			}
			case 2:{
				telaCadastrarCoponenteCurricular(suap);
				break;
			}
			case 3:{
				telaMatricularEstudante(suap);
				break;
			}
			case 4:{
				telaListarEstudantes(suap);
				break;
			}
			case 5:{
				telaListarComponentes(suap);
				break;
			}case 6:{
				telaListarEstudantesDeComponente(suap);
				break;
			}
			case 0:{
				System.out.println("Saindo!!!....");
				break;
			}
			default:
				System.out.println("Opção Invalida");
				break;
			}
		}while(opcao!=0);
	}

}
