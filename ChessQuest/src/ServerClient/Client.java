package ServerClient;


import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.text.JTextComponent;

import UI.gameUI;
import UI.room.GhestRoom;
import UI.room.RoomUI;
import UI.start.*;

import java.io.*;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.ArrayList;

//2271103 박성민
public class Client {
	private JFrame frame;
	private JButton b_connect;
	private JButton b_disconnect;
	private JButton b_send;
	private JButton b_exit;
	private String serverAddress;
	private int serverPort;
	private Socket socket;
	private ObjectOutputStream out;
	private ObjectInputStream in;
	private Thread receiveThread;
	private gameUI ui;
	private GhestRoom ghestroom = null;
	private String id, code;
	
	
	public Client(String serverAddress, int serverPort) {
		this.serverAddress = serverAddress;
		this.serverPort = serverPort;
		
		frame = new JFrame("기본 화면");
		frame.add(new UI.start.StartUI(this));
		frame.setSize(700,600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		
	}
	public void setFrame(JPanel panel) {
		frame.getContentPane().removeAll();
		frame.add(panel);
		frame.revalidate();
		frame.repaint();
	}
	public JFrame getFrame() {
		return frame;
	}
	public gameUI getGameUI() {
		return ui;
	}
	public GhestRoom getGhestRoom() {
		return ghestroom;
	}
	public String getid() {
		return id;
	}
	public String getCode() {
		return code;
	}
	public void connectToServer() {
		try {
			ui = new gameUI(Client.this);
			setFrame(new RoomUI(Client.this));
			socket = new Socket(serverAddress, serverPort);
			out = new ObjectOutputStream(new DataOutputStream(socket.getOutputStream()));
			receiveThread = new Thread(new Runnable() {
				@Override
				public void run() {
					while(receiveThread == Thread.currentThread()) {
						receiveMessage();
					}
				}		
			});
			receiveThread.start();
		} catch (IOException e){
			System.err.println("클라이언트 접속 오류> " + e.getMessage());
			System.exit(0);
		}
	}
	public void disconnect() {
		try {
			receiveThread = null;
			socket.close();
		} catch (IOException e){
			System.err.println("클라이언트 닫기 오류> " + e.getMessage());
			System.exit(-1);
		}
	}

	public void sendMessage(ChessInf data) {
		try {
			ChessInf chessInf = data;
			if(id==null) {
				id=data.getId();
				code=data.getCode();
				//ghestroom=data.getGhestRoom();
			}
			out.writeObject(chessInf);
			out.flush();
		} catch (IOException e){
			System.err.println("클라이언트 쓰기 오류> " + e.getMessage());
			return;
		} catch (NumberFormatException e){
			System.err.println("클라이언트 정수 오류> " + e.getMessage());
			return;
		}
	}
	private void receiveMessage() {
		try {
			in = new ObjectInputStream(socket.getInputStream());
			ChessInf data;
			while ((data = (ChessInf) in.readObject()) != null) {
				//System.out.println(chessInf.getFrom() + " "+ chessInf.getTo().getCol());
				if(data.getFrom() == null) {
					ghestroom = new GhestRoom(this);
					setFrame(ghestroom);
					ghestroom.setData(data);
					ghestroom.printDisplay(data.getId());
				}
				else {
					ui.getGame().handleRemoteMove(data);
					ui.refresh();
				}
			}

		} catch (IOException e){
			
		}catch (ClassNotFoundException e) {
		    System.out.println("클래스 찾기 오류> ." + e.getMessage());
		}
	}

	public static void main(String[] args) {
		String serverAddress = "127.0.0.2";
		int serverPort = 7777;
		Client a = new Client(serverAddress, serverPort);
	}
}