package quest;

import model.Color;
import model.piece.Piece;

public abstract class Quest {
	protected String title;
	protected String description;
	protected Color color;
	protected Class<? extends Piece> pieceType;
	
	protected int target;
	protected int progress;
	
	public Quest(String title, String description, int target, Color color,
			Class<? extends Piece> pieceType) {
		this.title = title;
		this.description = description;
		this.target = target;
		this.progress = 0;
		this.color = color;
		this.pieceType = pieceType;
	}
	
	public abstract void update(QuestEvent event);
	
	public abstract void undoUpdate(QuestEvent event);
	
	public boolean isCompleted() {
		return target <= progress;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getDescription() {
		return description;
	}
	
	public int getTarget() {
		return target;
	}
	
	public int getProgress() {
		return progress;
	}
	
	public Color getColor() {
		return color;
	}
	
	public Class<? extends Piece> getPieceType() {
		return pieceType;
	}
	
	@Override
	public String toString() {
	    return String.format(
	        "[%s] %s\n설명: %s\n진행도: %d / %d\n상태: %s",
	        color,
	        title,
	        description,
	        progress,
	        target,
	        isCompleted() ? "완료" : "진행 중"
	    );
	}
}