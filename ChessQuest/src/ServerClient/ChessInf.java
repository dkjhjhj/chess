package ServerClient;

import java.io.Serializable;

import model.Position;
import model.piece.Piece;

public class ChessInf implements Serializable{
	Piece piece;
	Position from;
	Position to;
	String id;
	String code;
	//String id, String code, Position from, Position to
	public ChessInf(Position from, Position to) {
		//this.id = id;
		//this.code=code;
		this.from = from;
		this.to = to;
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
	
}