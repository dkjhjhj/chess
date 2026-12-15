package ServerClient;


import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.text.JTextComponent;

import UI.GameSet;
import UI.PromotionUI;
import UI.StatusPanel;
import UI.gameUI;
import UI.room.GhestRoom;
import UI.room.RoomUI;
import UI.start.*;
import game.model.piece.Pawn;
import game.model.piece.PieceType;

import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.ArrayList;
import game.model.Color;

//2271103 박성민
public class Client {
	private JFrame frame;
	private String serverAddress;
	private int serverPort;
	private Socket socket;
	private ObjectOutputStream out;
	private ObjectInputStream in;
	private Thread receiveThread;
	private gameUI ui;
	private GhestRoom ghestroom;
	private int count = 0;
	private Color myColor;
	private String code;
	
	public Client() {
//		try {//외부도움 - 파일읽기를 소켓없이 읽는방법
//			BufferedReader filein = new BufferedReader(new InputStreamReader(new FileInputStream("server.txt"),"UTF-8"));
//			String line;
//				try {
//					line = filein.readLine();
//					serverAddress = line;
//					line = filein.readLine();
//					serverPort = Integer.parseInt(line);
//				} catch (IOException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//		} catch (UnsupportedEncodingException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (FileNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		serverAddress = "0.0.0.0";
		serverPort=7777;
		frame = new JFrame("기본 화면");
		frame.add(new UI.start.StartUI(this));
		frame.setSize(800,600);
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
	public Color getMyColor() {
		return myColor;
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
			//서버 유저 백터 삭제 만들기
			sendMessage(new ChessInf(null,null));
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
			if(chessInf.getMyColor()!=null&&chessInf.getId()!=null&&chessInf.getCode()!=null) {
				if(chessInf.getRoomname()!=null) {
					ghestroom = new GhestRoom(this, 1);
				}
				else {
					ghestroom = new GhestRoom(this, 0);
				}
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
				if(data.getMyColor() != null) {
					if(count == 0) {
						setFrame(ghestroom);
						myColor=data.getMyColor();
						code=data.getCode();
						ghestroom.setDataInf(data);
						for(int i=0;i<data.getIds().size();i++) {
							ghestroom.printDisplay(data.getIds().get(i));
						}
						count++;
					}
					else if(count == 1){
						ghestroom.printDisplay(data.getId());
					}
					if(data.getId() == null){
						count = 2;
						if(data.getBool())
							ui.setQuests(data.getQuests(), data.getMyColor());
						setFrame(ui);
					}
				}
				else {
					if(data.getFrom() != null&&data.getTo() != null) {
						ui.getGame().handleRemoteMove(data);
						ui.refresh();
						if((data.getTo().getRow() == 0 || data.getTo().getRow() == 8)
								&&ui.getGame().getPiece(data.getTo())instanceof Pawn
								&&myColor == ui.getGame().getCurrentTurn()) {
							new PromotionUI(Client.this, data.getTo());
						}
					}
					else if(data.getPiece() != null){
						ui.getGame().setPiece(data.getTo(), data.getPiece());
						ui.getGame().finishTurn(); // 임시방편
						ui.refresh();
					}
					else {
						
					}
				}
			}
			
			
		} catch (IOException e){
			
		}catch (ClassNotFoundException e) {
		    System.out.println("클래스 찾기 오류> ." + e.getMessage());
		}
	}

	public static void main(String[] args) {
		String serverAddress = "0.0.0.0";
		int serverPort = 7777;
		Client a = new Client();
	}
}