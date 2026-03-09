import java.util.*;

class VaultDoorTraining {
    public static void main(String args[]) {
        VaultDoorTraining vaultDoor = new VaultDoorTraining();
        System.out.print("Entrez le mot de passe du coffre : ");
        try (Scanner scanner = new Scanner(System.in)) {
            String userInput = scanner.next();
            if (!userInput.startsWith("picoCTF{") || !userInput.endsWith("}")) {
                System.out.println("Accès refusé !");
                return;
            }
            String input = userInput.substring("picoCTF{".length(), userInput.length() - 1);
            if (vaultDoor.checkPassword(input)) {
                System.out.println("Accès autorisé.");
            } else {
                System.out.println("Accès refusé !");
            }
        }
    }

    // Le mot de passe est directement visible dans le code source.
    // Le drapeau est picoCTF{w4rm1ng_Up_w1tH_j4v4_3d83b59}
    boolean checkPassword(String password) {
        return password.equals("w4rm1ng_Up_w1tH_j4v4_3d83b59");
    }
}
