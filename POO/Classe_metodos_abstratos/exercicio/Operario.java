public class Operario extends Empregado {
	
	private Double valorDeProducao; 
	private Double comissao;
	
	public Operario(String nome, String endereco, String telefone, int codigoSetor, Double salarioBase, Double imposto, Double valorDeProducao, Double comissao){
		super(nome, endereco, telefone, codigoSetor, salarioBase, imposto);
	}
	
	@Override 
	public Double calculaSalario() {
		return (this.getSalarioBase() - this.getImposto()) + valorDeProducao * comissao;
	}
	
	public Double getValorDeProducao() {
		return valorDeProducao;
	}

	public void setValorDeProducao(Double valorDeProducao) {
		this.valorDeProducao = valorDeProducao;
	}

	public Double getComissao() {
		return comissao;
	}

	public void setComissao(Double comissao) {
		this.comissao = comissao;
	}

}
