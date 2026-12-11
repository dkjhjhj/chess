package game.draw;

import game.model.piece.Piece;

public class DrawEvent {
	private boolean isCapture;

	public boolean isCapture() {
		return isCapture;
	}

	public void setCapture(Piece capturedPiece) {
		this.isCapture = (capturedPiece != null);
	}
}