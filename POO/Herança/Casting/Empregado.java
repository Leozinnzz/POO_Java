public class Empregado extends Pessoa {
	private int codigoSetor;
	private float salarioBase;
	private int descontos;
	
	public Empregado(String nome, String endereco, String telefone, int codigoSetor, float salarioBase, int descontos) {
		super(nome, endereco, telefone);
		this.codigoSetor = codigoSetor;
		this.salarioBase = salarioBase; 
		this.descontos = descontos;
	}
	
	public float calcularSalario() {
		return salarioBase - descontos;
	}
	
	public int getCodigoSetor() {
        return codigoSetor;
    }

    public float getSalarioBase() {
        return salarioBase;
    }

    public int getDescontos() {
        return descontos;
    }

    public void setCodigoSetor(int codigoSetor) {
        this.codigoSetor = codigoSetor;
    }

    public void setSalarioBase(float salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void setDescontos(int descontos) {
        this.descontos = descontos;
	}
}
