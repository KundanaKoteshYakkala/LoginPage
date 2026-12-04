package server;
import java.io.*;

public class HTTP {
	String method;
	String request;
	String connection;
	int contentLength = 0;
	String data = new String();
	String sessionID;
	
	void readRequest(BufferedReader in) {
		try {
			String line = new String();
			int lineNo = 0;
			while(!(line = in.readLine()).equals("")) {
				System.out.println(line);
				++lineNo;
				String[] words = line.split(" ");
				if(lineNo == 1) {
					method = words[0];
					request = words[1];
				}
				
				if(words[0].equals("Connection:")) connection = words[1];
				
				if(words[0].equals("Content-Length:")) contentLength = Integer.parseInt(words[1]);
				
				if(words[0].equals("Cookie:")) {
//					sessionID = words[3].split("=")[1];
//					System.out.println(sessionID);
//					sessionID = sessionID.substring(0, sessionID.length()-1);
					
					for(String word: words) {
						if(word.split("=")[0].equals("JSESSIONID")) {
							sessionID = word.split("=")[0];
							break;
						}
					}
				}
			}
			
			if(contentLength != 0) setData(in);
//			System.out.println(method);
//			System.out.println(request);
//			System.out.println(connection);
//			System.out.println(contentLength);
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	void sendResponse(PrintStream out,String sessionID, String contentType, int contentLength, String connection, String data) {
		out.println("HTTP/1.1 200 OK");
		if(sessionID != null) out.println("Set-Cookie: JSESSIONID=" + sessionID + "; HttpOnly; Path=/; SameSite=Lax");
		out.println("Content-type: " + contentType);
		out.println("Content-Length: " + contentLength);
		out.println("Connection: " + connection);
		out.println();
		out.println(data);
		
		
	}
	
	void setData(BufferedReader in) throws IOException{
		for(int i=0; i<contentLength; i++) {
			data += (char)in.read();
		}
	}
	
	String getMethod() {
		return method;
	}
	
	String getRequest() {
		return request;
	}
	
	int getContentLength() {
		return contentLength;
	}
	
	String getData() {
		return data;
	}
}
