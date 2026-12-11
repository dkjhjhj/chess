package ServerClient;

import java.io.Serializable;
import java.util.Vector;

import UI.room.GhestRoom;
import game.model.Position;
import game.model.piece.Piece;

public class ChessInf implements Serializable{
	private Position from;
	private Position to;
	private String id;
	private String code;
	private String roomname;
	private Vector<String> ids;
	public ChessInf(Position from, Position to, String id, String code, String roomname, Vector<String> ids) {
		this.id = id;
		this.code=code;
		this.from = from;
		this.to = to;
		this.roomname=roomname;
		this.ids = ids;
	}

	public String getId() {
		return id;
	}
	public String getCode() {
		return code;
	}
	public String getRoomname() {
		return roomname;
	}
	public Position getFrom() {
		return from;
	}
	public Position getTo() {
		return to;
	}
	public void setRoomname(String roomname) {
		this.roomname=roomname;
	}
	public void setIds(Vector<String> ids) {
		this.ids = ids;
	}
	public Vector<String> getIds(){
		return ids;
	}
	
}