public class Imovel {
	private String descricao;
	private Double preco;
	boolean ativo;
	private char tipo; 
	
	
	public Double calculaPreco(){
		if(ativo)	
			return preco;
		return null;
	}
	
	public Imovel(Double preco, String descricao, boolean ativo){
		this.preco = preco;
		this.descricao = descricao;
		this.ativo = ativo;
	}
	
	public String getDescricao() {
        return descricao;
    }

    public Double getPreco() {
        return preco;
    }

    public boolean isAtivo() {
        return ativo; 
    }

    public char getTipo() {
        return tipo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public void setTipo(char tipo) {
        this.tipo = tipo;
    }
	
}
