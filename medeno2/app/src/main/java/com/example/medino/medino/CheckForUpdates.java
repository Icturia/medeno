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
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * Created by tobia on 13.07.2016.
 * Läuft im Hintergrund und zieht Updates, wenn auf dem Server neue Dateien liegen
 */
public class CheckForUpdates implements Runnable{
    int updateID;
    Context ctx;
    String scripturlstring2="http://mprosose16.esy.es/fbFilesEmpty/php2.php";
    File finishedFB, unfinishedFB, eventFB, messages, overviewFB;

    public CheckForUpdates(Context ctx, File finishedFB, File unfinishedFB, File eventFB, File messages, File overviewFB) {
        this.ctx = ctx;
        this.finishedFB = finishedFB;
        this.unfinishedFB = unfinishedFB;
        this.eventFB = eventFB;
        this.messages = messages;
        this.overviewFB = overviewFB;
    }

    @Override
    public void run() {
        while(true){
            //for(int i = 0; i<100; i++) {
                SharedPreferences updateIdSp = ctx.getSharedPreferences("update", 0);
                updateID = updateIdSp.getInt("id", 1);
                SharedPreferences.Editor editor = updateIdSp.edit();
                boolean updated=false;
                //updateID = 1;
                String s = String.valueOf(updateID);

                try {
                    String intparam = "text2=" + URLEncoder.encode(s, "UTF-8");
                    URL scripturl = new URL(scripturlstring2);
                    HttpURLConnection connection = (HttpURLConnection) scripturl.openConnection();
                    connection.setDoOutput(true);
                    connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                    connection.setFixedLengthStreamingMode(intparam.getBytes().length);
                    OutputStreamWriter contentWriter = new OutputStreamWriter(connection.getOutputStream());
                    contentWriter.write(intparam);
                    contentWriter.flush();
                    contentWriter.close();
                    InputStream answerInputStream = connection.getInputStream();
                    String answer = getTextFromInputStream(answerInputStream);
                    if(answer.length()>0){
                        Log.d("SK", answer);

                    answer = answer.trim();
                    connection.disconnect();
                    int kindOfData = 0;
                    if(answer!=null) {
                        String dataType = answer.substring(1, 2);

                        if (dataType.equals("M"))
                            kindOfData = 1;

                        if (dataType.equals("E"))
                            kindOfData = 2;

                        if (dataType.equals("R"))
                            kindOfData = 3;

                        if (kindOfData == 0) {
                            //Toast.makeText(ctx, "Fehler", Toast.LENGTH_SHORT).show();
                        }
                        Log.d("Sk", "kindofData = " + kindOfData);
                        DateFormat dfmt = new SimpleDateFormat("yy.MM.dd_HH.mm.ss");
                        Date today = Calendar.getInstance().getTime();
                        String fileName = dfmt.format(today);
                        try {

                            if (kindOfData == 1) {

                                fileName += ".txt";
                                File m = new File(messages, fileName);
                                m.createNewFile();
                                FileWriter fw = new FileWriter(m);
                                fw.write(answer);
                                fw.close();
                                editor.putInt("id", updateID + 1);
                                editor.commit();
                                updated = true;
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
                                fw.write(answer);
                                fw.close();
                                editor.putInt("id", updateID + 1);
                                editor.commit();
                                updated = true;
                                // Toast.makeText(ctx, "Neuer EventFragebogen", Toast.LENGTH_SHORT).show();
                            } else if (kindOfData == 3) {
                                fileName = getTime() + "{ }" + "Zusätzlicher Fragebogen" + ".txt";
                                File w = new File(unfinishedFB, fileName);
                                w.createNewFile();
                                FileWriter fw = new FileWriter(w);
                                fw.write(answer);
                                fw.close();
                                editor.putInt("id", updateID + 1);
                                editor.commit();
                                updated = true;
                            }


                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }

        /*SharedPreferences updateIdSp = ctx.getSharedPreferences("update",0);
        updateID = updateIdSp.getInt("id",1);
        updateID++;
        SharedPreferences.Editor editor = updateIdSp.edit();
        editor.putInt("id", updateID);
        editor.commit();*/
                    }


                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                } catch (MalformedURLException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            //}
            try {
                if(!updated) {
                    Thread.sleep(60000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }
    public String getTextFromInputStream(InputStream is){
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        StringBuilder stringBuilder = new StringBuilder();

        String aktuelleZeile = new String();
        try {
            while ((aktuelleZeile = reader.readLine()) != null){
                stringBuilder.append(aktuelleZeile);
                stringBuilder.append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }


        return stringBuilder.toString().trim();
    }
    private String getTime() {
        DateFormat dfmt = new SimpleDateFormat( "yy.MM.dd_HH.mm.ss" );
        Date today = Calendar.getInstance().getTime();
        String time = dfmt.format(today);
        return time;

    }
}
