package introducaoPOO;

public class Endereco {
	String rua;
	int numerodarua;
	String cidade;
	
	Endereco(String rua, int numerodarua, String cidade){
		this.rua=rua;
		this.numerodarua=numerodarua;
		this.cidade=cidade;
		}
		
    public String toString() {
        return "Endereco [rua: " + rua + ", número: " + numerodarua + ", cidade: " + cidade + "]";
    }

}
