
package plantillaestrategia;

import strategy.*;

public class Main {


    public static void main(String[] args) {
        Navigator nav = new Navigator();
        String casa = "bosa ";
        String universidad = "Universidad sede calle 40 ";
        
        nav.setStrategy(new RoadStrategy());
        nav.buildRoute(casa, universidad);
        
        nav.setStrategy(new WalkingStrategy());
        nav.buildRoute(casa, universidad);
    }
    
}
