public class Vip extends Ingresso{
	protected Double adicional;
	
	public Vip(Double valor, Double adicional){
		super(valor);
		this.adicional = adicional;
	}
	
	public Double getAdicional(){
		return adicional;
	}
	
	public void getAdicional(Double adicional){
		this.adicional = adicional;
	}
	
	@Override  
	public String mostraValor(){
		Double precoVip = this.valor + adicional;
		return " " + precoVip; 
		
	}
}
