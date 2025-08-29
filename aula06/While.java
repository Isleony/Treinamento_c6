package aula06;

import java.util.Scanner;

public class While {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String userLogin = "admin";
        String senhaCorreta = "123";
        int tentativa = 0;

        while (tentativa < 3) {
            System.out.println("Digite seu usuario");
            String userDigitado = sc.nextLine();
            System.out.println("Digite sua senha");
            String senhaDigitada = sc.nextLine();

            if (userDigitado.equals(userLogin) && senhaDigitada.equals(senhaCorreta)) {
                System.out.println("Login feito com sucesso");
                break;
            } else {
                tentativa++;
                System.out.println("Login incorreto. Tentativas restantes: " + (3 - tentativa));
            }
        

    }
}
}
