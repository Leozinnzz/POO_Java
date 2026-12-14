public class Vendedor extends Empregado{
	
	private Double totalVendas; 
	private Double comissao; 
	
	
	public Vendedor(String nome, String endereco, String telefone, int codigoSetor, Double salarioBase, Double imposto, Double totalVendas, Double comissao){
		super(nome, endereco, telefone, codigoSetor, salarioBase, imposto); 
		this.totalVendas = totalVendas; 
		this.comissao = comissao;
	}
	
	@Override 
	public Double calculaSalario() {
		return (this.getSalarioBase() - this.getImposto()) + totalVendas * comissao;
	}
	
	public Double getTotalVendas() {
		return totalVendas;
	}

	public void setTotalVendas(Double totalVendas) {
		this.totalVendas = totalVendas;
	}

	public Double getComissao() {
		return comissao;
	}

	public void setComissao(Double comissao) {
		this.comissao = comissao;
	}
}
