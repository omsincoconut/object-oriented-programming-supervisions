public abstract class Pet {
    private final PetType petType;
    private final String petName;

    Pet (PetType petType, String petName) {
        this.petType = petType;
        this.petName = petName;
    }

    public PetType getType() {
        return petType;
    }

    public String getName() {
        return petName;
    }

    public abstract ActionResult feed();
    public abstract ActionResult sleep();
    public abstract ActionResult play();
}