package chess;

public class Queen extends Piece{

    public Queen(boolean isWhite){
        super(isWhite);
    }
    @Override
    boolean isValidMove(ChessBoard chessBoard, int startRow, int startCol, int endRow, int endCol) {
        int rowDiff = Math.abs(startRow - endRow);
        int colDiff = Math.abs(startCol - endCol);

        boolean isStraightMove = (rowDiff==0 && colDiff!=0) || (colDiff==0 && rowDiff!=0);
        boolean isDiagonalMove = (rowDiff==colDiff && rowDiff!=0);

        //Not a Queen Move
        if(!isDiagonalMove && !isStraightMove){
            return false;
        }

        //Straight Move
        if(isStraightMove && !chessBoard.straightMoveCheck(startRow,endRow,startCol,endCol)){
            return false;
        }
        //Diagonal Move
        else if(isDiagonalMove && !chessBoard.diagonalMoveCheck(startRow,endRow,startCol,endCol)){
            return false;
        }

        return true;
    }

//    @Override
//    boolean attacksSquare(ChessBoard chessBoard, int startRow, int startCol, int endRow, int endCol) {
//        return chessBoard.straightMoveCheck(chessBoard, startRow, startCol, endRow, endCol) ||
//                chessBoard.diagonalMoveCheck(chessBoard, startRow, startCol, endRow, endCol);
//    }

    @Override
    char getSymbol() {
        return isWhite ? 'Q' : 'q';
    }
}
