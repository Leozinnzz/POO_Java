public class CamaroteSuperior extends Vip{
	private char classe;
	
	public CamaroteSuperior(Double valor, Double adicional, char classe){
		super(valor, adicional);
		this.classe = classe;
	}
	
	@Override
	public String mostraValor(){
		if(this.classe == 'B'){
			Double aumento = this.valor * 0.50;
			return " " + (this.valor + aumento);
		}
		else if (this.classe == 'A'){
			Double aumento = this.valor * 0.75;
			return " " + (this.valor + aumento);
		}
		return null;
	}
	
	public char getClasse(){
		return classe;
	}
	
	public void setClasse(char classe){
		this.classe = classe;
	}
}
