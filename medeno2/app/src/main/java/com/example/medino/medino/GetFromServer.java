package com.example.medino.medino;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * Created by tobia on 13.07.2016.
 */
public class GetFromServer implements Runnable {
    String scripturlstring2="http://medieninformatik.esy.es/fbFilesEmpty/php2.php";
    Context ctx;
    File finishedFB, unfinishedFB, eventFB, messages, overviewFB;
    int updateID;



    public GetFromServer(Context ctx, File finishedFB, File unfinishedFB, File eventFB, File messages, File overviewFB) {
        this.finishedFB = finishedFB;
        this.unfinishedFB = unfinishedFB;
        this.eventFB = eventFB;
        this.messages = messages;
        this.overviewFB = overviewFB;
    }

    @Override
    public void run() {
        try {

            URL scripturl = new URL(scripturlstring2);
            HttpURLConnection connection = (HttpURLConnection) scripturl.openConnection();
            InputStream answerInputStream = connection.getInputStream();
            while(true) {
                for(int i = 0; i<100; i++) {
                    Log.d("Severk - Empfangen", "It anfang");

                    BufferedReader br = new BufferedReader(new InputStreamReader(answerInputStream));
                    String s = new String();
                    String currentLine = new String();
                    while ((currentLine = br.readLine()) != null) {
                        Log.d("Severk - Empfangen", "while");

                        s = s + currentLine;
                    }

                    if (s.length() > 0) {
                        Log.d("Severk - Empfangen", "String empfangen");


                        int kindOfData = 0;
                        String dataType = s.substring(1, 2);

                        if (dataType.equals("M"))
                            kindOfData = 1;

                        if (dataType.equals("E"))
                            kindOfData = 2;

                        if (dataType.equals("R"))
                            kindOfData = 3;

                        if (kindOfData == 0) {
                            //Toast.makeText(ctx, "GETFROMSERVER: kind of data wurde nicht erkannt", Toast.LENGTH_SHORT).show();
                        } else {
                            //Toast.makeText(ctx, "GETFROMSERVER: kind of data wurde erkannt, sehr gut !", Toast.LENGTH_SHORT).show();
                        }

                        DateFormat dfmt = new SimpleDateFormat("yy.MM.dd_HH.mm.ss");
                        Date today = Calendar.getInstance().getTime();
                        String fileName = dfmt.format(today);

                        if (kindOfData == 1) {

                            fileName += ".txt";
                            File m = new File(messages, fileName);
                            m.createNewFile();
                            FileWriter fw = new FileWriter(m);
                            fw.write(s);
                            fw.close();
                        } else if (kindOfData == 2) {

                            ;
                            File[] fileArray = eventFB.listFiles();
                            if (fileArray.length > 0) {
                                fileArray[0].delete();
                            }

                            fileName += ".txt";
                            File m = new File(eventFB, fileName);
                            m.createNewFile();
                            FileWriter fw = new FileWriter(m);
                            fw.write(s);
                            fw.close();
                           // Toast.makeText(ctx, "Neuer EventFragebogen", Toast.LENGTH_SHORT).show();
                        } else if (kindOfData == 3) {
                            fileName = getTime() + "{ }" + "Zusätzlicher Fragebogen" + ".txt";
                            File w = new File(unfinishedFB, fileName);
                            w.createNewFile();
                            FileWriter fw = new FileWriter(w);
                            fw.write(s);
                            fw.close();
                        }


                        Log.d("Serverkommunikation","File empfangen");
                    }
                }Thread.sleep(60000);

            }

        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        SharedPreferences updateIdSp = ctx.getSharedPreferences("update",0);
                    updateID = updateIdSp.getInt("id",1);
                    updateID++;
                    SharedPreferences.Editor editor = updateIdSp.edit();
                    editor.putInt("id", updateID);
                    editor.commit();


    }
    private String getTime() {
        DateFormat dfmt = new SimpleDateFormat( "yy.MM.dd_HH.mm.ss" );
        Date today = Calendar.getInstance().getTime();
        String time = dfmt.format(today);
        return time;

    }
}
