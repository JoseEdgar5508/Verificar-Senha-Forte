package secao16;
import java.util.Scanner;

public class VerificadorForçaSenha {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        // Pegar a senha do usuário
        System.out.println("Digite a senha: ");
        String senha = scanner.next();

        // Verificar a força

        int forca = verificarForcaSenha(senha);

        // Passar a emsagem para o usuário, dependendo da força
        if(forca <= 2){
            System.out.println("Sua senha é fraca.");
        } else if(forca == 3){
            System.out.println("Sua senha é média.");
        } else if(forca == 4){
            System.out.println("Sua senha é segura.");
        } else {
            System.out.println("Sua senha é muito forte.");
        }

        scanner.close();
    }

    public static int verificarForcaSenha(String senha){

        int forca = 0;

        // Lógica para verificar se a senha é forte
        if(senha.length() > 8){
            System.out.println("1");
            forca++;
        }

        // letras maúculas de A a Z
        if(senha.matches(".*[A-Z].*")){
            System.out.println("2");
            forca++;
        }

        // letras minusculas de a a z
        if(senha.matches(".*[a-z].*")){
            System.out.println("3");
            forca++;
        }

        // verificar se tem números
        if(senha.matches(".*\\d.*")){
            System.out.println("4");
            forca++;
        }

        // verificar se tem caractere especial
        if(senha.matches(".*[!@#$%¨&*()].*")){
            System.out.println("5");
            forca++;
        }

        return forca;
    }
}
