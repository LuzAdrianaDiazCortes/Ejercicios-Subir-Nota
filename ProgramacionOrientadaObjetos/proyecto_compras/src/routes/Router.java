package routes;

import controllers.LandingController;
import controllers.RolController;

public class Router {
    public static void main(String[] args) {
        //Clase Objeto    Crear Método Constructor Clase
        LandingController landing = new LandingController(); 
        RolController roles = new RolController();
    }
    
}
