package game.manager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ServerClient.ChessInf;
import game.model.Board;
import game.model.Color;
import game.model.Move;
import game.model.Position;
import game.model.piece.Bishop;
import game.model.piece.King;
import game.model.piece.Knight;
import game.model.piece.Pawn;
import game.model.piece.Piece;
import game.model.piece.PieceType;
import game.model.piece.Queen;
import game.model.piece.Rook;
import game.quest.Quest;

public class GameManager {
	public static final int BOARD_WIDTH = 8;
	public static final int BOARD_HEIGHT = 8;
	
	private Board board;
	private QuestManager questManager;
	private DrawManager drawManager;
	
	private Position pendingPromotion;	
	private Position selectPosition;
	
	private Color currentTurn;
	private boolean gameOver = false;
	
	private Map<Color , Integer> scores = new HashMap<>();
	
	public GameManager() {
		questManager = new QuestManager(this);
		drawManager = new DrawManager(this);
		
		board = new Board();
		currentTurn = Color.WHITE;
		
		scores.put(Color.WHITE, 0);
		scores.put(Color.BLACK, 0);
		
		initializeBoard();
		initializeQuest();
	}
	
	private void initializeBoard() {
		for(int col = 0; col < BOARD_WIDTH; col++) {
			Pawn whitePawn = new Pawn(Color.WHITE, new Position(BOARD_HEIGHT - 2, col));
			Pawn blackPawn = new Pawn(Color.BLACK, new Position(1, col));
			
			board.setPiece(whitePawn.getPosition(), whitePawn);
			board.setPiece(blackPawn.getPosition(), blackPawn);
		}
		
		Piece[] whitePieces = createBackRow(Color.WHITE, BOARD_HEIGHT - 1);
		Piece[] blackPieces = createBackRow(Color.BLACK, 0);
		
		for(int i = 0; i < whitePieces.length; i++) {
			board.setPiece(whitePieces[i].getPosition(), whitePieces[i]);
			board.setPiece(blackPieces[i].getPosition(), blackPieces[i]);
		}
	}
	
	private Piece[] createBackRow(Color color, int row) {
		return new Piece[] {
			new Rook(color, new Position(row, 0)),
			new Knight(color, new Position(row, 1)),
			new Bishop(color, new Position(row, 2)),
			new Queen(color, new Position(row, 3)),
			new King(color, new Position(row, 4)),
			new Bishop(color, new Position(row, 5)),
			new Knight(color, new Position(row, 6)),
			new Rook(color, new Position(row, 7))
		};
	}

	private void initializeQuest() {
		for(int i = 0; i < 3; i++) {
			questManager.generateQuest(Color.WHITE);
			questManager.generateQuest(Color.BLACK);
		}
	}
	
	private void changeTurn() {
		if(currentTurn == Color.BOTH) {
			return;
		}
		
		currentTurn = (currentTurn == Color.WHITE) ? Color.BLACK : Color.WHITE;
	}
	
	public void finishTurn() { // 임시방편
		changeTurn();
		
		if (RuleManager.isCheckmate(board, currentTurn)) {
			gameOver = true;
			// 체크메이트
		} else if (RuleManager.isStalemate(board, currentTurn)) {
			gameOver = true;
			// 스테일메이트
		}
	}
	
	private boolean undoMove() {
		if(!board.undoMove()) {
			return false;
		}
		
		changeTurn();
		
		return true;
	}
	
	private boolean isPromotion(Position position) {
		Piece piece = board.getPiece(position);
		
		if(!(piece instanceof Pawn)) {
			return false;
		}
		
		switch(piece.getColor()) {
			case Color.WHITE:
				return position.getRow() == 0;
			case Color.BLACK:
				return position.getRow() == BOARD_HEIGHT - 1;
			default:
				return false;
		}
	}
	
	private void updateScore(Color color, int score) {
		scores.put(color, scores.get(color) + score);
	}
	
	public Color getCurrentTurn() {
		return currentTurn;
	}

