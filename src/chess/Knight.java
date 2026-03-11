package chess;

public class Knight extends Piece{

    public Knight(boolean isWhite){
        super(isWhite);
    }
    @Override
    boolean isValidMove(ChessBoard chessBoard, int startRow, int startCol, int endRow, int endCol) {
        int rowDiff = Math.abs(startRow - endRow);
        int colDiff = Math.abs(startCol - endCol);

        //No movement Check
        boolean knightMove = (rowDiff==2 && colDiff==1) || (rowDiff==1 && colDiff==2);

        if(!knightMove){
            return false;
        }
        return true;
    }

//    @Override
//    boolean attacksSquare(ChessBoard chessBoard, int startRow, int startCol, int endRow, int endCol) {
//        return isValidMove(chessBoard, startRow, startCol, endRow, endCol);
//    }

    @Override
    char getSymbol() {
        return isWhite ? 'N' : 'n';
    }
}
