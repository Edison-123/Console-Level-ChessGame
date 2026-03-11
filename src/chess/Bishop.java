package chess;

public class Bishop extends Piece{
    public Bishop(boolean isWhite){
        super(isWhite);
    }

    @Override
    boolean isValidMove(ChessBoard chessBoard, int startRow, int startCol, int endRow, int endCol) {
       //Check for Interruption
        if(!chessBoard.diagonalMoveCheck(startRow,endRow,startCol,endCol)){
            return false;
        }
        return true;
    }

//    @Override
//    boolean attacksSquare(ChessBoard chessBoard, int startRow, int startCol, int endRow, int endCol) {
//        return chessBoard.diagonalMoveCheck(chessBoard, startRow, startCol, endRow, endCol);
//    }

    @Override
    char getSymbol() {
        return isWhite ? 'B' : 'b';
    }
}
