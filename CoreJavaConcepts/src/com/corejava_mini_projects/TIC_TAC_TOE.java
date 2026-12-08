/*package com.corejava_mini_projects;

import java.util.Scanner;

public class TIC_TAC_TOE {
	static char[][] board = new char[3][3];
	static char cur_palyer = 'X';
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board[i].length; j++) {
				board[i][j] = ' ';
			}
		}
		while (true) {
			printBoard();
			System.out.println("****************************");
			System.out.println(cur_palyer + "'s turn");
			System.out.println("choose row between (0-2):");
			int row = sc.nextInt();
			System.out.println("Choose col between (0-2) :");
			int col = sc.nextInt();
			if (row < 0 || row > 2 || col < 0 || col > 2 || board[row][col] != ' ') {
				System.out.println("You choose invalid cell !!! Please select correct position");
				continue;
			}

			board[row][col] = cur_palyer;
			if (checkWinner()) {
				System.out.println("The winner of the game is :" + cur_palyer);
				printBoard();
				break;
			}
			if (isBoardFull()) {
				System.out.println("Game end draw match .. both players can leavr for the day!!!");
				printBoard();
				break;
			}
			cur_palyer = (cur_palyer == 'X' )? 'O' : 'X';
		}

	}

	static boolean checkWinner() {
		// check row
		for (int i = 0; i < board.length; i++) {
			if (board[i][0] == cur_palyer && board[i][1] == cur_palyer && board[i][2] == cur_palyer) {
				return true;
			}
		}
		// col
		for (int i = 0; i < board.length; i++) {
			if (board[0][i] == cur_palyer && board[1][i] == cur_palyer && board[2][i] == cur_palyer) {
				return true;
			}
		}
		// diagonals
		if (board[0][0] == cur_palyer && board[1][1] == cur_palyer && board[2][2] == cur_palyer) {
			return true;
		}
		if (board[0][2] == cur_palyer && board[1][1] == cur_palyer && board[2][0] == cur_palyer) {
			return true;
		}
		return false;
	}

	static boolean isBoardFull() {
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board[i].length; j++) {
				if (board[i][j] == ' ') {
					return false;
				}
			}
		}
		return true;
	}

	static void printBoard() {
		System.out.println("-----------------");
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board.length; j++) {
				System.out.print(board[i][j] + " |");
			}
			System.out.println();
			System.out.println("---------------");
		}
	}

}*/

// ************************complete colorful Tic-Tac-Toe Java program 🎮❤️*****************************************

package com.corejava_mini_projects;

import java.util.Scanner;

public class TIC_TAC_TOE {

    static char[][] board = new char[3][3];
    static char cur_palyer = 'X';
    static Scanner sc = new Scanner(System.in);

    // Colors
    static final String RESET = "\u001B[0m";
    static final String RED = "\u001B[31m";
    static final String GREEN = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String BLUE = "\u001B[34m";
    static final String PURPLE = "\u001B[35m";
    static final String CYAN = "\u001B[36m";
    static final String BOLD = "\u001B[1m";

    public static void main(String[] args) {

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = ' ';
            }
        }

        System.out.println(CYAN + BOLD);
        System.out.println("=================================");
        System.out.println("          TIC - TAC - TOE");
        System.out.println("=================================" + RESET);

        while (true) {

            printBoard();

            System.out.println(PURPLE + "*********************************" + RESET);

            if (cur_palyer == 'X') {
                System.out.println(RED + BOLD + "        PLAYER X'S TURN" + RESET);
            } else {
                System.out.println(GREEN + BOLD + "        PLAYER O'S TURN" + RESET);
            }

            System.out.println(YELLOW + "Choose row between (0-2):" + RESET);
            int row = sc.nextInt();

            System.out.println(YELLOW + "Choose col between (0-2):" + RESET);
            int col = sc.nextInt();

            if (row < 0 || row > 2 || col < 0 || col > 2 || board[row][col] != ' ') {
                System.out.println(RED + BOLD + "Invalid cell! Please select correct position." + RESET);
                continue;
            }

            board[row][col] = cur_palyer;

            if (checkWinner()) {

                printBoard();

                System.out.println(GREEN + BOLD);
                System.out.println("*********************************");
                System.out.println("       WINNER IS: " + cur_palyer + "!");
                System.out.println("       CONGRATULATIONS!");
                System.out.println("*********************************" + RESET);

                break;
            }

            if (isBoardFull()) {

                printBoard();

                System.out.println(YELLOW + BOLD);
                System.out.println("*********************************");
                System.out.println("          GAME DRAW!");
                System.out.println("       WELL PLAYED BOTH!");
                System.out.println("*********************************" + RESET);

                break;
            }

            cur_palyer = (cur_palyer == 'X') ? 'O' : 'X';
        }
    }

    static boolean checkWinner() {

        // Check row
        for (int i = 0; i < board.length; i++) {
            if (board[i][0] == cur_palyer && board[i][1] == cur_palyer && board[i][2] == cur_palyer) {
                return true;
            }
        }

        // Check column
        for (int i = 0; i < board.length; i++) {
            if (board[0][i] == cur_palyer && board[1][i] == cur_palyer && board[2][i] == cur_palyer) {
                return true;
            }
        }

        // Check diagonals
        if (board[0][0] == cur_palyer && board[1][1] == cur_palyer && board[2][2] == cur_palyer) {
            return true;
        }

        if (board[0][2] == cur_palyer && board[1][1] == cur_palyer && board[2][0] == cur_palyer) {
            return true;
        }

        return false;
    }

    static boolean isBoardFull() {

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }

        return true;
    }

    static void printBoard() {

        System.out.println(CYAN + BOLD);
        System.out.println("=================================");
        System.out.println("          GAME BOARD");
        System.out.println("=================================" + RESET);

        System.out.println(YELLOW + "        0     1     2" + RESET);

        for (int i = 0; i < board.length; i++) {

            System.out.print(BLUE + "   " + i + "    " + RESET);

            for (int j = 0; j < board.length; j++) {

                if (board[i][j] == 'X') {
                    System.out.print(RED + BOLD + "  X  " + RESET);
                } 
                else if (board[i][j] == 'O') {
                    System.out.print(GREEN + BOLD + "  O  " + RESET);
                } 
                else {
                    System.out.print(PURPLE + "  -  " + RESET);
                }

                if (j < 2) {
                    System.out.print(CYAN + "|" + RESET);
                }
            }

            System.out.println();

            if (i < 2) {
                System.out.println(CYAN + "       -----------------" + RESET);
            }
        }

        System.out.println(CYAN + "=================================" + RESET);
    }
}
























