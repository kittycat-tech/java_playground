public class Dolphin extends Animal implements Eat,Swim {

    private String color;
    private int swimmingSpeed;

    public Dolphin(){
        super();
    }

    public void setDolphinDetails(String color, int swimmingSpeed){
        this.color = color;
        this.swimmingSpeed = swimmingSpeed;
    }

    public String getColor(){
        return color;
    }
    public int getSwimmingSpeed(){
        return swimmingSpeed;
    }

    @Override
    public void eatingCompleted() {
            System.out.println("Dolphin: I have eaten");
    }

    @Override
    public void swimming() {
        System.out.println("Dolphin: I am swimming at the speed ...." + swimmingSpeed);
    }
}
