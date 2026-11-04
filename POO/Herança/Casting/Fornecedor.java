public class Fornecedor extends Pessoa{
	private float valorDoCredito;
	private float valorDaDivida; 
	
	public Fornecedor(String nome, String endereco, String telefone, float valorDeCredito, float valorDaDivida) {
		super(nome, endereco, telefone);
		this.valorDoCredito = valorDoCredito;
		this.valorDaDivida = valorDaDivida;
	}
	
	public float obterSaldo(){
		return valorDoCredito - valorDaDivida;
	}
	
	public float getValorDoCredito(){
		return valorDoCredito;
	}
	
	public void setValorDoCredito(float valorDoCredito){
		this.valorDoCredito = valorDoCredito;
	}
	
	public float getValorDaDivida(){
		return valorDaDivida;
	}
	
	public void setValorDaDivida(float valorDaDivida){
		this.valorDaDivida = valorDaDivida;
	}
	
	
	
	
	
}
