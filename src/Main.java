import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        int continueOuterLoop = 1;
        int continueInnerLoop = 1;

        Tiger tiger = new Tiger();
        Dolphin dolphin = new Dolphin();
        Penguin penguin = new Penguin();

        int menuChoice;


        /*
         * TODO 8:
         * Menu system to work with selected Animal
         */

        do {

            switch (animalChoiceMenu(keyboard)) {


                case 1: // Tiger

                    do {

                        System.out.println("The animal which is chosen is: Tiger");

                        menuChoice = animalDetailsManipulationMenu(keyboard, tiger);

                        switch (menuChoice) {

                            case 1:
                                tiger.setTigerDetails(10, 50, 80);
                                System.out.println("Tiger properties set.");
                                break;


                            case 2:
                                System.out.println("Number of stripes: "
                                        + tiger.getNumberOfStripes());

                                System.out.println("Speed: "
                                        + tiger.getSpeed());

                                System.out.println("Sound level: "
                                        + tiger.getSoundLevelOfRoar());
                                break;


                            case 3:
                                tiger.walking();
                                break;


                            case 4:
                                tiger.eatingCompleted();
                                break;


                            default:
                                System.out.println("Not supported");
                        }


                        System.out.println(
                                "Continue with this animal? (Enter 1 for yes/ 2 for no):");

                        continueInnerLoop = keyboard.nextInt();


                    } while (continueInnerLoop == 1);


                    break;



                case 2: // Dolphin

                    do {

                        System.out.println("The animal which is chosen is: Dolphin");

                        menuChoice = animalDetailsManipulationMenu(keyboard, dolphin);


                        switch (menuChoice) {

                            case 1:
                                dolphin.setDolphinDetails("Blue", 40);
                                System.out.println("Dolphin properties set.");
                                break;


                            case 2:
                                System.out.println("Color: "
                                        + dolphin.getColor());

                                System.out.println("Swimming speed: "
                                        + dolphin.getSwimmingSpeed());
                                break;


                            case 3:
                                dolphin.swimming();
                                break;


                            case 4:
                                dolphin.eatingCompleted();
                                break;


                            default:
                                System.out.println("Not supported");
                        }


                        System.out.println(
                                "Continue with this animal? (Enter 1 for yes/ 2 for no):");

                        continueInnerLoop = keyboard.nextInt();


                    } while (continueInnerLoop == 1);


                    break;



                case 3: // Penguin

                    do {

                        System.out.println("The animal which is chosen is: Penguin");

                        menuChoice = animalDetailsManipulationMenu(keyboard, penguin);


                        switch(menuChoice) {


                            case 1:

                                System.out.println(
                                        "Is the penguin swimming (true/false):");

                                boolean isSwimming = keyboard.nextBoolean();


                                System.out.println(
                                        "Enter the walk speed of the penguin:");

                                int walkSpeed = keyboard.nextInt();


                                System.out.println(
                                        "Enter the swim speed of the penguin:");

                                int swimSpeed = keyboard.nextInt();


                                penguin.setPenguinDetails(
                                        isSwimming,
                                        walkSpeed,
                                        swimSpeed
                                );


                                System.out.println("Penguin properties set.");

                                break;



                            case 2:

                                System.out.println("Age: "
                                        + penguin.getAge());

                                System.out.println("Height: "
                                        + penguin.getHeight());

                                System.out.println("Weight: "
                                        + penguin.getWeight());

                                System.out.println("Walking Speed: "
                                        + penguin.getWalkingSpeed());

                                System.out.println("Swimming Speed: "
                                        + penguin.getSwimmingSpeed());

                                break;



                            case 3:

                                if (penguin.getIsSwimming()) {

                                    penguin.swimming();

                                } else {

                                    penguin.walking();

                                }

                                break;



                            case 4:

                                penguin.eatingCompleted();

                                break;



                            default:

                                System.out.println("Not supported");

                        }


                        System.out.println(
                                "Continue with this animal? (Enter 1 for yes/ 2 for no):");

                        continueInnerLoop = keyboard.nextInt();


                    } while(continueInnerLoop == 1);


                    break;



                default:

                    System.out.println("Sorry no such animal available.");

            }


            System.out.println(
                    "Continue main Zoo menu? (Enter 1 for yes/ 2 for no):");

            continueOuterLoop = keyboard.nextInt();


        } while (continueOuterLoop == 1);


        keyboard.close();

    }



    /*
     * TODO 10:
     * Penguin added to menu
     */

    private static int animalChoiceMenu(Scanner keyboard) {

        int choiceGivenByUser;

        System.out.println("******* ZOO ANIMAL choice menu ******");
        System.out.println("1. Tiger");
        System.out.println("2. Dolphin");
        System.out.println("3. Penguin");

        System.out.println("Enter choice of animal:");

        choiceGivenByUser = keyboard.nextInt();

        return choiceGivenByUser;
    }



    private static int animalDetailsManipulationMenu(Scanner keyboard, Animal animal) {

        int choiceGivenByUser;


        System.out.println(
                "******* ANIMAL details menu for: "
                        + animal.getNameOfAnimal()
                        + " ******");


        System.out.println("1. Set properties");
        System.out.println("2. Display properties");
        System.out.println("3. Display movement");
        System.out.println("4. Display eating");


        System.out.println("Enter choice (1-4):");

        choiceGivenByUser = keyboard.nextInt();


        return choiceGivenByUser;
    }
}

