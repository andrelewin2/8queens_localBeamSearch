package lbs;

import java.util.Arrays;

public class chess_board {
	char[][] board =   {{'0','0','0','Q','0','0','0','0'},
			{'0','0','0','0','0','Q','0','0'},
			{'0','0','0','0','0','0','0','Q'},
			{'0','0','Q','0','0','0','0','0'},
			{'0','0','0','0','0','0','0','0'},
			{'Q','0','0','0','0','0','0','0'},
			{'0','0','0','0','0','0','Q','0'},
			{'0','Q','0','0','Q','0','0','0'}};
	int[] h_calc_array = new int[8];
	int[] h_percolumn = new int[8];
	int h = 0;
	
	chess_board() {}
	
	public static String toString(char[][] board) {
		String str = ""; 
		for (int y = 0; y<8; y++) {
			for (int x = 0; x<8; x++) { 
				str += board[y][x] + "|"; }
			str += '\n'; }
		return str; }
	
	public int eval_h() {
		int Q_xLoc;
		int q_index_y = -1;
		int x_diag_r, diag_y;  
		
		for (int x = 0; x<8; x++) { 
			for (int y = 0; y<8; y++) {
				if (this.board[y][x] == 'Q') { 
					q_index_y = y; } }
			
			Q_xLoc = x;
			for (diag_y = 0; diag_y<8; diag_y++ ) {
				x_diag_r = Q_xLoc + abs(diag_y-q_index_y);
				if (x != x_diag_r) {
					if (x_diag_r < 8 && x_diag_r >= 0) {
						if (this.board[diag_y][x_diag_r] == 'Q') { 
							this.h_calc_array [Q_xLoc]++; } } } }
			for (int x_lat = 0; x_lat<8; x_lat++ ) {
				if (x != x_lat) {
					if (this.board[q_index_y][x_lat] == 'Q') { 
						this.h_calc_array[Q_xLoc]++; } } }
		}
		
		for (int i = 0; i<8; i++) {
			this.h += this.h_calc_array[i]; }
		return this.h; }
	
	public static int eval_h_perBlock(char[][] board) {
		int h = 0;
		int Q_xLoc;
		int q_index_y = -1;
		int x_diag_r, diag_y;
		int[] h_calc_array = new int[8];
		
		for (int x = 0; x<8; x++) { 
			for (int y = 0; y<8; y++) {
				if (board[y][x] == 'Q') { 
					q_index_y = y; } }
			
			Q_xLoc = x;
			for (diag_y = 0; diag_y<8; diag_y++ ) {
				x_diag_r = Q_xLoc + abs(diag_y-q_index_y);
				if (x != x_diag_r) {
					if (x_diag_r < 8 && x_diag_r >= 0) {
						if (board[diag_y][x_diag_r] == 'Q') { 
							h_calc_array [Q_xLoc]++; } } } } 
			for (int x_lat = 0; x_lat<8; x_lat++ ) {
				if (x != x_lat && x < x_lat) {
					if (board[q_index_y][x_lat] == 'Q') { 
						h_calc_array [Q_xLoc]++; } } } }
		
		for (int i = 0; i<8; i++) {
			h += h_calc_array[i]; }
		return h; }
	
	public int[] eval_h_percolumn() {
		int Q_xLoc;
		int q_index_y = -1;
		int x_diag_r, x_diag_l, diag_y;  
		
		for (int x = 0; x<8; x++) { 
			for (int y = 0; y<8; y++) {
				if (this.board[y][x] == 'Q') { 
					q_index_y = y; } }
			
			Q_xLoc = x;
			for (diag_y = 0; diag_y<8; diag_y++ ) {
				x_diag_r = Q_xLoc + abs(diag_y-q_index_y);
				if (x != x_diag_r) {
					if (x_diag_r < 8 && x_diag_r >= 0) {
						if (this.board[diag_y][x_diag_r] == 'Q') { 
							this.h_calc_array [Q_xLoc]++; } } } }
			
			Q_xLoc = x;
			for (diag_y = 0; diag_y<8; diag_y++ ) {
				x_diag_r = Q_xLoc + abs(diag_y-q_index_y);
				x_diag_l = Q_xLoc - abs(diag_y-q_index_y);
				if (x_diag_l != x_diag_r) {
					if (x_diag_r < 8 && x_diag_r >= 0) {
						if (this.board[diag_y][x_diag_r] == 'Q') { 
							this.h_percolumn[Q_xLoc]++; } }
					if (x_diag_l < 8 && x_diag_l >= 0) {
						if (this.board[diag_y][x_diag_l] == 'Q') { 
							this.h_percolumn[Q_xLoc]++; } } } } }
		
		return this.h_percolumn;
	}
	
	public char[][] eval() {
		int q_index_y = -1;
		char[][] board_copy;
		char[][] return_board = clone(this.board);
		
		for (int x = 0; x<8; x++) {
			for (int y = 0; y<8; y++) {
				if (this.board[y][x] == 'Q') { 
					q_index_y = y; } }
			
			for (int y = 0; y<8; y++) {
				if (y == q_index_y) {
					continue; }
				
				board_copy = clone(this.board);
				board_copy[q_index_y][x] = '0';
				board_copy[y][x] = 'Q';
				return_board[y][x] = Character.forDigit
						(eval_h_perBlock(board_copy), 10); }
		}
		
		return return_board;
	}

	private static int abs(int value) {
		if (value >= 0) { return value; } 
		else { return 0-value; }}
	
	private static char[][] clone (char[][] board) {
		int size = 8;
		char[][] return_state = new char[size][size];
		for (int i = 0; i < size; i++) {
			return_state[i] = Arrays.copyOf(board[i], size); }
		return return_state; }
}
