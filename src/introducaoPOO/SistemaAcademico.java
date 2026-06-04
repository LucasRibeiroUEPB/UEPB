package introducaoPOO;

public class SistemaAcademico {
	Estudante[] estudantes;
	ComponenteCurricular[] componentes;
	int totalEstudantes;
	int totalComponentes;
	
	SistemaAcademico(int capacidadeEstudantes, int capacidadeComponentes){
		estudantes = new Estudante[capacidadeEstudantes];
		componentes = new ComponenteCurricular[capacidadeComponentes];
	}
	String cadastrarEstudante(String nome, int matricula, String rua, int numerodarua, String cidade) {
		Endereco novoEndereco = new Endereco(rua, numerodarua, cidade);
		estudantes[totalEstudantes] = new Estudante(nome, matricula, novoEndereco);
		totalEstudantes++;
		return "aluno cadastrado";		
	}
	String cadastrarComponenteCurricular(String codigo, String nome, int cargaHoraria, int capacidadeDeMatriculas) {
		componentes[totalComponentes] = new ComponenteCurricular(codigo, nome, cargaHoraria, capacidadeDeMatriculas);
		totalComponentes++;
		return "Componente cadastrado";
	}
	String matricularEstudanteEmComponente(int matricula, String codigoComponente, double nota1, double nota2) {
		Estudante estudanteEncontrado = null;
		boolean confirmacaoEstudante = false;
		boolean confirmacaoMtricula = false;
		for(int i = 0; i < totalEstudantes;i++) {
			if(estudantes[i] != null && estudantes[i].matricula == matricula) {
				estudanteEncontrado = estudantes[i];
				confirmacaoEstudante = true;
			}
		}
		if(confirmacaoEstudante) {
			for (int i = 0; i < totalComponentes; i++){
				if(componentes[i].codigo.equalsIgnoreCase(codigoComponente)) {
					componentes[i].matricularEstudante(estudanteEncontrado, nota1, nota2);
					confirmacaoMtricula = true;
					}
				}
			
			}
		if(confirmacaoEstudante==false) {
			return "Estudante nao encontrado";
		}else if(confirmacaoMtricula==false) {
			return "Matricula nao encontrada";
		}else {
			return "Estudante cadastrado com sucesso";
		}
	}
	
	Estudante buscarEstudantePorMatricula(int matricula) {
		for(Estudante meusEstudantes : estudantes) {
			if (meusEstudantes.matricula == matricula){
				return meusEstudantes;
				}		
			}
		return null;
	}
	ComponenteCurricular buscarComponentePorCodigo(String codigo) {
		for(ComponenteCurricular meusComponentes : componentes) {
			if (meusComponentes != null && meusComponentes.codigo.equalsIgnoreCase(codigo)){
				return meusComponentes;
				}		
			}
		return null;
	}
	String listarEstudantes() {
		String listaCompleta = "";
		for(Estudante meusEstudantes : estudantes) {
				if(meusEstudantes != null) {
					listaCompleta += meusEstudantes.toString();
				}
			}	
		return listaCompleta;
	}	
	void listarComponentes() {
		for(ComponenteCurricular meusComponentes : componentes) {
			if(meusComponentes != null) {
				System.out.println(meusComponentes);	
			}
			
		}
	}
	void listarEstudantesDeComponentes(String codigoComponentes) {
	    for (ComponenteCurricular meusComponentes : componentes) {
	        // 1. Validamos se a posição não é nula antes de ler o código
	        if (meusComponentes != null && meusComponentes.codigo.equalsIgnoreCase(codigoComponentes)) {
	            
	            System.out.println("Componente: " + meusComponentes.nome);
	            System.out.println("--- Alunos Matriculados ---");
	            
	            // 2. Criamos um loop para navegar pelas matrículas DESTE componente
	            // (Estou usando o loop 'for-each' que você usou nos outros métodos)
	            for (Matricula m : meusComponentes.matriculas) {
	                
	                // 3. Se a matrícula existir (não for nula), o Java vai disparar 
	                // o seu toString() da classe Matricula com sucesso!
	                if (m != null) {
	                    System.out.println(m); 
	                }
	            }
	            return; // Encontrou o componente, imprimiu e encerra o método
	        }
	    }
	    System.out.println("Componente curricular não encontrado.");
	}
				
}
