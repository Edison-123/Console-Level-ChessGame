package chess;

public class King extends Piece{

    public King(boolean isWhite){
        super(isWhite);
    }
    @Override
    boolean isValidMove(ChessBoard chessBoard, int startRow, int startCol, int endRow, int endCol) {
        //Only One-Step Move for King
        int rowDiff = Math.abs(startRow - endRow);
        int colDiff = Math.abs(startCol - endCol);

        //Not one move
        if(rowDiff>1 || colDiff >1){
            return false;
        }

        return true;
    }

    @Override
    boolean attacksSquare(ChessBoard chessBoard, int startRow, int startCol, int endRow, int endCol) {

        return Math.abs(startRow - endRow) <= 1
                && Math.abs(startCol - endCol) <= 1;
    }

    @Override
    char getSymbol() {
        return isWhite ? 'K' : 'k';
    }
}
