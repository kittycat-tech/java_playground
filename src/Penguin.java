public class Penguin extends Animal implements Eat, Walk, Swim {

    private boolean isSwimming;
    private int walkingSpeed;
    private int swimmingSpeed;


    public Penguin() {
        super();
    }


    public void setPenguinDetails(boolean isSwimming, int walkingSpeed, int swimmingSpeed) {

        this.isSwimming = isSwimming;
        this.walkingSpeed = walkingSpeed;
        this.swimmingSpeed = swimmingSpeed;
    }


    public boolean getIsSwimming() {
        return isSwimming;
    }


    public int getWalkingSpeed() {
        return walkingSpeed;
    }


    public int getSwimmingSpeed() {
        return swimmingSpeed;
    }


    @Override
    public void walking() {

        System.out.println("Penguin: I am walking at the speed " + walkingSpeed);
    }


    @Override
    public void swimming() {

        System.out.println("Penguin: I am swimming at the speed " + swimmingSpeed);
    }


    @Override
    public void eatingCompleted() {

        System.out.println("Penguin: I am eating fish.");
    }
}