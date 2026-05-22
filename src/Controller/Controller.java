package Controller;

import java.util.Map;
import modell.CSoportazonModell;
import nezet.CsoportazonGui;

public class Controller {
    private CSoportazonModell modell;
    private CsoportazonGui nezet;
    
    public Controller(){
        modell=new CSoportazonModell();
        
        try{
            modell.beolvasas("szoveg.txt");
            Map<Character,Integer>stat=modell.getOBetuk(modell.getTeljesszoveg());
            for(Map.Entry<Character,Integer>bejegyzes:stat.entrySet()){
                System.out.print(bejegyzes.getKey()+":"+bejegyzes.getValue()+" ");
            }
            System.out.println();
            System.out.println("4,feladat: "+modell.szoMegkever(modell.getTeljesszoveg()));
            System.out.println("5.feladat: "+modell.getKulonbozoBetuk());
        }catch(Exception error){
            System.err.println("Hiba történt beolvasás során: "+error.getMessage());
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CsoportazonGui().setVisible(true);
            }
        });
    }
    
}
