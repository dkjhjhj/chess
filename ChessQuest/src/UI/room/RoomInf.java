package UI.room;

import java.io.Serializable;

import javax.swing.JTextField;


public class RoomInf implements Serializable{
	private JTextField l_user, l_roomname, l_code;
	
	public RoomInf(JTextField l_user, JTextField l_roomname, JTextField l_code) {
		this.l_user=l_user;
		this.l_roomname=l_roomname;
		this.l_code=l_code;
	}
	public String getUser() {
		return l_user.getText();
	}
	
	public String getRoom() {
		return l_roomname.getText();
	}
	
	public String getCode() {
		return l_code.getText();
	}
}