import java.util.Random;
import java.util.Scanner;

public class GuessNumber {

    public void play_game(){
        Scanner sc = new Scanner(System.in);
        Random myRand = new Random();
        myRand.nextInt(100);

        System.out.println("Choose your language\n1. English\n2. Español\n3. Français\n4. 简体中文");
        int lang = sc.nextInt();

        Language chosenLang;
        if (lang == 1) {
            chosenLang = new English();
        }
        else if (lang == 2) {
            chosenLang = new Spanish();
        }
        else if(lang == 3){
            chosenLang = new French();
        }
        else {
            chosenLang = new SimplifiedChinese();
        }

        int guess;
        do{
                System.out.println(chosenLang.make_guess());
                guess = sc.nextInt();
                if(guess < myRand.nextInt(100)){
                    System.out.println(chosenLang.too_low());
                }
                else if(guess > myRand.nextInt(100)){
                    System.out.println(chosenLang.too_high());
                }

        }while(guess != myRand.nextInt(100));

        System.out.println(chosenLang.correct());


    }
}
