/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hospital.system;
import hospital.system.users.UserService;
import hospital.system.gui.LoginFrame;
/**
 *
 * @author SPEED
 */
public class HospitalSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        UserService userService = new UserService();
        new LoginFrame(userService).setVisible(true);
        
        


    }
    
}
