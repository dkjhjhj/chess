package ServerClient;


import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import UI.room.GhestRoom;

import java.lang.Thread;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Vector;

//2271103 박성민
public class Server {
	private JFrame frame;
	private JTextArea t_display;
	private JButton b_connect, b_disconnect;
	private JButton b_exit;
	private int port;
	private ServerSocket serverSocket;
	private Thread acceptThread = null;
	private Vector<ClientHandler> users = new Vector<>();
	private Vector<String> ids = new Vector<>();;
	private Vector<ClientInf> clientinf = new Vector<>();
	
	public Server() {
		try {//외부도움 - 파일읽기를 소켓없이 읽는방법
			BufferedReader filein = new BufferedReader(new InputStreamReader(new FileInputStream("server.txt"),"UTF-8"));
			String line;
				try {
					line = filein.readLine();
					line = filein.readLine();
					port = Integer.parseInt(line);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		frame = new JFrame("Multi Chat Server");
		buildGUI();
		frame.setSize(500,500);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
	private void buildGUI() {
		frame.add(creatDisplayPanel(),BorderLayout.CENTER);
		JPanel P_input = new JPanel(new BorderLayout());
		P_input.add(creatControlPanel(),BorderLayout.SOUTH);
		frame.add(P_input,BorderLayout.SOUTH);
	}
	private JPanel creatDisplayPanel() {
		t_display = new JTextArea("");
		t_display.setEditable(false);
		JPanel P_Display = new JPanel(new BorderLayout());
		P_Display.add(t_display);
		return P_Display;
	}
	private JPanel creatControlPanel() {
		b_connect = new JButton("서버 시작");
		b_connect.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				b_disconnect.setEnabled(true);
				b_connect.setEnabled(false);
				b_exit.setEnabled(false);
				acceptThread = new Thread(new Runnable() {

					@Override
					public void run() {
						startServer();
					}
				});
				acceptThread.start();
			}
		});
		b_disconnect = new JButton("서버 종료");
		b_disconnect.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				b_disconnect.setEnabled(false);
				b_connect.setEnabled(true);
				b_exit.setEnabled(true);
				disconnect();
			}
		});
		b_exit = new JButton("종료");
		b_exit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
			
		});
		JPanel ControlPanel = new JPanel(new GridLayout(1,0));
		ControlPanel.add(b_connect);
		ControlPanel.add(b_disconnect);
		ControlPanel.add(b_exit);
		b_disconnect.setEnabled(false);
		return ControlPanel;
	}
	
	
	private void startServer() {
		Socket clientSocket = null;
		try {
			serverSocket = new ServerSocket(port);
			printDisplay("서버가 시작되었습니다.");

			while (acceptThread == Thread.currentThread()) {
				clientSocket = serverSocket.accept();
				printDisplay("클라이언트가 연결되었습니다.");
				ClientHandler cHandler = new ClientHandler(clientSocket);
				users.add(cHandler);
				cHandler.start();
			}
		}catch (SocketException e){
			printDisplay("서버 소켓 종료");
		}
		catch (IOException e){
			printDisplay("서버 오류> " + e.getMessage());
			System.err.println("서버 오류> " + e.getMessage());
			System.exit(-1);
		}
		finally {
			try {
				if(clientSocket != null) clientSocket.close();
			} catch (IOException e){
				printDisplay("서버 닫기 오류> " + e.getMessage());
				System.err.println("서버 닫기 오류> " + e.getMessage());
				System.exit(-1);
			}
		}
	}
	private void disconnect() {
		try {
			acceptThread = null;
			serverSocket.close();
		} catch (IOException e){
			System.err.println("클라이언트 닫기 오류> " + e.getMessage());
			System.exit(-1);
		}
	}
	private void printDisplay(String msg) {
		t_display.append(msg + "\n");
		t_display.setCaretPosition(t_display.getDocument().getLength());
	}
	
	
	public class ClientHandler extends Thread{
		private Socket clientSocket;
		private String uid;
		private ObjectOutputStream out;
		private ObjectInputStream in;
		//private ChessInf chessInf;
		
		public ClientHandler(Socket clientSocket) {
			this.clientSocket = clientSocket;
		}
		
		
		private void receiveMessages(Socket cs) {
			try {
				out = new ObjectOutputStream(new DataOutputStream(cs.getOutputStream()));
				in = new ObjectInputStream(cs.getInputStream());
				ChessInf chessInf;
				while ((chessInf = (ChessInf) in.readObject()) != null) {
					//ids = new Vector<>();
					broadcasting(chessInf);
				}
				
				
			} catch (IOException e){
				//printDisplay("서버 읽기 오류> " + e.getMessage());
				users.remove(this);
				printDisplay("클라이언트가 연결을 종료했습니다.");
			}catch (ClassNotFoundException e) {
			    System.out.println("클래스 찾기 오류> ." + e.getMessage());
			}
			finally {
				try {
					cs.close();
				} catch (IOException e){
					printDisplay("서버 닫기 오류> " + e.getMessage());
					System.err.println("서버 닫기 오류> " + e.getMessage());
					System.exit(-1);
				}
			}
		}

		
		private void sendMessage(ChessInf data) {
			
			try {
				ChessInf chessInf = data;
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
		private void broadcasting(ChessInf data) {
			uid=data.getId();
			
			if(data.getStatus().equals("기물이동")) {
				for(int i=0;i<clientinf.size();i++) {
					if(clientinf.get(i).getCode().equals(data.getCode())) {
						printDisplay("(" + data.getFrom().getRow() + ", " + data.getFrom().getCol()+") "
								+ "-> ("+ data.getTo().getRow() + ", " + data.getTo().getCol()+")");
						users.get(i).sendMessage(data);
					}
				}
			}
			else if(data.getStatus().equals("방생성")){
				if(data.getId() != null) {
					clientinf.add(new ClientInf(this ,data.getCode(), data.getRoomname()));
				}
				for(int i=0;i<clientinf.size();i++) {
					for(int j=0;j<clientinf.size();j++) {
						if(clientinf.get(j).getRoomname()==null&&
								clientinf.get(i).getCode().equals(clientinf.get(j).getCode())) {
							clientinf.get(j).setRoomname(clientinf.get(i).getRoomname());
						}
					}
					if(clientinf.get(i).getCode().equals(data.getCode())) {
						ids.add(clientinf.get(i).getUser().uid);
						data.setRoomname(clientinf.get(i).getRoomname());
						data.setIds(ids);
						clientinf.get(i).getUser().sendMessage(data);
					}
					if(data.getId() == null) {
						if(clientinf.get(i).getCode().equals(data.getCode())) {
							clientinf.get(i).getUser().sendMessage(data);
						}
					}
				}
				ids.removeAllElements();
			}
			else if(data.getStatus().equals("게임시작")||data.getStatus().equals("기물갱신")||data.getStatus().equals("퀘스트갱신")){
				for(int i=0;i<clientinf.size();i++) {
					if(clientinf.get(i).getCode().equals(data.getCode())) {
						clientinf.get(i).getUser().sendMessage(data);
					}
				}
			}
			else if(data.getStatus().equals("방나가기")) {
				for(int i=0;i<clientinf.size();i++) {
					if(clientinf.get(i).getUser() == this) {
						clientinf.remove(i);
						break;
					}
				}
				for(int i=0;i<clientinf.size();i++) {
					if(clientinf.get(i).getCode().equals(data.getCode())) {
						clientinf.get(i).getUser().sendMessage(data);
					}
				}
			}
		}
		
		@Override
		public void run() {
			receiveMessages(clientSocket);
		}
	}
	
	public static void main(String[] args) {
		int serverPort = 7777;
		Server a = new Server();
	}
}