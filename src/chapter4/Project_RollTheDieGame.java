package chapter4;

import java.util.Random;

public class Project_RollTheDieGame {

    public static void main(String args[]){

        //Things we know
        int spaces = 20;
        int dieRolls = 5;

        int finish = 0;
        int position = 0;

        boolean limit = false;

        Random random = new Random();
        int die = random.nextInt(6) + 1;

        do {
            for (int i=0; i<dieRolls; i++){
                position = position + die;
                finish = spaces - position;

                System.out.println("Roll #" + (i+1) + ": You've rolled a " + die + ". You are now on space " + position + " and you have " + finish + " more to go.");

                die = random.nextInt(6) + 1;

                if (position > spaces){
                    System.out.println("You broke a rule of spaces! You are out of the box about "  + finish + " spaces.");
                    limit = !limit;
                } else if (position == spaces) {
                    System.out.println("You are on space " + position + ". Congrats, you win!");
                }

            }
        }while (position <= spaces && finish >0 && limit);









    }


}
