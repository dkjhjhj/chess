package UI;

import java.awt.*;
import java.util.List;

import javax.swing.*;

import ServerClient.ChessInf;
import ServerClient.Client;
import UI.room.GhestRoom;
import game.*;
import game.model.Color;
import game.quest.Quest;
import game.manager.GameManager;

public class gameUI extends JPanel{
	private GameManager game;
	private ChessPanel chessPanel;
	private StatusPanel statusPanel;
	private Client client;
	private ChessInf data;
	private List<Quest> quests;

	public gameUI(Client client) {
		this.client = client;
		buildGUI();
	}
	public void buildGUI() {
		game = new GameManager();
		setLayout(new BorderLayout());
		chessPanel = new ChessPanel(this);
		statusPanel = new StatusPanel(this);
		add(chessPanel, BorderLayout.CENTER);
		add(statusPanel, BorderLayout.EAST);
		refresh();
	}
	public void setGameManager(GameManager game) {
		this.game=game;
	}
	public GameManager getGame() {
		return game;
	}
	public void refresh() {
		chessPanel.refresh();
		statusPanel.updateStatus();
	}
	public void undo() {
		game.undoTurn();
		chessPanel.clearSelection();
		refresh();
	}
	public void reset() {
		game = new GameManager();
		chessPanel.clearSelection();
		refresh();
	}
	public void setData(ChessInf data) {
		 this.data=data;
	}
	public ChessInf getData() {
		return data;
	}
	public Client getClient() {
		return client;
	}
	public Color getMyColor() {
		return client.getMyColor();
	}
	public String getCode() {
		return client.getCode();
	}
	public void setQuests(List<Quest> quests, Color color) {
		this.quests=quests;
		game.setQuests(quests, color);
		System.out.println("10" + client.getMyColor());
		refresh();
	}
	public List<Quest> getQuests(){
		return quests;
	}
}
