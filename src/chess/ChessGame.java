package chess;

import java.util.Scanner;

public class ChessGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Chess Game Developed by Edison");

        System.out.print("Player 1 Name : ");
        String player1_name = input.nextLine();

        System.out.print("Player 2 Name : ");
        String player2_name = input.nextLine();

        Player player_1 = new Player(player1_name);
        Player player_2 = new Player(player2_name);

        System.out.println("Game Starts");
        ChessBoard chessBoard = new ChessBoard();
        boolean checkMate = false;

        while(true){
            //Fifty Move Draw
            if(chessBoard.isFiftyMoveDraw()){
                break;
            }

            //CheckMate
            if(chessBoard.isCheckMate(chessBoard.WhiteMove)){
                checkMate = true;
                break;
            }

            //StaleMate
            if(chessBoard.isStaleMate(chessBoard.WhiteMove)){
                break;
            }

            //Insufficient Material
            if(chessBoard.isInsufficientMaterial()){
                break;
            }

            //Who's Turn
            boolean whiteTurn = chessBoard.WhiteMove;
            boolean moved = false;

            while(!moved){
                System.out.println(
                        chessBoard.WhiteMove ? player_1.getName() + " plays"
                                : player_2.getName() + " plays"
                );
                System.out.println("Enter the position of piece to be moved");
                String from = input.next();

                System.out.println("Enter the position of piece to be placed");
                String to = input.next();

                moved = chessBoard.playMove(from, to);
            }
        }
        System.out.println("Game over!");
        if(checkMate){
            System.out.println(chessBoard.WhiteMove ? player_2.getName()+" Wins" : player_1.getName()+" Wins");
            return;
        }
        else{
            System.out.println("Draw");
        }
    }
}
