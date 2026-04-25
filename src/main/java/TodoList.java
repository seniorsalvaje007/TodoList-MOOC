/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author seniorsalvaje
 */
import java.util.ArrayList;

public class TodoList {
    
    private ArrayList<String> lista;
    
    public TodoList () {
        this.lista = new ArrayList<>();
    }
    
    public void add (String task) {
        this.lista.add(task);
    }
    
    public void print () {
        
        int i = 1;
        
        for (String tarea:lista) {
            System.out.println(i + ": " + tarea);
            i++;
        }
    }
    
    public void remove (int number) {
        number = number - 1;
        
        this.lista.remove(number);
    }
    
}
