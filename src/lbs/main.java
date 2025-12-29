package lbs;

import java.util.Arrays;

public class main {
	public static void main(String[] args) {
		chess_board board = new chess_board();
		System.out.println(chess_board.toString(board.board));
		System.out.println(board.eval_h());
		System.out.println(Arrays.toString(board.eval_h_percolumn()));
		System.out.println(chess_board.toString(board.eval()));
	}
}
