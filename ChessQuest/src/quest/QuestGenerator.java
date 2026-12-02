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
	public MoveQuest generatorMoveQuest() {
		Random random = new Random();
		
		Class<? extends Piece>[] pieces = new Class[] {
				Pawn.class,
				Knight.class,
				Bishop.class,
				Rook.class,
				Queen.class,
				King.class
		};
		
		Class<? extends Piece> pieceType = pieces[random.nextInt(pieces.length)];
		
		int target = random.nextInt(8) + 3;
		String pieceName = pieceType.getSimpleName();
		
		return new MoveQuest(
				String.format("%s의 행진", pieceName),
				String.format("%s을(를) %d회 이동시키세요.", pieceName, target),
				target,
				pieceType);
	}
}
