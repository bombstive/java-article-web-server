package ir.ac.ut.ece.ie.dynamiccontentserver;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.StringTokenizer;
import java.util.HashMap;         
import java.util.Map;             


public class DynamicContentServer {

    public void start() throws IOException {
        ServerSocket serverSocket = new ServerSocket(9092);
        Socket socket;

        while ((socket = serverSocket.accept()) != null) {

            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String readLine = reader.readLine();

            if (readLine == null)
                continue;

            String pageName = getPageName(readLine);

            if (pageName == null || pageName.equals(""))
                pageName = "HomePage";
            Map<String, String[]> params = getParameters(readLine);  
            RequestContext.setParameters(params);                   


            try {
                Class<?> c = Class.forName("ir.ac.ut.ece.ie.dynamiccontentserver." + pageName);
                Object page = c.getDeclaredConstructor().newInstance();
                Method method = c.getMethod("pageBody");
                byte[] data = (byte[]) method.invoke(page);

                String header =
                    "HTTP/1.1 200 OK\r\nContent-Type: text/html\r\nContent-Length: "
                    + data.length
                    + "\r\n\r\n";

                socket.getOutputStream().write(header.getBytes());
                socket.getOutputStream().write(data);

            } catch (FileNotFoundException |
                     ClassNotFoundException | InstantiationException |
                     IllegalAccessException | IllegalArgumentException |
                     InvocationTargetException | NoSuchMethodException |
                     SecurityException e) {

                String header = "HTTP1.1 404 Page Not Found\r\n\r\n";
                socket.getOutputStream().write(header.getBytes());
            }

            socket.getOutputStream().flush();
            socket.close();
            RequestContext.clear(); 
        }

        serverSocket.close();
    }


    private String getPageName(String readLine) {
        StringTokenizer tokenizer = new StringTokenizer(readLine, " ");
        tokenizer.nextToken();
        String fileName = tokenizer.nextToken().substring(1);

        int qIndex = fileName.indexOf("?");
        if (qIndex != -1) {
            fileName = fileName.substring(0, qIndex);
        }

        return fileName;
    }


    private Map<String, String[]> getParameters(String readLine) {

        Map<String, String[]> params = new HashMap<>();

        int qIndex = readLine.indexOf("?");
        if (qIndex == -1)
            return params;

        String query = readLine.substring(qIndex + 1);

        int spaceIndex = query.indexOf(" ");
        if (spaceIndex != -1)
            query = query.substring(0, spaceIndex);

        String[] pairs = query.split("&");

        for (String pair : pairs) {
            if (!pair.contains("="))
                continue;

            String[] kv = pair.split("=");

            String key = kv[0];
            String value = kv.length > 1 ? kv[1] : "";

            value = value.replace("+", " ");

            if (!params.containsKey(key)) {
                params.put(key, new String[]{value});
            } else {
                String[] old = params.get(key);
                String[] newArr = new String[old.length + 1];

                System.arraycopy(old, 0, newArr, 0, old.length);
                newArr[old.length] = value;

                params.put(key, newArr);
            }
        }

        return params;
    }


    public static void main(String[] args) throws IOException {
        DynamicContentServer dcs = new DynamicContentServer();
        dcs.start();
    }
}
