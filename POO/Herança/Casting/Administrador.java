public class Administrador extends Empregado{
	private float ajudaDeCusto;
	
	
	public Administrador(String nome, String endereco, String telefone, int codigoSetor, float salarioBase, int descontos, float ajudaDeCusto) {
		super(nome, endereco, telefone, codigoSetor, salarioBase, descontos);
		this.ajudaDeCusto = ajudaDeCusto;
	}
	
	public float getAjudaDeCusto(){
		return ajudaDeCusto;
	}
	
	public void setAjudaDeCusto(float ajudaDeCusto){
		this.ajudaDeCusto = ajudaDeCusto;
	}
	
	@Override
	public float calcularSalario() {
		return this.getSalarioBase() - this.getDescontos() + ajudaDeCusto;
	}
	
}
