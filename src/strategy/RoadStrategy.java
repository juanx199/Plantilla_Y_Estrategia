
package strategy;


public class RoadStrategy implements RouteStrategy {
    @Override
    public String calcularRuta (String puntoA, String puntoB){
        return "Ruta por carretera desde" + puntoA + "hasta" + puntoB ;
    }
}
