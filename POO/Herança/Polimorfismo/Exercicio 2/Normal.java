public class Normal extends Ingresso {
	protected boolean pista; 
	
	public Normal(Double valor, boolean pista){
		super(valor);
		this.pista = pista;
	}
	
	public boolean isPista(){
		return pista;
	}
	
	public void setPista(boolean pista) {
		this.pista = pista;
	}
	
	@Override 
	public String mostraValor(){
		Double aumento = this.valor * 0.10;
		if(pista) 
			return " " + this.valor + aumento;
		return " " + this.valor;
		
	}
}
