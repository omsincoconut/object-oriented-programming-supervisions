public class Main {
    public static void main(String[] args) {
        UI ui = new ConsoleUI();
        PetType petType = ui.readPetType();
        String name = ui.readPetName();
        Pet pet = switch(petType) {
            case DOG -> new Dog(name);
            case FISH -> new Fish(name);
            case NINJA -> new Ninja(name);
        };

        while (true) {
            PetCommand command = ui.readPetCommand();
            ActionResult result = switch(command) {
                case FEED -> pet.feed();
                case SLEEP -> pet.sleep();
                case PLAY -> pet.play();
            };
            ui.writeResult(pet, command, result);
        }
    }
}
