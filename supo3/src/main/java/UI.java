public interface UI {
    public PetType readPetType();
    public String readPetName();
    public PetCommand readPetCommand();
    public void writeResult(Pet pet, PetCommand command, ActionResult result);
}
