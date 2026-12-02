package quest.type;

import model.Color;
import model.piece.Piece;
import quest.Quest;

public class MoveQuest extends Quest{
	private Class<? extends Piece> pieceType;
	private Color color;
	
	public MoveQuest(String title, String description, int target, 
			Class<? extends Piece> pieceType) {
		super(title, description, target);
		this.pieceType = pieceType;
		this.color = color;
	}
	
	public void update(Piece piece) {
		if(piece.getClass() == pieceType
				&& this.color == piece.getColor()) {
			progress++;
		}
	}
}
