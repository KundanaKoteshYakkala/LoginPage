package server;
import java.net.*;
import java.io.*;
import java.util.Map;
import java.util.HashMap;
import databaseConnection.Database;

class Clients {
	static int counter = 1;
	static Map<String, User> usersMap = new HashMap<>();
	Socket socket;
	BufferedReader in;
	PrintStream out;
	HTTP http;
	Clients(Socket socket) throws IOException{
		this.socket = socket;
		in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		out = new PrintStream(socket.getOutputStream());
		
		http = new HTTP();
		http.readRequest(in);
		client();
	}
	
	public void client() throws IOException{
		String request = http.getRequest();
		System.out.println(request);
		if(request.equals("/")) {
			String indexHTML = readFile("Frontend/index.html");
			http.sendResponse(out, null, "text/html", indexHTML.length(), "close", indexHTML);
//			out.println("HTTP/1.1 200 OK");
//			out.println("Content-type: text/html");
//			out.println("Content-Length: " + indexHTML.length());
//			out.println("Connection: close");
//			out.println("");
//			out.println(indexHTML);
			
			System.out.println("index.html sent");
		}
		
		else if(request.equals("/style.css")) {
			String styleCSS = readFile("Frontend/style.css");
			http.sendResponse(out, null, "text/css", styleCSS.length(), "close", styleCSS);
//			out.println("HTTP/1.1 200 OK");
//			out.println("Content-type: text/css");
//			out.println("Content-Length: " + styleCSS.length());
//			out.println("Connection: close");
//			out.println("");
//			out.println(styleCSS);
		}
		else if(request.equals("/register.html?")) {
			String registerHTML = readFile("Frontend/register.html");
			http.sendResponse(out, null, "text/html", registerHTML.length(), "close", registerHTML);
//			out.println("HTTP/1.1 200 OK");
//			out.println("Content-type: text/html");
//			out.println("Content-Length: " + registerHTML.length());
//			out.println("Connection: close");
//			out.println("");
//			out.println(registerHTML);
		}
		else if(request.equals("/register.css")) {
			String registerCSS = readFile("Frontend/register.css");
			http.sendResponse(out, null, "text/css", registerCSS.length(), "close", registerCSS);
//			out.println("HTTP/1.1 200 OK");
//			out.println("Content-type: text/css");
//			out.println("Content-Length: " + registerCSS.length());
//			out.println("Connection: close");
//			out.println("");
//			out.println(registerCSS);
		}
		else if(request.equals("/login.html?")) {
			String loginHTML = readFile("Frontend/login.html");
			http.sendResponse(out, null, "text/html", loginHTML.length(), "close", loginHTML);
//			out.println("HTTP/1.1 200 OK");
//			out.println("Content-type: text/html");
//			out.println("Content-Length: " + loginHTML.length());
//			out.println("Connection: close");
//			out.println("");
//			out.println(loginHTML);
		}
		else if(request.equals("/login.css")) {
			String loginCSS = readFile("Frontend/login.css");
			http.sendResponse(out, null, "text/css", loginCSS.length(), "close", loginCSS);
//			out.println("HTTP/1.1 200 OK");
//			out.println("Content-type: text/css");
//			out.println("Content-Length: " + loginCSS.length());
//			out.println("Connection: close");
//			out.println("");
//			out.println(loginCSS);
		}
		else if(request.equals("/userData")) {
			String data = http.getData();
			System.out.println(data);
			Database.sendRegisterData(data);
		}
		else if(request.equals("/verifyLoginCreds")) {
			String data = http.getData();
			System.out.println(data);
			User validUser = Database.verifyLoginCreds(data);
			if(validUser != null) {
				System.out.println("Login success");
				String sessionID = "user" + counter++;
				usersMap.put(sessionID, validUser);
				System.out.println(usersMap);
				
				String profileHTML = readFile("Frontend/profileFiles/profile.html");
				http.sendResponse(out, sessionID, "text/html", profileHTML.length(), "close", profileHTML);
//				out.println("HTTP/1.1 200 OK");
//				out.println("Set-Cookie: JSESSIONID=" + sessionID + ";HttpOnly; Path=/; SameSite=Lax");
//				out.println("Content-type: text/html");
//				out.println("Content-Lenfgth: " + profileHTML.length());
//				out.println("Connection: close");
//				out.println("");
//				out.println(profileHTML);
			}
			else System.out.println("Login failed");
		}
		else if(request.equals("/profile.css")) {
			String profileCSS = readFile("Frontend/profileFiles/profile.css");
			http.sendResponse(out, null, "text/css", profileCSS.length(), "close", profileCSS);
//			out.println("HTTP/1.1 200 OK");
//			out.println("Content-type: text/css");
//			out.println("Content-Length: " + profileCSS.length());
//			out.println("Connection: close");
//			out.println("");
//			out.println(profileCSS);
		}
		else if(request.equals("/profile.js")) {
			String profileJS = readFile("Frontend/profileFiles/profile.js");
			http.sendResponse(out, null, "text/javascript", profileJS.length(), "close", profileJS);
//			out.println("HTTP/1.1 200 OK");
//			out.println("Content-type: text/javascript");
//			out.println("Content-Length: " + profileJS.length());
//			out.println("Connection: close");
//			out.println("");
//			out.println(profileJS);
		}
		else if(request.equals("/wantUserData")) {
			System.out.println(usersMap);
			System.out.println(http.sessionID);
			User user = usersMap.get(http.sessionID);
			String data = "{"
					+ "\n\"name\": " + "\"" + user.name + "\""
					+ ",\n\"phone\": " + "\"" + user.phone + "\""
					+ ",\n\"gmail\": " + "\"" + user.gmail + "\""
					+ ",\n\"userID\": " + "\"" + user.userID + "\""
					+ "\n}";
			http.sendResponse(out, null, "application/json", data.length(), "close", data);
//			out.println("HTTP/1.1 200 OK");
//			out.println("Content-type: application/json");
//			out.println("Content-Length: " + data.length());
//			out.println("Connection: close");
//			out.println("");
//			out.println(data);
		}
		else {
			out.println("HTTP/1.1 404 Not Found");
			out.println("Content-Length: 0");
			out.println("Connection: close");
			out.println("");
		}
		
	}
	
	String readFile(String filePath) {
		String content = new String();
		try(BufferedReader fin = new BufferedReader(new FileReader(filePath))){
			String line = new String();
			while((line = fin.readLine()) != null) content += line + "\n";
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		return content;
	}
	
	
}
