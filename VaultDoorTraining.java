import java.util.*;

class VaultDoorTraining {
    public static void main(String args[]) {
        VaultDoorTraining vaultDoor = new VaultDoorTraining();
        System.out.print("Enter vault password: ");
        try (Scanner scanner = new Scanner(System.in)) {
            String userInput = scanner.next();
            if (!userInput.startsWith("picoCTF{") || !userInput.endsWith("}")) {
                System.out.println("Access denied!");
                return;
            }
            String input = userInput.substring("picoCTF{".length(), userInput.length() - 1);
            if (vaultDoor.checkPassword(input)) {
                System.out.println("Access granted.");
            } else {
                System.out.println("Access denied!");
            }
        }
    }

    // The password is revealed directly in the source code.
    // The flag is picoCTF{w4rm1ng_Up_w1tH_j4v4_3d83b59}
    boolean checkPassword(String password) {
        return password.equals("w4rm1ng_Up_w1tH_j4v4_3d83b59");
    }
}
