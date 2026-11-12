public abstract class CartaoWeb {
	public String destinatario; 
	
	
	public CartaoWeb(String destinatario){
		this.destinatario = destinatario;
	}
	
	public abstract String showMessage(); 
	
	public String getDestinatario(){
		return destinatario;
	}
	
	public void setDestinatario(String destinatario){
		this.destinatario = destinatario;
	}
}
