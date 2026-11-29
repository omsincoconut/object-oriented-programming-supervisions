import java.util.Scanner;

public class ConsoleUI implements UI {
    private final Scanner scanner;

    public ConsoleUI () {
        scanner = new Scanner(System.in);
    }

    @Override
    public PetType readPetType() {
        while (true) {
            System.out.print("Enter pet type (Dog/Fish/Ninja): ");
            try {
                String petType = scanner.nextLine().toUpperCase();
                return PetType.valueOf(petType);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid pet type. Please reenter the pet type.");
            }
        }
    }

    @Override
    public String readPetName() {
        System.out.print("Enter the name of your pet: ");
        return scanner.nextLine();
    }

    @Override 
    public PetCommand readPetCommand() {
        while (true) {
            System.out.print("What do you want to do? (Feed/Sleep/Play): ");
            try {
                String command = scanner.nextLine().toUpperCase();
                return PetCommand.valueOf(command);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid command. Please reenter the command.");
            }
        }
    }

    @Override
    public void writeResult(Pet pet, PetCommand command, ActionResult result) {
        if (result.succeded()) {
            System.out.println(command + " SUCCESS");
        } else {
            System.out.println(command + " FAIL");
        }

        String name = pet.getName();
        System.out.println(name + " " + result.petSpeech());
    }
}
