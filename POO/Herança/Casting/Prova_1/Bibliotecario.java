public class Bibliotecario extends Funcionario{
	private String cargo; 
	
	public Bibliotecario(int registro, String cargo, String nome, Double salario){
		super(nome, salario, registro);
		this.cargo = cargo;
	}
	
	@Override 
	public Double calculaSalario(){
		if(this.cargo.equalsIgnoreCase("SENIOR")) 
			return super.calculaSalario() + (super.calculaSalario() * 0.3);
		else if (this.cargo.equalsIgnoreCase("JUNIOR"))
			return super.calculaSalario() + (super.calculaSalario() * 0.1);
		else 
			return 0.0;
	}
	
	public String processarEmprestimo(String livro) {
		return "Emprestimo de [" + livro + "] processado por [" + cargo + "].";
	}
	
	
	public String getCargo(){
		return cargo;
	}
	
	public void setCargo(String cargo){
		this.cargo = cargo;
	}
	
}
