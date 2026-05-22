package modell;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class CSoportazonModell {
    private String szoveg="";
    public void beolvasas(String fajlut){
        Path path =Path.of(fajlut);
        StringBuilder sb=new StringBuilder();
        try(Scanner sc =new Scanner(path)){
            while(sc.hasNext()){
                sb.append(sc.nextLine()).append(" ");
            }
        }catch (IOException e){
            throw new RuntimeException("Nem sikerült a fájl beolvasás: "+e.getMessage());
        }
        this.szoveg=sb.toString().trim();
    }
    public Map<Character,Integer> getOBetuk(String szoveg){
        Map<Character,Integer> stat=new TreeMap<>();
        for(char c: szoveg.toCharArray()){
            if(Character.isLetter(c)){
                char kisBetu=Character.toLowerCase(c);
                stat.put(kisBetu,stat.getOrDefault(kisBetu,0)+1);
            }
        }
        return stat;
    }
    public String szoMegkever(String szo){
        if(szo==null||szo.length()<=3)return szo;
        char elso=szo.charAt(0);
        char utolso=szo.charAt(szo.length()-1);
        List<Character>kozep=new ArrayList<>();
        for(int i =1;i<szo.length()-1;i++){
            kozep.add(szo.charAt(i));
        }
        Collections.shuffle(kozep);
        StringBuilder sb=new StringBuilder();
        sb.append(elso);
        for(char c:kozep){
            sb.append(c);
        }
        sb.append(utolso);
        return sb.toString();
    }
    public String getTeljesszoveg(){
        return szoveg; 
    }
    public String getKulonbozoBetuk(){
        Set<Character> betuk=new TreeSet<>();
        for(char c:szoveg.toCharArray()){
            if (Character.isLetter(c)){
                betuk.add(Character.toLowerCase(c));
            }
        }
        return betuk.toString().replace("[","").replace("]","");
    }
    
}
