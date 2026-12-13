package tic_tac_toe;

public class Board {
    public static Board instance;
    private String[][] board = new String[3][3];
    Player player1;
    Player player2;
    private boolean isFinished = false;
    private Board(Player player1,Player player2)
    {
        for(int i=0; i<3; i++)
        {
            for(int j=0; j<3; j++)
            {
                board[i][j] = ".";
            }
        }

        this.player1 = player1;
        this.player2 = player2;
    }

    public static synchronized Board getInstance(Player player1,Player player2)
    {
        if(instance==null)
        {
            instance = new Board(player1,player2);
            return instance;
        }
        else{
            return instance;
        }
    }


    public void place(int row,int col,Type type,Player player)
    {
        if(row>=0 && row<3 && col>=0 && col<3 && board[row][col].equals("."))
        {
            board[row][col] = type==Type.ROUND?"O":"X";
            String temp = type==Type.ROUND?"O":"X";
            System.out.println(player.getName()+" has place their "+type+ "at "+row+" "+col);
            if(check(board,temp,row,col))
            {
                this.isFinished = true;
                System.out.println(player.getName()+" won");
            }
            player.setTurn(false);
            if (player == player1) {
                player2.setTurn(true);
            } else {
                player1.setTurn(true);
            }
        }
        else{
            System.out.println("Please enter valid move");
        }
    }

public boolean check(String[][] board, String type, int row, int col) {

    // vertical check
    for (int i = 0; i < 3; i++) {
        int nrow = i;
        if (!board[nrow][col].equals(type))
            break;
        if (i == 2)
            return true;
    }

    // horizontal check
    for (int i = 0; i < 3; i++) {
        int ncol = i;
        if (!board[row][ncol].equals(type))
            break;
        if (i == 2)
            return true;
    }

    // right diagonal
    for (int i = 0; i < 3; i++) {
        if (!board[i][i].equals(type))
            break;
        if (i == 2)
            return true;
    }

    // left diagonal
    for (int i = 0; i < 3; i++) {
        if (!board[i][2 - i].equals(type))
            break;
        if (i == 2)
            return true;
    }

    return false;
}

    
    public boolean getIsFinished()
    {
        return this.isFinished;
    }

    

}
