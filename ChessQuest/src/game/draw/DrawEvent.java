package game.draw;

import game.model.piece.Piece;

public class DrawEvent {
	private Piece piece;
	private boolean isCapture;

	public boolean isCapture() {
		return isCapture;
	}

	public Piece getPiece() {
		return piece;
	}

	public void setPiece(Piece piece) {
		this.piece = piece;
	}

	public void setCapture(Piece capturedPiece) {
		this.isCapture = (capturedPiece != null);
	}
}