	/**
	 * 보드판 전체를 반환한다.
	 * 
	 * @return 기물들의 8x8 배열
	 */
	public Piece[][] getBoard() {
		return board.getBoard();
	}
	
	/**
	 * 특정 좌표에 위치한 기물을 반환한다.
	 *
	 * @param position 조회할 기물의 위치
	 * @return 해당 위치의 기물, 기물이 없다면 null
	 */
	public Piece getPiece(Position position) {
		return board.getPiece(position);
	}
	
	public void setPiece(Position position, Piece piece) {
		board.setPiece(position, piece);
	}
	
	/**
	 * 특정 좌표에 위치한 기물의 이동가능한 좌표들을 반환한다.
	 * 
	 * @param position 조회할 기물의 위치
	 * @return 해당 위치의 기물이 이동가능한 좌표 목록, 없다면 빈 리스트
	 */
	public List<Position> getPossibleMoves(Position position) {
		Piece piece = getPiece(position);
		
		if(piece == null) {
			return new ArrayList<>();
		}
		
		return piece.getPossibleMoves(board);
	}
	
	/**
	 * 보드의 칸을 클릭했을 때 기물 선택 또는 이동을 처리한다.
	 * 
	 * @param position 클릭한 칸의 좌표
	 */
	public void handleBoardClick(Position position) {
		if(selectPosition == null) {
			if(isSelectable(position)) {
				selectPosition = position;
			}
			
			return;
		}
		
		if(selectPosition.equals(position)) {
			selectPosition = null;
			return;
		}
		
		if(getPossibleMoves(selectPosition).contains(position)) {
			//movePiece(selectPosition, position);
			selectPosition = null;
			return;
		}
		
		selectPosition = null;
		if(isSelectable(position)) {
			selectPosition = position;
		}
	}
	
	public void handleRemoteMove(ChessInf info) {
		movePiece(info.getFrom(), info.getTo());
	}
	
	public Position getSelectPosition() {
		return selectPosition;
	}
	
	/**
	 * 한 좌표에서 다른 좌표로 기물을 이동시킨다.
	 * 
	 * @param from 기물이 위치할 첫 번째 좌표
	 * @param to 기물이 이동할 두 번째 좌표
	 */
	private void movePiece(Position from, Position to) {
		board.movePiece(from, to);
		if(isPromotion(to)) {
			pendingPromotion = to;
			return;
		}
		
		Move move = board.getMove();
		
		int score = 0;
		if(move.getCapturedPiece() != null) {
			score = move.getCapturedPiece().getScore();
			updateScore(currentTurn, score);
		}
		
		score = questManager.updateQuests(move, currentTurn);
		updateScore(currentTurn, score);
		
		drawManager.checkDraw(move);
		
		finishTurn();
	}

	/**
	 * 프로모션 타입을 받고, 폰을 프로모션시킨다.
	 * 
	 * @param type 프로모션할 기물의 타입
	 */
	public void promotionPiece(PieceType type) {
		if(pendingPromotion == null) {
			return;
		}
		
		board.promote(pendingPromotion, type);
		pendingPromotion = null;
		
		//finishTurn(); // 임시방편
	}
	
	/**
	 * 현재 턴이 맞는지 체크한다.
	 * 
	 * @param position 움직이고자하는 기물의 위치
	 * @return 기물의 이동가능 여부 판단
	 */
	public boolean isSelectable(Position position) {
		Piece piece = getPiece(position);
		
		return piece != null
				&& piece.getColor() == currentTurn;
	}
	
	/**
	 * 한 턴 뒤로 무른다.
	 */
	public void undoTurn() {
		if(!undoMove()) return;
		if(!undoMove()) return;
	}
	
	/**
	 * 색상에 맞는 퀘스트들을 반환한다.
	 * 
	 * @param color 퀘스트를 불러올 색
	 * @return 퀘스트 리스트
	 */
	public List<Quest> getQuests(Color color) {
		return questManager.getQuests(color);
	}
	//
	public void setQuests(List<Quest> quests, Color color) {
		questManager.setQuests(quests, color);
	}
	//
	public int getScore(Color color) {
		return scores.get(color);
	}
}