        /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package grupp12projekt;
import oru.inf.InfDB;
import oru.inf.InfException;

/**
 *
 * @author erikr
 */
public class Grupp12Projekt {
    
    private static InfDB idb;

    /** 
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try{
            idb = new InfDB("SDGSweden" ,"3306", "dbAdmin2024", "dbAdmin2024PW" );
            new InloggningsFönster(idb).setVisible(true);
        
        } catch (InfException ex){
            System.out.println(ex.getMessage());
        
        }
        
    }
    
}
