package ServerClient;

import java.io.Serializable;
import java.util.List;
import java.util.Vector;

import game.model.Position;
import game.model.piece.Piece;
import game.quest.Quest;
import game.manager.GameManager;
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
	private List<Quest> quests;
	private boolean b = false;
	public ChessInf(Color color, Position from, Position to, String id, String code, String roomname, 
			Vector<String> ids) {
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

	public ChessInf(String id, String code) {
		this.id = id;
		this.code=code;
	}
	public ChessInf(Color color, List<Quest> quests, String code, boolean b) {
		this.quests=quests;
		this.code=code;
		this.myColor=color;
		this.b=b;
	}
	public boolean getBool() {
		return b;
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
	public void setQuests(List<Quest> quests) {
		this.quests=quests;
	}
	public List<Quest> getQuests(){
		return quests;
	}
}