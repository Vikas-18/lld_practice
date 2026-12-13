package tic_tac_toe;

public class Player {
    private String name;
    private boolean turn;
    private Type type;
    private Board board;
    Player(String name,boolean turn,Type type)
    {
        this.name = name;
        this.turn = turn;
        this.type = type;
    }
    public String getName() {
        return name;
    }
    public void setTurn(boolean turn) {
        this.turn = turn;
    }
    public boolean getTurn()
    {
        return this.turn;
    }

    public void setBoard(Board board)
    {
        this.board = board;
    }

    public void place(int row,int col)
    {
        board.place(row, col, type, Player.this);
    }

}
