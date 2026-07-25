public class Tiger extends Animal implements Eat, Walk{

    private int numberOfStripes;
    private int speed;
    private int soundLevelOfRoar;

    public Tiger(){
        super();
    }

    public void setTigerDetails(int stripes, int speed, int soundLevelOfRoar){
        this.numberOfStripes = stripes;
        this.speed = speed;
        this.soundLevelOfRoar = soundLevelOfRoar;
    }

    public int getNumberOfStripes() {
        return numberOfStripes;
    }

    public int getSpeed(){
        return speed;
    }

    public int getSoundLevelOfRoar(){
        return soundLevelOfRoar;
    }

    @Override
    public void eatingCompleted() {
        System.out.println("Tiger: I have eaten.");
    }

    @Override
    public void walking() {
        System.out.println("Tiger: I am walking at the speed" + speed );
    }
}
