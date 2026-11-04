public class ContaEspecial extends ContaBancaria{
	
	private Double limite; 
	
	public ContaEspecial(Pessoa cliente, int numeroDaConta, Double saldo, Double limite){
		super(cliente, numeroDaConta, saldo);
		this.limite = limite;
	}
	
	@Override
	public boolean sacar(Double valor){
		if(this.saldo <= limite){
			this.saldo -= valor;
			return true;
		}
		return false;
	}
	
	public Double getLimite(){
		return limite;
	}
	
	public void setLimite(Double limite){
		this.limite = limite;
	}
}
