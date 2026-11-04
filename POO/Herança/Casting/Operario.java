public class Operario extends Empregado{
	private float valorDeProducao;
	private int comissao; 
	
	public Operario(String nome, String endereco, String telefone, int codigoSetor, float salarioBase, int descontos, float valorDeProducao, int comissao) {
		super(nome, endereco, telefone, codigoSetor, salarioBase, descontos);
		this.valorDeProducao = valorDeProducao;
		this.comissao = comissao;
	}
	
	@Override
	public float calcularSalario() {
		return (this.getSalarioBase() - this.getDescontos()) + valorDeProducao * comissao;
	}

    public float getValorDeProducao() {
        return valorDeProducao;
    }

    public int getComissao() {
        return comissao;
    }

    public void setValorDeProducao(float valorDeProducao) {
        this.valorDeProducao = valorDeProducao;
    }

    public void setComissao(int comissao) {
        this.comissao = comissao;
    }
	
	
}
