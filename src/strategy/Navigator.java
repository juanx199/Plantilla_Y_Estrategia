
package strategy;

public class Navigator {
    private RouteStrategy strategy;
    
    public void setStrategy(RouteStrategy strategy){
        this.strategy = strategy;
    }
    
    public void buildRoute(String origen, String destino){
        if(strategy == null){
            System.out.println("Por favor seleccione un mediod e transporte.");
            return;
        }
        String result = strategy.calcularRuta(origen, destino);
        System.out.println("Navegador: Calculando ");
        System.out.print(result);
    }
}
