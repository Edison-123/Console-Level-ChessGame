package chess;

import java.util.Scanner;

public class ChessBoard {
    private final Piece[][] chessBoard;
    public boolean WhiteMove;
    private int halfMoveClock = 0;

    //En passant Indexes
    int enPassantRow = -1;
    int enPassantCol = -1;

    Scanner input = new Scanner(System.in);

    //Constructor
    public ChessBoard(){
        this.chessBoard = new Piece[8][8];
        WhiteMove = true;
        setupBoard();
        display();
    }

    //Setup Board
    private void setupBoard(){

//        Black Pieces
//        chessBoard[0][0] = new Rook(false);
//        chessBoard[0][1] = new Knight(false);
//        chessBoard[0][2] = new Bishop(false);
//        chessBoard[0][3] = new Queen(false);
//        chessBoard[0][4] = new King(false);
//        chessBoard[0][5] = new Bishop(false);
//        chessBoard[0][6] = new Knight(false);
//        chessBoard[0][7] = new Rook(false);
//
//        Pawn Pieces
//        for(int col=0;col<8;col++){
//            chessBoard[1][col] = new Pawn(false);
//        }
//
//
//        //White Pieces
//        chessBoard[7][0] = new Rook(true);
//        chessBoard[7][1] = new Knight(true);
//        chessBoard[7][2] = new Bishop(true);
//        chessBoard[7][3] = new Queen(true);
//        chessBoard[7][4] = new King(true);
//        chessBoard[7][5] = new Bishop(true);
//        chessBoard[7][6] = new Knight(true);
//        chessBoard[7][7] = new Rook(true);
//
//        //Pawn Pieces
//        for(int col=0;col<8;col++){
//            chessBoard[6][col] = new Pawn(true);
//        }

        chessBoard[6][1] = new Pawn(true);
        chessBoard[4][2] = new Pawn(false);
        chessBoard[1][7] = new King(false);
        chessBoard[7][7] = new King(true);
    }

    //Execute the Moves
    public boolean playMove(String from,String to){

        //Indexes of piece and destination
        int[] start = indexes(from);
        int[] end = indexes(to);

        //Is indexes in my bound
        if(start[0] == -1 || end[0] == -1){
            System.out.println("Invalid input format");
            return false;
        }

        int startRow = start[0];
        int startCol = start[1];
        int endRow = end[0];
        int endCol = end[1];

        //No Movement Check
        if(startRow == endRow && startCol == endCol){
            System.out.println("No Movement");
            return false;
        }

        Piece piece = chessBoard[start[0]][start[1]];

        //Check piece not null
        if(piece==null) {
            System.out.println("No piece at given position");
            return false;
        }

        //Check if its Correct Move
        if(piece.isWhite != WhiteMove){
            System.out.println("Not your Piece");
            return false;
        }


        if(!isLegalMove(startRow, startCol, endRow, endCol, WhiteMove)){
            System.out.println("Illegal Move");
            return false;
        }

        Piece destination = chessBoard[endRow][endCol];

        boolean enPassantCapture = false;

        // Handle en passant capture
        if(piece instanceof Pawn &&
                endRow == enPassantRow &&
                endCol == enPassantCol &&
                destination==null){

            enPassantCapture = true;

            int capturedPawnRow = piece.isWhite ? endRow + 1 : endRow - 1;
            chessBoard[capturedPawnRow][endCol] = null;
        }

        //Pawn Promotion
        int promotionIndex = piece.isWhite ? 0 : 7;
        if(piece instanceof Pawn && promotionIndex == endRow){
            System.out.println("Select the piece the pawn to be Promoted (Q/R/B/N) : ");
            char pieceSelected =
        }

        chessBoard[endRow][endCol] = piece;
        chessBoard[startRow][startCol] = null;

        piece.hasMoved = true;

        // Reset or increment halfMoveClock
        if(piece instanceof Pawn || destination != null){
            halfMoveClock = 0;
        } else {
            halfMoveClock++;
        }

        enPassantRow = -1;
        enPassantCol = -1;

        //Set new en passant
        if(piece instanceof Pawn){
            if(Math.abs(startRow - endRow) == 2){
                // Pawn moved two squares
                enPassantRow = (startRow + endRow) / 2;
                enPassantCol = startCol;
            }
        }


        WhiteMove = !WhiteMove;

        display();
        System.out.println("Move Successful\n");
        return true;
    }

    //Generate index from input string
    private int[] indexes(String position){

        if(position == null || position.length() != 2)
            return new int[]{-1,-1};

        char file = position.charAt(0);
        char rank = position.charAt(1);

        if(file < 'a' || file > 'h' || rank < '1' || rank > '8')
            return new int[]{-1,-1};

        int col = file - 'a';
        int row = 8 - (rank - '0');

        return new int[]{row,col};
    }

    //To get the piece
    public Piece getPiece(int row,int col){
        return chessBoard[row][col];
    }

    //To Display the board
    public void display(){

        System.out.println("  a b c d e f g h");

        for(int row = 0; row < 8; row++){
            System.out.print((8 - row) + " ");

            for(int col = 0; col < 8; col++){
                Piece piece = getPiece(row, col);

                if(piece == null)
                    System.out.print(". ");
                else
                    System.out.print(piece.getSymbol() + " ");
            }

            System.out.println();
        }

        System.out.println();
    }

