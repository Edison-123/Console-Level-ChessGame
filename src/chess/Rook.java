package chess;

public class Rook extends Piece{
    public Rook(boolean isWhite){
        super(isWhite);
    }
    @Override
    boolean isValidMove(ChessBoard chessBoard, int startRow, int startCol, int endRow, int endCol) {
        //Straight Move Check
        int rowDiff =  Math.abs(startRow-endRow);
        int colDiff = Math.abs(startCol-endCol);
        boolean isStraightMove = rowDiff==0 || colDiff==0;

        if(!isStraightMove){
//            System.out.println("Not a Valid Move");
            return false;
        }

        //Check for interruption
        if(!chessBoard.straightMoveCheck(startRow,startCol,endRow,endCol)){
//            System.out.println("Something on the way");
            return false;
        }

        return true;
    }


//    @Override
//    boolean attacksSquare(ChessBoard chessBoard, int startRow, int startCol, int endRow, int endCol) {
//        return chessBoard.straightMoveCheck(chessBoard, startRow, startCol, endRow, endCol);
//    }

    @Override
    char getSymbol() {
        return isWhite ? 'R' : 'r';
    }
}
