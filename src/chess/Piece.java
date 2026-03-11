package chess;

public abstract class Piece {
    public boolean isWhite;
    public boolean hasMoved = false;

    public Piece(boolean isWhite) {
        this.isWhite = isWhite;
    }

    abstract boolean isValidMove(ChessBoard chessBoard,int startRow,int startCol,int endRow,int endCol);

    boolean attacksSquare(ChessBoard chessBoard,int startRow,int startCol,int endRow,int endCol){
        return isValidMove(chessBoard, startRow, startCol, endRow, endCol);
    }

    abstract char getSymbol();
}
