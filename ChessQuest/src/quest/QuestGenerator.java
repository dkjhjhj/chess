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
	
	public Quest generatorQuest(Color color) {
		Random random = new Random();
		
		int type = random.nextInt(1);
		switch(type) {
		case 0:
			return generatorMoveQuest(color);
		default:
			return null;
		}
	}
	
	private MoveQuest generatorMoveQuest(Color color) {
		Random random = new Random();
		
		Class<? extends Piece> pieceType = pieces[random.nextInt(pieces.length)];
		
		int target = random.nextInt(8) + 3;
		String pieceName = pieceType.getSimpleName();
		
		return new MoveQuest(
				String.format("%s의 행진", pieceName),
				String.format("%s을(를) %d회 이동시키세요.", pieceName, target),
				target, color, pieceType);
	}
}
