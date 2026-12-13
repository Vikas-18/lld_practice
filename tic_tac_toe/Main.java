package tic_tac_toe;
import  java.util.*;
public class Main {
    public static void main(String[] args) {
        Player player1 = new Player("Vikas", true, Type.CROSS);
        Player player2 = new Player("Sonu", false, Type.ROUND);
        Board board = Board.getInstance(player1, player2);
        player1.setBoard(board);
        player2.setBoard(board);
        while(!board.getIsFinished())
        {
            Scanner sc = new Scanner(System.in);
           
            if(player1.getTurn())
            {
                System.out.println("Player 1 turn");
                System.out.println("enter row");
                int row = sc.nextInt();
                System.out.println("enter col");
                int col = sc.nextInt();
                player1.place(row,col);
            }
            else{
                System.out.println("Player 2 turn");
                System.out.println("enter row");
                int row = sc.nextInt();
                System.out.println("enter col");
                int col = sc.nextInt();
                player2.place(row, col);
            }
        }
    }
}
