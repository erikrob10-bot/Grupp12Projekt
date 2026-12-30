/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package grupp12projekt;

import javax.swing.JOptionPane;
import javax.swing.JTextField;
import oru.inf.InfDB;
import oru.inf.InfException;

/**
 *
 * @author erikr
 */
public class Validering {
    
    public static boolean textFaltHarVarde(JTextField rutaAttKolla) {
        boolean resultat = true;

        if (rutaAttKolla.getText().isEmpty()) {
            //Kan vilja ändra metod för felmedelande
            //JOptionPane.showMessageDialog(null, "Inmatningsrutan är tom!");
            resultat = false;
            //rutaAttKolla.requestFocus();
        }
        return resultat;
    }
    
    
    public static boolean arHeltal(JTextField rutaAttKolla) {
        boolean resultat = true;

        try {
            String inStrang = rutaAttKolla.getText();
            Integer.parseInt(inStrang);
            

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Använd heltal!");  
            rutaAttKolla.requestFocus();
            resultat = false;
        }

        return resultat;
    }
    
     public static boolean harVarde(String text) {
        return text != null && !text.trim().isEmpty();
        
        
     }
     
     public static boolean giltigEpost(String epost) {
        return harVarde(epost) && epost.contains("@") && !epost.contains("'");
    }
    
    public static boolean rattInlogg(InfDB idb, JTextField ePost, JTextField losenordAttKolla) {
        boolean resultat = false;
        String epostText = ePost.getText();
        if (giltigEpost(epostText)) {

            try {
                String sqlFråga = "SELECT losenord FROM anstalld WHERE epost = '" + epostText + "'";
                String dbLösen = idb.fetchSingle(sqlFråga);
                resultat = losenordAttKolla.getText().equals(dbLösen);
            } catch (InfException e) {
                JOptionPane.showMessageDialog(null, "Något gick fel med databasen!");
            }
        }
        return resultat;
    }
    public static boolean arSakerText(String text)
    {
        return harVarde(text) && !text.contains("'");
    }
    public static boolean arGiltigtTelefonnummer(String telefon)
    {
        if (!arSakerText(telefon))
        {
            return false;
        }
        String t = telefon.trim();
        return t.length() >= 6 && t.length() <= 20 && t.matches("[0-9 +-]+");
        }
    
    public static boolean epostArLedig(InfDB idb, String nyEpost, String nuvarandeEpost)
{
    boolean resultat = false;

    if (nyEpost.equalsIgnoreCase(nuvarandeEpost))
    {
        resultat = true;
    }
    else
    {
        try
        {
            String sqlFråga = "select aid from anstalld where epost = '" + nyEpost + "'";
                System.out.println(sqlFråga);
            String dbAid = idb.fetchSingle(sqlFråga);

            if (dbAid == null)
            {
                resultat = true;
            }
        }
        catch (InfException e)
        {
            JOptionPane.showMessageDialog(null, "Något gick fel med databasen!");
        }
    }

    return resultat;
}
    public static boolean arEnTextRemsaEndast(String text)
    {
        return arSakerText(text)&& text.matches("[a-zA-ZåäöÅÄÖÜüéÉ ]+");
        
    }
    
    
    
}
    
    
    
    
    
    
    
    
    
    
    
    

    