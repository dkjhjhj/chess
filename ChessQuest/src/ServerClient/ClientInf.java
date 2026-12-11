package ServerClient;

import ServerClient.Server.ClientHandler;

public class ClientInf {
	private ClientHandler user;
	private String code;
	
	public ClientInf(ClientHandler user, String code) {
		this.user = user;
		this.code = code;
	}
	public void setUser(ClientHandler user) {
		this.user = user;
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
}