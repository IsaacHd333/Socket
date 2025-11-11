/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package socket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 *
 * @author Acer
 */
public class DataClient {
    public static void main(String[] args) {
        try{
        Socket sock = new Socket("10.10.16.130", 6013);
        
        InputStream in = sock.getInputStream();
        
        BufferedReader bin = new BufferedReader
                (new InputStreamReader(in));
            
        String Line;
        while( (Line = bin.readLine()) != null)
            System.out.println(Line);
            
        sock.close();
    } catch (IOException ex) {
        System.err.println(ex);
    }
    }
}
