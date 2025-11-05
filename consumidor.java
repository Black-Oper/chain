public class consumidor {
    public static void main(String[] args) {
        AprovadorCompras aprovador = new AprovadorCompras();

        System.out.println("Teste 1 - Valor: 500");
        aprovador.aprovarCompra(500);
        
        System.out.println("\nTeste 2 - Valor: 25000");
        aprovador.aprovarCompra(25000);
        
        System.out.println("\nTeste 3 - Valor: 100000");
        aprovador.aprovarCompra(100000);
    }
}
