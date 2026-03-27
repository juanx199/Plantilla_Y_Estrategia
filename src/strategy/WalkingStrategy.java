
package strategy;


public class WalkingStrategy implements RouteStrategy {
    @Override
    public String calcularRuta(String puntoA, String puntoB){
        return "Ruta a pie deesde" + puntoA + "hasta" + puntoB;
    }
            
}
