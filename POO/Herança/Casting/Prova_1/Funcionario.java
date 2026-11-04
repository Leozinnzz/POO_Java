public class Funcionario {
	private String nome; 
	private Double salario;
	private int registro; 
	
	public Funcionario(String nome, Double salario, int registro){
		this.nome = nome; 
		this.salario = salario; 
		this.registro = registro;
	}
	
	public Double calculaSalario(){
		return salario * 0.9;
	}  
	
	public String getNome() {
        return nome;
    }

    public Double getSalario() {
        return salario;
    }

    public int getRegistro() {
        return registro;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public void setRegistro(int registro) {
        this.registro = registro;
    }
	
}
