package com.tictactoe;

import java.util.Scanner;

public class TicTacToe {

	static char[][] board = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };

	static char player = 'X';

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		while (true) {
			displayBoard();
			System.out.println("Player " + player + " enter row (0-2): ");
			int row = sc.nextInt();
			System.out.println("Player " + player + " enter column (0-2): ");
			int col = sc.nextInt();

			// validate move
			if (row < 0 || row > 2 || col < 0 || col > 2 || board[row][col] != ' ') {
				System.out.println("Invalid move, try again.");
				continue;
			}

			// place the move
			board[row][col] = player;

			// check winner
			if (isWinner()) {
				displayBoard();
				System.out.println("Congratulations! Player " + player + " wins!");
				break;
			}

			// check draw
			if (isBoardFill()) {
				displayBoard();
				System.out.println("It's a draw!");
				break;
			}

			// switch player
			player = (player == 'X') ? 'O' : 'X';
		}

		sc.close();
	}

	public static void displayBoard() {
		System.out.println("-------------");
		for (char[] row : board) {
			System.out.print("| ");
			for (char c : row) {
				System.out.print(c + " | ");
			}
			System.out.println();
			System.out.println("-------------");
		}
	}

	public static boolean isBoardFill() {
		for (char[] row : board) {
			for (char c : row) {
				if (c == ' ') {
					return false;
				}
			}
		}
		return true;
	}

	public static boolean isWinner() {
		// check rows
		for (int i = 0; i < 3; i++) {
			if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
				return true;
			}
		}

		// check cols
		for (int i = 0; i < 3; i++) {
			if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
				return true;
			}
		}

		// check diagonals
		if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
			return true;
		}
		if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
			return true;
		}

		return false;
	}
}