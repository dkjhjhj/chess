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
	private String status;
	public ChessInf(Color color, Position from, Position to, String id, String code, String roomname, 
			Vector<String> ids, String status) {
		this.id = id;
		this.code=code;
		this.from = from;
		this.to = to;
		this.roomname=roomname;
		this.ids = ids;
		this.myColor=color;
		this.status=status;
	}
	public ChessInf(Piece piece, Position to, String code, String status) {
		this.piece=piece;
		this.code=code;
		this.to=to;
		this.status=status;
	}

	public ChessInf(String id, String code) {
		this.id = id;
		this.code=code;
		//this.status=status;
	}
	public ChessInf(Color color, List<Quest> quests, String code, boolean b, String status) {
		this.quests=quests;
		this.code=code;
		this.myColor=color;
		this.b=b;
		this.status=status;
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
	public String getStatus() {
		return status;
	}
}