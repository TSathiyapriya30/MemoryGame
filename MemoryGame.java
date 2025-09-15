import java.util.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class MemoryGame {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);

        ArrayList<String> cards=new ArrayList<>();
        cards.add("A"); cards.add("A");
        cards.add("B");cards.add("B");
        cards.add("C");cards.add("C");
        cards.add("D");cards.add("D");

        Collections.shuffle(cards);

        String[] board=new String[cards.size()];
        Arrays.fill(board," ");

        boolean[] flipped = new boolean[cards.size()];
        int pairsFound=0;

        System.out.println("🎮 Welcome to the Memory Game!");
        while(pairsFound<4){
            printBoard(board);

            int firstIndex=getCardIndex(sc,board,flipped,"Enter 1st number");
            board[firstIndex]= cards.get(firstIndex);
            flipped[firstIndex]=true;
            printBoard(board);

            int secondIndex=getCardIndex(sc,board,flipped,"Enter 2nd number");
            board[secondIndex]= cards.get(secondIndex);
            flipped[secondIndex]=true;
            printBoard(board);

            if(cards.get(firstIndex).equals(cards.get(secondIndex))){
                System.out.println("pair found");
                pairsFound++;
            }
            else {
                System.out.println("pair not found");
                board[firstIndex]=" ";
                board[secondIndex]=" ";
                flipped[firstIndex]=false;
                flipped[secondIndex]=false;
            }

        }
        System.out.println("Congratulations you won");
        sc.close();

    }
    public static int getCardIndex(Scanner sc,String[] board,boolean[] flipped,String message){
        int Index;
        while(true){
            System.out.println(message);
            Index=sc.nextInt();
            if(Index < 0|| Index > board.length){
                System.out.println("Invalid Index Number!");
            }
            else if(flipped[Index]){
                System.out.println("Already flipped!");
            }
            else{
                break;
            }

        }
        return Index;
    }
    public static void printBoard(String[] board) {
        for(int i = 0; i < board.length; i++){
            System.out.print("| " + board[i] + " ");
        }
        System.out.println("|");
    }
}