    //Straight Move Check
    public boolean straightMoveCheck(int startRow,int endRow,int startCol,int endCol){

        //No Movement
        if(startRow!=endRow && startCol!=endCol){
            return false;
        }

        //Horizontal Movement
        if(startRow==endRow){
            int direction = endCol > startCol ? 1 : -1;
            int col_end = Math.max(startCol,endCol);
            for(int col = startCol+direction;col!=endCol;col+=direction){
                Piece piece = this.getPiece(startRow,col);
                if(piece!=null){
                    return false;
                }
            }
        }
        //Vertical Movement
        else{
            int direction = endRow > startRow ? 1 : -1;
            for(int row = startRow+direction;row!=endRow;row+=direction){
                Piece piece = this.getPiece(row,startCol);
                if(piece!=null){
                    return false;
                }
            }
        }
        return true;
    }

    //Diagonal Move Check
    public boolean diagonalMoveCheck(int startRow,int endRow,int startCol,int endCol){
        int rowDiff = Math.abs(startRow - endRow);
        int colDiff = Math.abs(startCol - endCol);

        // No Movement || Not a Diagonal Move
        if(startRow==endRow || rowDiff!=colDiff){
            return false;
        }

        int rowDirection = startRow > endRow ? -1 : 1;
        int colDirection = startCol > endCol ? -1 : 1;

        //Next Position
        startRow+=rowDirection;
        startCol+=colDirection;

        //Diagonal Move Check
        for(int move = 1;move<rowDiff;move++){
            if(this.getPiece(startRow,startCol)!=null){
                return false;
            }
            startRow+=rowDirection;
            startCol+=colDirection;
        }

        return true;
    }

    //King is in Check
    public boolean isCheck(boolean WhiteSide){
        int king_row = -1;
        int king_col = -1;

        //To find the King Position
        boolean king_found = false;

        for(int row = 0;row<8;row++){
            for(int col = 0;col<8;col++){
                Piece piece = this.getPiece(row,col);
                if(piece instanceof King && piece.isWhite==WhiteSide){
                    king_row = row;
                    king_col = col;
                    king_found = true;
                    break;
                }
            }
            if(king_found){
                break;
            }
        }

        // Safety check
        if(king_row == -1){
            throw new IllegalStateException("King not found on board");
        }

        //To check any piece can attack king
        for(int row = 0;row<8;row++){
            for(int col = 0;col<8;col++){
                Piece piece = this.getPiece(row,col);
                if(piece!=null && piece.isWhite!=WhiteSide && piece.attacksSquare(this,row,col,king_row,king_col)){
                    return true;
                }
            }
        }

        return false;
    }

    //To check is a legal Move
    public boolean isLegalMove(int startRow, int startCol,
                               int endRow, int endCol,
                               boolean side){

        Piece piece = chessBoard[startRow][startCol];
        if(piece == null) return false;

        Piece destination = chessBoard[endRow][endCol];
        if(destination != null && destination.isWhite == side)
            return false;


        if(!piece.isValidMove(this, startRow, startCol, endRow, endCol))
            return false;


        // ---- Save state ----
        boolean originalHasMoved = piece.hasMoved;

        // ---- Simulate ----
        chessBoard[endRow][endCol] = piece;
        chessBoard[startRow][startCol] = null;

        boolean illegal = isCheck(side);

        // ---- Undo ----
        chessBoard[startRow][startCol] = piece;
        chessBoard[endRow][endCol] = destination;

        piece.hasMoved = originalHasMoved;

        return !illegal;
    }

    //Player has any legal Move
    private boolean hasLegalMove(boolean WhiteSide){
        for(int row = 0;row<8;row++){
            for(int col = 0;col<8;col++){
                Piece piece = this.getPiece(row,col);
                if(piece!=null && piece.isWhite==WhiteSide){
                    //I found a piece of same player. Now, We can check a valid move that will have no check

                    for(int i=0;i<8;i++){
                        for(int j=0;j<8;j++){

                            if(row==i && col==j) continue;

                            if(isLegalMove(row, col, i, j, WhiteSide)){
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    //CheckMate
    public boolean isCheckMate(boolean WhiteSide){
        if(!isCheck(WhiteSide)){
            return false;
        }

        return !hasLegalMove(WhiteSide);
    }

    //StaleMate
    public boolean isStaleMate(boolean WhiteSide){
        if(isCheck(WhiteSide)){
            return false;
        }

        return !hasLegalMove(WhiteSide);
    }

    public boolean isInsufficientMaterial(){

        int whiteMinor = 0;
        int blackMinor = 0;

        int whiteOther = 0;
        int blackOther = 0;

        for(int row = 0; row < 8; row++){
            for(int col = 0; col < 8; col++){
                Piece piece = chessBoard[row][col];

                if(piece == null) continue;

                if(piece instanceof King)
                    continue;

                if(piece instanceof Bishop || piece instanceof Knight){
                    if(piece.isWhite) whiteMinor++;
                    else blackMinor++;
                }
                else{
                    if(piece.isWhite) whiteOther++;
                    else blackOther++;
                }
            }
        }

        // If any rook, queen, or pawn exists → not insufficient
        if(whiteOther > 0 || blackOther > 0)
            return false;

        // King vs King
        if(whiteMinor == 0 && blackMinor == 0)
            return true;

        // King + minor vs King
        if((whiteMinor == 1 && blackMinor == 0) ||
                (whiteMinor == 0 && blackMinor == 1))
            return true;

        return false;
    }

    public boolean isFiftyMoveDraw(){
        return halfMoveClock >= 100;
    }
}
