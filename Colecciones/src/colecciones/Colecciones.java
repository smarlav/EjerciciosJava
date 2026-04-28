/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package colecciones;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Samue
 */
public class Colecciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<Integer>primerArray=new ArrayList<>();
        
        
        //List<Integer>segundoArray=new ArrayList<>();
        
        primerArray.add(3);
        primerArray.add(2);
        System.out.println(primerArray); //escribe segun el orden de llegada
        
        primerArray.add(2);
        System.out.println(primerArray);
        
        primerArray.remove(2);
        System.out.println(primerArray);
        
        primerArray.add(1,5);
        System.out.println(primerArray);
        
        //primerArray.clear();
        //System.out.println(primerArray);
        primerArray.set(1,9);
        System.out.println(primerArray);
        
        System.out.println(primerArray.contains(3));//true
        
        System.out.println(primerArray.get(0));//3
        
        System.out.println(primerArray.indexOf(5));//te dice donde esta
        
        System.out.println(primerArray.isEmpty());
        
        primerArray.remove(0);//te quita el numero en esa posicion
        //primerArray.remove(2);
        System.out.println(primerArray);
        
        System.out.println(primerArray.size());
        
        Integer[]arrayOld=primerArray.toArray(new Integer[0]);
        System.out.println(Arrays.toString(arrayOld));
        
        
        ArrayList<Integer>tercerArray=new ArrayList<>();
        for(int i=0;i<5;i++){
            tercerArray.add(i);
        }
        System.out.println(tercerArray);
        
        
        ArrayList<String>cuartoArray=new ArrayList<>();
        cuartoArray.add("Pepe");
        cuartoArray.add("Juan");
        cuartoArray.add("Olga");
        for(int j=0;j<cuartoArray.size();j++){
            System.out.println("nombre"+(j+1)+":"+cuartoArray.get(j));
        }
        
        String[]nombres={"Pepe","Elena","Pedro","Maria"};
        List<String>lista=new ArrayList<>(Arrays.asList(nombres));
        
        List<Integer>lista2=new ArrayList<>();
        lista2.add(7);
        lista2.add(3);
        lista2.add(9);
        Collections.sort(lista2);
        System.out.println(lista2);
        
        Collections.reverse(lista2);
        System.out.println(lista2);
        
        
        List<String>nombres2=new ArrayList<>();
        nombres2.add("Zoe");
        nombres2.add("Franco");
        nombres2.add("Antonio");
        Collections.sort(nombres2);
        System.out.println(nombres2);
        
        
        ArrayList<String>nombres3=new ArrayList<String>();
        nombres3.add("Kiko");
        nombres3.add("Ale");
        nombres3.add("Lorenzo");
        nombres3.add("Rocio");
        nombres3.add("Ale");
        for(int i=0;i<nombres3.size();i++){
            if(nombres3.get(i).equals("Lorenzo")){
                nombres3.remove(i);
            }
        }
        System.out.println(nombres3);
        
        for(String nombre:nombres3){
            if(nombre.equals("Lorenzo")){
                nombres3.remove(nombres3);
            }
        }
        System.out.println(nombres3);
    }
    
}
