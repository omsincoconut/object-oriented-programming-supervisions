public class Fish extends Pet{
    private static final double SLEEP_PROBABILITY = 0.5;
    private boolean isSleepy;
    private int saturation;

    public Fish (String name) {
        super(PetType.FISH, name);
        isSleepy = false;
        saturation = 1;
    }

    @Override
    public ActionResult play() {
        if (isSleepy || saturation == 0) {
            return new ActionResult(false, "[It ignores you.]");
        } else if (saturation == 1) {
            if (Math.random() < SLEEP_PROBABILITY) isSleepy = true;
            saturation--;
            return new ActionResult(true, "[It swims in a circle.]");
        }

        throw new IllegalStateException("Fish have illegal state.");
    }

    @Override
    public ActionResult sleep() {
        isSleepy = false;
        return new ActionResult(true, "[It sleeps with its eye open; its gaze boring into the depths of your soul.]");
    }

    @Override
    public ActionResult feed() {
        if (saturation == 0) {
            saturation++;
            return new ActionResult(true, "[It consumes the feed pellets.]");
        } else if (saturation == 1) {
            return new ActionResult(false, "[It ignores you.]");
        }

        throw new IllegalStateException("Fish have illegal state.");
    }
}
