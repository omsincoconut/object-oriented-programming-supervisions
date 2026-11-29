public class Dog extends Pet{
    private boolean isSleepy;
    private int saturation;

    public Dog (String name) {
        super(PetType.DOG, name);
        isSleepy = false;
        saturation = 1;
    }

    @Override
    public ActionResult play() {
        if (isSleepy && saturation == 0) {
            return new ActionResult(false, "Woof (I'm too sleepy and hungry!)");
        } else if (isSleepy) {
            return new ActionResult(false, "Bark (I'm too sleepy!)");
        } else if (saturation == 0) {
            return new ActionResult(false, "Bark Bark (I'm too hungry!)");
        } else if (saturation == 1) {
            isSleepy = true;
            saturation--;
            return new ActionResult(true, "Awoo (That was very fun!)");
        } else if (saturation == 2) {
            isSleepy = true;
            saturation--;
            return new ActionResult(true, "Whimpers (That was so tiring, but I enjoy it.)");
        }

        throw new IllegalStateException("Dog have illegal state.");
    }

    @Override
    public ActionResult sleep() {
        isSleepy = false;
        return new ActionResult(true, "zzz");
    }

    @Override
    public ActionResult feed() {
        if (saturation == 0) {
            saturation++;
            return new ActionResult(true, "Bark Bark (Yummy!)");
        } else if (saturation == 1) {
            saturation++;
            return new ActionResult(true, "Woof (I feel so full.)");
        } else if (saturation == 2) {
            return new ActionResult(false, "Bark (I am too fat now. I need exercise.)");
        }

        throw new IllegalStateException("Dog have illegal state.");
    }
}
