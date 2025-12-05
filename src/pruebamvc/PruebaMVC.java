/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebamvc;

import DAO.ConexionDAO;
import controller.ControllerHome;

/**
 *
 * @author Fabia
 */
public class PruebaMVC {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception{
        // TODO code application logic here
        System.out.println("parte del main");
        ConexionDAO.obtenerInstancia();
        ControllerHome ctrlHome = new ControllerHome();
        ctrlHome.iniciarVista();
    }
    
}