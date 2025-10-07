import java.util.Scanner;

void main() {
    Scanner in = new Scanner(System.in);

    String p1input;
    String p2input;
    boolean replay = false;
    boolean incorrectValue;

    do {
        incorrectValue = true;
        do {
            System.out.println("Player 1, Enter (R)ock, (P)aper, or (S)cissors: ");
            p1input = in.next();
            if(p1input.equalsIgnoreCase("R") || p1input.equalsIgnoreCase("P" ) || p1input.equalsIgnoreCase("S")){
                incorrectValue = false;
            }else{
                System.out.println(p1input + "is not a valid move!");
            }
        }while(incorrectValue);

        incorrectValue = true;

        do {
            System.out.println("Player 2, Enter (R)ock, (P)aper, or (S)cissors: ");
            p2input = in.next();
            if(p2input.equalsIgnoreCase("R") || p2input.equalsIgnoreCase("P" ) || p2input.equalsIgnoreCase("S")){
                incorrectValue = false;
            }else{
                System.out.println(p1input + "is not a valid move!");
            }
        }while(incorrectValue);

        System.out.println("Player 1 input: " + p1input);
        System.out.println("Player 2 input: " + p2input);



        System.out.println("Would you like to play again? (true or false): ");
        replay = in.nextBoolean();

    }while(!replay);
}
