/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author seniorsalvaje
 */
import java.util.Scanner;

public class UserInterface {
    
    private Scanner scanner;
    private TodoList lista;
    
    public UserInterface (TodoList lista, Scanner scanner) {
        this.scanner = scanner;
        this.lista = lista;
    }
    
    public void start () {
        while (true) {
            System.out.println("Command: ");
            String comando = scanner.nextLine();
        
            if (comando.equals("stop")) {
                return;
            }
        
            if (comando.equals("add")) {
                System.out.println("To add: ");
                this.lista.add(scanner.nextLine());
            }else if (comando.equals("list")) {
                this.lista.print();
            } else if (comando.equals("remove")) {
                System.out.println("Wich one is removed?");
                int index = Integer.valueOf(scanner.nextLine());
                this.lista.remove(index);
            }
        }               
    }    
}
