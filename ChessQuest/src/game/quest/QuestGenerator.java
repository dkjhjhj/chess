package game.quest;

import java.util.List;
import java.util.Random;

import game.model.Color;
import game.model.piece.Bishop;
import game.model.piece.King;
import game.model.piece.Knight;
import game.model.piece.Pawn;
import game.model.piece.Piece;
import game.model.piece.Queen;
import game.model.piece.Rook;
import game.quest.type.Move.CapturedQuest;
import game.quest.type.Move.MoveQuest;
import game.quest.type.Special.CastlingQuest;
import game.quest.type.Special.PromotionQuest;

// pieces 변수는 AI의 도움을 받았습니다.
public class QuestGenerator {
	private List<Class<? extends Piece>> pieces = List.of(
			Pawn.class,
			Knight.class,
			Bishop.class,
			Rook.class,
			Queen.class,
			King.class
	);
	
	public Quest generatorQuest(Color color) {
		Random random = new Random();
		
		int type = random.nextInt(4);
		switch(type) {
		case 0:
			return generatorMoveQuest(color);
		case 1:
			return generatorCapturedQuest(color);
		case 2:
			return generatorPromotionQuest(color);
		case 3:
			return generatorCastlingQuest(color);
		default:	// TODO: 예외처리 필요
			return null;
		}
	}
	
	private MoveQuest generatorMoveQuest(Color color) {
		Random random = new Random();
		
		Class<? extends Piece> pieceType = pieces.get(random.nextInt(pieces.size()));
		
		int target = random.nextInt(8) + 3;
		String pieceName = pieceType.getSimpleName();
		
		return new MoveQuest(
				String.format("%s의 행진", pieceName),
				String.format("%s을(를) %d회 이동시키세요.", pieceName, target),
				target, color, pieceType);
	}
	
	private CapturedQuest generatorCapturedQuest(Color color) {
		Random random = new Random();
		
		Class<? extends Piece> pieceType = pieces.get(random.nextInt(pieces.size()));
		
		int target = random.nextInt(3) + 1;
		String pieceName = pieceType.getSimpleName();
		
		return new CapturedQuest(
				String.format("%s의 사냥", pieceName),
				String.format("%s(으)로 기물을 %d개 사냥하세요.", pieceName, target),
				target, color, pieceType);
	}
	
	private PromotionQuest generatorPromotionQuest(Color color) {
		Random random = new Random();
		
		Class<? extends Piece> pieceType = pieces.get(random.nextInt(pieces.size() - 2) + 1);
		
		String pieceName = pieceType.getSimpleName();
		
		return new PromotionQuest(
				String.format("Pawn의 승진", pieceName),
				String.format("Pawn을 %s(으)로 승진시키세요.", pieceName),
				color, pieceType);
	}
	
	private CastlingQuest generatorCastlingQuest(Color color) {
		Random random = new Random();
		
		int castlingDirection = random.nextInt(2);
		String directionName = castlingDirection == King.LEFT ? "King" : "Queen";
		
		return new CastlingQuest(
				String.format("King의 캐슬링"),
				String.format("King을 %s사이드 방향으로 승진시키세요.", directionName),
				color, castlingDirection);
	}
}