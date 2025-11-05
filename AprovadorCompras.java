public class AprovadorCompras {
    private final absHandler primeiroHandler;
    
    public AprovadorCompras() {
        absHandler comprador = new compradorHandler();
        absHandler gerente = new gerenteHandler();
        absHandler diretor = new diretorHandler();
        
        comprador.setNextHandle(gerente);
        gerente.setNextHandle(diretor);
        
        this.primeiroHandler = comprador;
    }
    
    public void aprovarCompra(double valor) {
        primeiroHandler.handleRequest(valor);
    }
}