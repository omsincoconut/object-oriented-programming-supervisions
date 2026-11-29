public class Ninja extends Pet{
    private int saturation;

    public Ninja (String name) {
        super(PetType.NINJA, name);
        saturation = 1;
    }

    @Override
    public ActionResult play() {
        if (saturation == 0) {
            return new ActionResult(true, "I apologize if I have dissatisfied you.");
        } else if (saturation == 1) {
            saturation--;
            return new ActionResult(true, "It seems that I have gotten better.");
        }

        throw new IllegalStateException("Ninja have illegal state.");
    }

    @Override
    public ActionResult sleep() {
        return new ActionResult(false, "I refuse to leave my master vulnerable.");
    }

    @Override
    public ActionResult feed() {
        if (saturation == 0) {
            saturation++;
            return new ActionResult(true, "An army marches on its stomach");
        } else if (saturation == 1) {
            return new ActionResult(false, "I cannot indulge myself further.");
        }

        throw new IllegalStateException("Ninja have illegal state.");
    }
}
