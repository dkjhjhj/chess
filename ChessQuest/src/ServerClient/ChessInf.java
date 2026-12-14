package ServerClient;

import java.io.Serializable;
import java.util.Vector;

import game.model.Position;
import game.model.piece.Piece;
import game.model.Color;
import UI.StatusPanel;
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
	private Color myColor;
	private Piece piece;
	private StatusPanel statusPanel;
	public ChessInf(Color color, Position from, Position to, String id, String code, String roomname, Vector<String> ids) {
		this.id = id;
		this.code=code;
		this.from = from;
		this.to = to;
		this.roomname=roomname;
		this.ids = ids;
		this.myColor=color;
	}
	public ChessInf(Piece piece, Position to, String code) {
		this.piece=piece;
		this.code=code;
		this.to=to;
	}
	public ChessInf(StatusPanel statusPanel) {
		this.statusPanel=statusPanel;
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
	public Color getMyColor(){
		return myColor;
	}
	public Piece getPiece() {
		return piece;
	}
	public StatusPanel getStatusPanel() {
		return statusPanel;
	}
	
}