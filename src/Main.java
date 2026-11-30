import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] secret = {1, 2, 3, 4};
        int[] guess = new int[4];
        int tries = 0;
        int wellPlaced;
        boolean has_found_solution = false;

        // on loop tant que le joueur à moins de 10 essais et qu'il n'a pas trouvé la solution
        while(tries < 10 && has_found_solution == false) {
            for (int i = 0; i < secret.length; i++) {
                guess[i] = Integer.parseInt(IO.readln("Chiffre n°" + (i + 1) + ": "));
            }


            wellPlaced = well_placed(secret, guess);
            tries++;



            // tous les chiffres sont bien placés, le joueur a gagné
            if (wellPlaced == 4){
                has_found_solution = true;
                System.out.printf("%s est la bonne solution, Bravo ma gâtée", Arrays.toString(guess));
            }
            else {
                System.out.printf("essai n°%d %s: %d bien placés %n", tries, Arrays.toString(guess) ,wellPlaced);
            }
        }
    }



    public static int well_placed(int[] secret, int[] guess) {
        int well_placed_amount = 0;
        for (int i = 0; i < secret.length; i++) {
            if (secret[i] == guess[i]){
                well_placed_amount++;
            }
        }


       return well_placed_amount;

    }
}

