package UI;

import java.awt.*;
import javax.swing.*;

import ServerClient.ChessInf;
import ServerClient.Client;
import game.*;
import model.Color;

public class gameUI extends JPanel{
	private ChessGame game;
	private ChessPanel chessPanel;
	private StatusPanel statusPanel;
	private Client client;
	private ChessInf data;

	public gameUI(Client client) {
		this.client = client;
		buildGUI();
	}
	public void buildGUI() {
		game = new ChessGame();
		setLayout(new BorderLayout());
		chessPanel = new ChessPanel(this);
		statusPanel = new StatusPanel(this);
		add(chessPanel, BorderLayout.CENTER);
		add(statusPanel, BorderLayout.EAST);
		refresh();
	}
	public ChessGame getGame() {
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
		game = new ChessGame();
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
	
}
