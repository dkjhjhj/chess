package ServerClient;

import ServerClient.Server.ClientHandler;

public class ClientInf {
	private ClientHandler user;
	private String code;
	private String roomname;
	
	public ClientInf(ClientHandler user, String code, String roomname) {
		this.user = user;
		this.code = code;
		this.roomname=roomname;
	}
	public void setRoomname(String roomname) {
		this.roomname = roomname;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public ClientHandler getUser() {
		return user;
	}
	public String getCode() {
		return code;
	}
	public String getRoomname() {
		return roomname;
	}
}