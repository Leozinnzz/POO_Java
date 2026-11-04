public class Auxiliar extends Funcionario {
	private String setor; 
	
	public Auxiliar(int registro, String setor, String nome, Double salario) {
		super(nome, salario, registro);
		this.setor = setor;
	}
	
	@Override
	public Double calculaSalario(){
		if(this.setor.equalsIgnoreCase("ACERVO"))
			return super.calculaSalario() + (super.calculaSalario() * 0.15);
		else if(this.setor.equalsIgnoreCase("LIMPEZA"))
			return super.calculaSalario() + (super.calculaSalario() * 0.05);
		return null;
	}
	
	public String organizarLivros(String genero) {
		return "Livros de [" + genero + "] organizados no [" + setor + "]";
	}
	
	public String getSetor(){
		return setor;
	}
	
	public void setSetor(String setor){
		this.setor = setor;
	}
}
