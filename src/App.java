public class App {
    public static void main(String[] args) throws Exception {
        float comissao = utils.calcularPercentual(100.00f, 20.00f);
        System.out.println(comissao);
        
        float novoValor = utils.calcularAcrescimo(100.00f, 10.00f);
        System.out.println(novoValor);
    

        
    }
}
