package quest.type;

import model.Color;
import model.piece.Piece;
import quest.Quest;
import quest.QuestEvent;

public class CapturedQuest extends Quest{
	public CapturedQuest(String title, String description, int target, Color color,
			Class<? extends Piece> pieceType) {
		super(title, description, target, color, pieceType);
	}
	
	@Override
	public void update(QuestEvent event) {
		Piece piece = event.getPiece();
		
		if(piece.getClass() != pieceType) {
			return;
		}
		
		if(event.getCapturedPiece() == null) {
			return;
		}
		
		progress++;
	}
	
	@Override
	public void undoUpdate(QuestEvent event) {
		Piece piece = event.getPiece();
		
		if(piece.getClass() != pieceType) {
			return;
		}
		
		if(event.getCapturedPiece() == null) {
			return;
		}
		
		progress--;
	}
}