package quest;

import java.util.Random;

import model.Color;
import model.piece.Bishop;
import model.piece.King;
import model.piece.Knight;
import model.piece.Pawn;
import model.piece.Piece;
import model.piece.Queen;
import model.piece.Rook;
import quest.type.CaptureQuest;
import quest.type.MoveQuest;

public class QuestGenerator {
	private Class<? extends Piece>[] pieces = new Class[] {
			Pawn.class,
			Knight.class,
			Bishop.class,
			Rook.class,
			Queen.class,
			King.class
	};
	
	public Quest generatorQuest() {
		Random random = new Random();
		
		int type = random.nextInt(1);
		switch(type) {
		case 0:
			return generatorMoveQuest();
		default:
			return null;
		}
	}
	
	private MoveQuest generatorMoveQuest() {
		Random random = new Random();
		
		Class<? extends Piece> pieceType = pieces[random.nextInt(pieces.length)];
		
		int target = random.nextInt(8) + 3;
		String pieceName = pieceType.getSimpleName();
		
		return new MoveQuest(
				String.format("%s의 행진", pieceName),
				String.format("%s을(를) %d회 이동시키세요.", pieceName, target),
				target, pieceType);
	}
	
	private CaptureQuest generatorCaptureQuest() {
		Random random = new Random();
		
		Class<? extends Piece> pieceType = pieces[random.nextInt(pieces.length)];
		
		int target = random.nextInt(8) + 3;
		String pieceName = pieceType.getSimpleName();
		
		return new CaptureQuest(
				String.format("%s의 사냥", pieceName),
				String.format("%s으(로) 상대 기물을 %d개 잡으세요.", pieceName, target),
				target, pieceType);
	}
}