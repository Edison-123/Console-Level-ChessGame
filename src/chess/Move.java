package chess;

public class Move {
    private final int startRow;
    private final int startCol;
    private final int endRow;
    private final int endCol;
    private final Piece piece;
    private final Piece destination;

    public Move(int startRow,int startCol,int endRow,int endCol, Piece piece, Piece destination) {
        this.startCol = startCol;
        this.startRow = startRow;
        this.endCol = endCol;
        this.endRow = endRow;
        this.piece = piece;
        this.destination = destination;
    }

    public int getStartRow() {
        return startRow;
    }

    public int getStartCol() {
        return startCol;
    }

    public int getEndRow() {
        return endRow;
    }

    public int getEndCol() {
        return endCol;
    }

    public Piece getPiece() {
        return piece;
    }

    public Piece getDestination() {
        return destination;
    }
}
