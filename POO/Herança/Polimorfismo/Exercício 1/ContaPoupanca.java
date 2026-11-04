public class ContaPoupanca extends ContaBancaria{
	
	private int diaDeRendimento; 
	
	public ContaPoupanca(Pessoa cliente, int numeroDaConta, Double saldo, int diaDeRendimento){
		super(cliente, numeroDaConta, saldo);
		this.diaDeRendimento = diaDeRendimento;
	}
	
	public Double calcularNovoSaldo(Double taxa){
		if(this.saldo != null && taxa != null){
			Double rendimento = this.saldo * taxa;
			this.saldo += rendimento;
			return this.saldo;
		}
		return null;
	}
	
	public int getDiaDeRendimento(){
		return diaDeRendimento;
	}
	
	public void setDiaDeRendimento(int diaDeRendimento){
		this.diaDeRendimento = diaDeRendimento;
	}
	
	
	
}
