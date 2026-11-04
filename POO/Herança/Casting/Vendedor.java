public class Vendedor extends Empregado{
	private float valorVendas; 
	private int comissao;
	
	public Vendedor(String nome, String endereco, String telefone, int codigoSetor, float salarioBase, int descontos, float valorVendas, int comissao) {
		super(nome, endereco, telefone, codigoSetor, salarioBase, descontos);
		this.valorVendas = valorVendas;
		this.comissao = comissao;
	}
	
	@Override
	public float calcularSalario() {
		return (this.getSalarioBase() - this.getDescontos()) + valorVendas * comissao;
	}

    public float getValorVendas() {
        return valorVendas;
    }

    public int getComissao() {
        return comissao;
    }

    public void setValorVendas(float valorVendas) {
        this.valorVendas = valorVendas;
    }

    public void setComissao(int comissao) {
        this.comissao = comissao;
    }
}
