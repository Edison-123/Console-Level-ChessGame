package chess;

public class Pawn extends Piece{

    public Pawn(boolean isWhite){
        super(isWhite);
    }

    @Override
    boolean isValidMove(ChessBoard chessBoard,int startRow, int startCol, int endRow, int endCol) {
        int direction = isWhite ? -1 : 1;

        //One Straight Move
        if(startCol == endCol &&
                startRow+direction == endRow &&
                    chessBoard.getPiece(endRow,endCol)==null){
            return true;
        }

        //Two Straight Move
        int twoMoveIndex = isWhite ? 6 : 1;

        if(startRow==twoMoveIndex && startCol == endCol &&
                startRow+2*direction==endRow &&
                    chessBoard.getPiece(startRow + direction, startCol) == null &&
                        chessBoard.getPiece(endRow,endCol)==null){
            return true;
        }

        //Diagonal Move
        Piece destination = chessBoard.getPiece(endRow,endCol);
        if(Math.abs(startCol-endCol)==1 &&
                startRow+direction == endRow &&
                    destination!=null &&
                        destination.isWhite!=this.isWhite){
            return true;
        }

        // En passant capture
        if(endRow == chessBoard.enPassantRow &&
                endCol == chessBoard.enPassantCol){
            return true;
        }

        return false;
    }

    @Override
    public boolean attacksSquare(ChessBoard board,
                                 int startRow, int startCol,
                                 int targetRow, int targetCol){

        int direction = isWhite ? -1 : 1;

        return (targetRow == startRow + direction) &&
                (Math.abs(targetCol - startCol) == 1);
    }

    @Override
    char getSymbol() {
        return isWhite ? 'P' : 'p';
    }
}
