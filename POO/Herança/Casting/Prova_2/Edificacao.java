public class Edificacao extends Imovel{
	private String disponibilidade; 
	
	public Edificacao(String disponibilidade, Double preco, String descricao, boolean ativo){
		super(preco, descricao, ativo);
		this.disponibilidade = disponibilidade;
	}
	
	@Override 
	public Double calculaPreco(){
		if(ativo)
			return this.getPreco();
		return null;
	}
	
    public String getDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(String disponibilidade) {
        this.disponibilidade = disponibilidade;
    }
    
    
}
