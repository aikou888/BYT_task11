package ex6;

public class TicTacToe {
	private static final char EMPTY = '-';
	private static final int BOARD_SIZE = 9;
	private static final int NO_MOVE = -1;
	private static final int[][] WINNING_LINES = {
			{ 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 }, { 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 }, { 0, 4, 8 }, { 2, 4, 6 }
	};

	private final String board;

	public TicTacToe(String boardState) {
		validateBoard(boardState);
		this.board = boardState;
	}

	public TicTacToe(String boardState, int position, char player) {
		validateBoard(boardState);
		validatePosition(position);
		StringBuilder updatedBoard = new StringBuilder(boardState);
		updatedBoard.setCharAt(position, player);
		this.board = updatedBoard.toString();
	}

	public String getBoard() {
		return board;
	}

	public TicTacToe makeMove(int position, char player) {
		return new TicTacToe(board, position, player);
	}

	public int suggestMove(char player) {
		int winningMove = findWinningMove(player);
		if (winningMove != NO_MOVE) {
			return winningMove;
		}
		return findFirstAvailableMove();
	}


	public char winner() {
		for (int[] line : WINNING_LINES) {
			if (isWinningLine(line)) {
				return board.charAt(line[0]);
			}
		}
		return EMPTY;
	}

	private int findWinningMove(char player) {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (isCellEmpty(i) && makeMove(i, player).winner() == player) {
				return i;
			}
		}
		return NO_MOVE;
	}

	private int findFirstAvailableMove() {
		return board.indexOf(EMPTY);
	}

	private boolean isWinningLine(int[] line) {
		char first = board.charAt(line[0]);
		return first != EMPTY && first == board.charAt(line[1]) && first == board.charAt(line[2]);
	}

	private boolean isCellEmpty(int position) {
		return board.charAt(position) == EMPTY;
	}

	private void validatePosition(int position) {
		if (position < 0 || position >= BOARD_SIZE) {
			throw new IllegalArgumentException("Position out of bounds: " + position);
		}
	}

	private void validateBoard(String boardState) {
		if (boardState == null || boardState.length() != BOARD_SIZE) {
			throw new IllegalArgumentException("Board must contain exactly " + BOARD_SIZE + " characters");
		}
	}

}