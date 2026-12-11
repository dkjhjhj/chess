package ServerClient;

import java.io.Serializable;

import UI.room.GhestRoom;
import game.model.Position;
import game.model.piece.Piece;

public class ChessInf implements Serializable{
	private Position from;
	private Position to;
	private String id;
	private String code;
	private GhestRoom ghestroom;
	public ChessInf(Position from, Position to, String id, String code) {
		this.id = id;
		this.code=code;
		this.from = from;
		this.to = to;
		//this.ghestroom=ghestroom;
	}
	public void setGhestRoom(GhestRoom ghestroom) {
		this.ghestroom = ghestroom;
	}
	public String getId() {
		return id;
	}
	public String getCode() {
		return code;
	}
	public Position getFrom() {
		return from;
	}
	public Position getTo() {
		return to;
	}
	public GhestRoom getGhestRoom() {
		return ghestroom;
	}
	
}