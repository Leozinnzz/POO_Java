public class Biblioteca{
	
	private Funcionario[] funcionarios;
	
	public Biblioteca(){
		funcionarios = new Funcionario[10];
	}
	
	public boolean adicionaFuncionario(Bibliotecario b) {
		for(int i = 0; i < funcionarios.length; i++) {
			if(funcionarios[i] == null) {
				funcionarios[i] = b;
				return true;
			}
			continue;
		}
		return false;
	}
	
	public boolean adicionaFuncionario(Auxiliar a) {
		for(int i = 0; i < funcionarios.length; i++) {
			if(funcionarios[i] == null) {
				funcionarios[i] = a;
				return true;
			}
			continue;
		}
		return false;
	}
	
	
	public boolean adicionaFuncionario(Atendente at) {
		for(int i = 0; i < funcionarios.length; i++) {
			if(funcionarios[i] == null) {
				funcionarios[i] = at;
				return true;
			}
			continue;
		}
		return false;
	}
	
	public boolean excluiFuncionario(String nome) {
		for(int i = 0; i < funcionarios.length; i++) {
			if(funcionarios[i] != null) {
				if(funcionarios[i].getNome().equalsIgnoreCase(nome)){
					funcionarios[i] = null;
					return true;
				}
			}
			continue;
		}
		return false;
	}
	
	public Funcionario buscaFuncionario(String nome){
		for(int i = 0; i < funcionarios.length; i++) {
			if(funcionarios[i] != null) {
				if(funcionarios[i].getNome().equalsIgnoreCase(nome)) {
					return funcionarios[i];
				}
			}
		}
		return null;
	}
	
	public Double mostraSalario(String nome){
		Funcionario f = buscaFuncionario(nome);
		if(f != null)
			return f.calculaSalario();
		return 0.0;
	}
	
	public String executaTarefa(Funcionario f, String tipo){
		if(f == null){
			return "Funcionário nulo, não é possível executar tarefa.";
		}

		if(f instanceof Bibliotecario){
			Bibliotecario b = (Bibliotecario) f;
			return b.processarEmprestimo(tipo);
		}
		
		else if (f instanceof Auxiliar){
			Auxiliar a = (Auxiliar) f; 
			return a.organizarLivros(tipo);
		}
		
		else if (f instanceof Atendente){
			Atendente at = (Atendente) f; 
			return at.atenderUsuario(tipo);
		}
		
		return "Função desconhecida";
	}
	
	public Funcionario[] getFuncionarios(){
		return funcionarios;
	}
	
	public void setFuncionarios(Funcionario funcionarios[]){
		this.funcionarios = funcionarios;
	}
	
}
