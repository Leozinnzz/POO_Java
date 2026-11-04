public class CamaroteInferior extends Vip{
	private String localizacao;
	
	public CamaroteInferior(Double valor, Double adicional, String localizacao){
		super(valor, adicional);
		this.localizacao = localizacao;
	}
	
	@Override
	public String mostraValor(){
		if(localizacao.equalsIgnoreCase("Lateral")){
			Double aumento = this.valor * 0.20;
			return " " + (this.valor + aumento);
		}
		if(localizacao.equalsIgnoreCase("Frontal")){
			Double aumento = this.valor * 0.35;
			return " " + (this.valor + aumento);
		}
		return null;
	}
	
	public String getLocalizacao() {
		return localizacao;
	}
	
	public void setLocalizacao(String localizacao){
		this.localizacao = localizacao;
	}
}
