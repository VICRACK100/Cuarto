import java.util.Scanner;
import java.util.Stack;


public class Main {

    public static void main(String[] args) {
        /*Stack <String> pila = new Stack<>();
        pila.push("A");
        pila.push("B");
        pila.push("C");
            System.out.println(pila.peek());
}
}*/
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese una cadena: ");
        String texto = sc.nextLine();

        Stack<Character> pila = new Stack<>();
        /**Guardar cada caracter en la pila*/
        for (int i = 0; i < texto.length(); i++) {
            pila.push(texto.charAt(i));
            
        }
        do {
            System.out.println(pila.peek());
            pila.pop();
        }while (!pila.isEmpty());
    }
}
