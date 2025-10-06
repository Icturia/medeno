package com.example.medino.medino;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class Tab1 extends Fragment {

    ArrayList<String> Antwortbogen_List;
    ArrayList<String> AntwortenFromActivity;
    private String filepath = "MyFileStorage";
    public File  FinishedFB,UnfinishedFB,EventFB, Messages, OverviewFB, directory;

    File myInternalFile;
    String scripturlstring2;
    final String scripturlstring = "http://mprosose16.esy.es/fbFilesCompleted/php1.php";
    final int REQ_CODE_FRAGE_VON_STRING = 1;
    int anzahlFrageninBogen;
    File FileInFragebogen;
    Context ctx;
    int updateID;


    public Tab1() {
        // Required empty public constructor
    }
    /*public void setAnzahlFrageninBogen(int anzahlFrageninBogen) {
        this.anzahlFrageninBogen = anzahlFrageninBogen;
    }

    public int getAnzahlFrageninBogen() {
        return anzahlFrageninBogen;
    }*/

    public static Tab1 newInstance(int sectionNumber) {
        Tab1 fragment = new Tab1();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    ArrayList<File> filelist;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ctx = this.getContext();

        SharedPreferences updateIdSp = ctx.getSharedPreferences("update",0);
        updateID = updateIdSp.getInt("id",1);



        /**
         * Dieser Block stellt die Ordnerstruktur her!
         * Stand 08.07
         * Author: Tobias
         */
        ContextWrapper contextWrapper = new ContextWrapper(this.getContext());


        directory = contextWrapper.getDir(filepath, Context.MODE_PRIVATE);

        FinishedFB = new File(directory, "FinishedFB");
        if(!FinishedFB.exists()){
            FinishedFB.mkdirs();
        }
        UnfinishedFB = new File(directory, "UnfinishedFB");
        if(!UnfinishedFB.exists()){
            UnfinishedFB.mkdirs();
        }
        EventFB = new File(directory, "EventFB");
        if(!EventFB.exists()){
            EventFB.mkdirs();
        }

        Messages = new File(directory, "Messages");
        if(!Messages.exists()){
            Messages.mkdirs();
        }
        OverviewFB = new File(directory, "OverviewFB");
        if(!OverviewFB.exists()){
            OverviewFB.mkdirs();
        }

        /**
         * Ende der Ordnerstruktur
         */
        CheckForUpdates cfu = new CheckForUpdates(ctx,FinishedFB,UnfinishedFB,EventFB, Messages, OverviewFB);
        Thread t1 = new Thread(cfu);
        t1.start();
        GetFromServer gfs = new GetFromServer(ctx,FinishedFB,UnfinishedFB,EventFB, Messages, OverviewFB);
        Thread t2 = new Thread(gfs);
        //t2.start();
        DatenbankToFile();
        sendFinishedFB();


    }
    /**
     * Autor Nils
     *
     * Erstellung der Listview mit Fragebögen
     * @return Fragment mit der Liste für Fragebögen
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Context ctx = this.getContext();

        if(UnfinishedFB.listFiles()!=null) {
            filelist = new ArrayList<>(Arrays.asList(UnfinishedFB.listFiles()));
            Collections.sort(filelist);
            Collections.reverse(filelist);
            List<String> events = new ArrayList<>();
            for (int i = 0; i < filelist.size(); i++) {
                String s = filelist.get(i).getName();
                int a = s.indexOf("{");
                int b = s.indexOf("}");
                int c = s.indexOf(".txt");
                String time = getTimeDiffToNow(s.substring(0,16));
                String f = new String();
                String eng = "";
                String vor = "vor";
                if( s.substring(a + 1, b).equals("installiert")) {
                    f = getResources().getString(R.string.installiert);
                }
                if(Locale.getDefault().getLanguage().equals("en")){
                    eng = " ago";
                    vor ="";
                }
                String event = s.substring(b + 1, c) + "\n" + f + " "+ vor + " " + time + eng;
                events.add(i, event);
            }
            ArrayAdapter<String> eventsAdapter =
                    new ArrayAdapter<>(
                            getActivity(), // Die aktuelle Umgebung (diese Activity)
                            R.layout.item_listview, // ID der XML-Layout Datei
                            R.id.list_item_events_Textview, // ID des TextViews
                            events); // Beispieldaten in einer ArrayList

            View rootView = inflater.inflate(R.layout.fragment_tab1, container, false);

            ListView eventsListView = (ListView) rootView.findViewById(R.id.listView);
            eventsListView.setAdapter(eventsAdapter);
            eventsListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {

                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    File file = filelist.get(position);
                    walkThroughFB(file);
                }
            });
            return rootView;
        }

        return inflater.inflate(R.layout.fragment_tab1, container, false);

    }

    /**
     * Autor Tobias (adaptiert)
     * Berechnet die Zeit, die seit dem Input vergangen ist
     * @param time format yy.MM.dd_HH.mm.ss
     * @return Zeitdifferenz zu jetzt
     */
    private String getTimeDiffToNow(String time) {
        Context ctx = this.getContext();

        Date d1 = null;
        Date d2 = null;
        DateFormat dfmt = new SimpleDateFormat("yy.MM.dd_HH.mm.ss");
        try {
            d1 = dfmt.parse(time);
            d2 = Calendar.getInstance().getTime();

        } catch (ParseException e) {
            e.printStackTrace();
        }
        if (d2 != null && d1 != null) {
            long diff = d2.getTime() - d1.getTime();
            long diffSeconds = diff / 1000 % 60;
            long diffMinutes = diff / (60 * 1000) % 60;
            long diffHours = diff / (60 * 60 * 1000) % 24;
            long diffDays = diff / (24 * 60 * 60 * 1000);
            if (diffDays > 1) {
                String s = diffDays + " "+getResources().getString(R.string.Tage)+", " + diffHours + " "+  getResources().getString(R.string.Stunde)+", " + diffMinutes + " "+ getResources().getString(R.string.Minute);
                return s;
            } else if (diffDays == 1) {
                String s = diffDays + " "+getResources().getString(R.string.Tag)+", "  + diffHours + " "+ getResources().getString(R.string.Stunde)+", " + diffMinutes + " "+ getResources().getString(R.string.Minute);
                return s;
            } else if (diffDays == 0 && diffHours > 0) {
                String s = diffHours + " "+ getResources().getString(R.string.Stunde)+", " + diffMinutes + " "+  getResources().getString(R.string.Minute);
                return s;
            } else if(diffMinutes > 0){
                String s = diffMinutes + " "+getResources().getString(R.string.Minute);
                return s;
            }
            else {
                String s = diffSeconds + " "+getResources().getString(R.string.Sekunde);
                return s;
            }
        }

            Toast.makeText(ctx, getResources().getString(R.string.Fehler), Toast.LENGTH_LONG).show();
            return "";
    }

    /**
     * Author: Tobias
     * Falls noch nicht versendete ausgefüllte Fragebögen vorliegen, versuche diese zu versenden
     */
    private void sendFinishedFB() {
        Context ctx = this.getContext();
        File[] list = FinishedFB.listFiles();

        if(internetAvailable()&&list.length>0) {
            boolean versendetFb = false;
            for (File file : list) {
                sendFile(file);
                versendetFb = true;
            }
            if (versendetFb) {
                Toast.makeText(ctx, getResources().getString(R.string.AntwortbogenVersendet), Toast.LENGTH_SHORT).show();
            }
        }
    }

    public void setFileInFragebogen(File fileInFragebogen) {
        this.FileInFragebogen = fileInFragebogen;
    }

    public File getFileInFragebogen() {
        return FileInFragebogen;
    }


    /**
     * Autor: Tobias
     * Erstellt eine Kopie des Standardfragebogens mit spezifischer erster Zeile
     * @param firstLine <time><appname><action><username><vergangeneZeit>
     * @return Auszufüllender Fragebogen
     */

    /**
     * Autor Tobias
     * Startet die Befragung mit dem ausgewählten Fragebogen
     * @param file Fragebogen zur Befragung
     */
    private void walkThroughFB(File file){
        Context ctx = this.getContext();

        //int numberOfQuestions = sp.getInt("numberOfQuestion",0);


        String currentLine;
        Boolean letzteFrage = false;
        setFileInFragebogen(file);
        int aktuelleFrageIndex= 0;


        ArrayList<String> antworten_liste = new ArrayList<String>();
        try {
            BufferedReader buffRead = new BufferedReader(new FileReader(file));
            currentLine = buffRead.readLine().trim();
            Antwortbogen_List = new ArrayList<String>();
            AntwortenFromActivity = new ArrayList<String>();

            Antwortbogen_List.add(currentLine + "<"+getTimeDiffToNow(file.getName().substring(0,16))+">"+"\n");//ToDO: Add Pseudonym
            anzahlFrageninBogen = Integer.parseInt(String.valueOf(currentLine.charAt(4)));

            while((currentLine = buffRead.readLine())!=null){
                aktuelleFrageIndex++;
                if(aktuelleFrageIndex==anzahlFrageninBogen){
                    letzteFrage = true;
                }
                Antwortbogen_List.add(currentLine);
                SharedPreferences sp = ctx.getSharedPreferences("walkThroughFB"+String.valueOf(aktuelleFrageIndex), 0);
                SharedPreferences.Editor editor = sp.edit();
                Log.d("walkTFB", "AntwortbogenAdd" + currentLine);
                editor.putString("line", currentLine);
                editor.putBoolean("letzteFrage", letzteFrage);
                editor.commit();

            }


        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        /**
         * Ändert Reihenfolge der Befragung von FILO zu FIFO
         */
        for(int i = aktuelleFrageIndex; i>0; i--){
            SharedPreferences sp = ctx.getSharedPreferences("walkThroughFB"+String.valueOf(i), 0);
            if(sp.getString("line","").length()>3) {
                starteFrageVonString(sp.getString("line", ""), sp.getBoolean("letzteFrage", false));
            }
        }

    }

    /**
     * Autor Tobias
     *
     * Liest Frage und potentiell Antwortmöglichkeiten der aktuellen Zeile aus und startet Befragungs-Activity
     * @param currentLine Die Zeile, aus der Frage und Antworten ausgelesen werden soll
     * @param letzteFrage Gibt an, ob es die letzte Frage des Bogens ist
     */
    private void starteFrageVonString(String currentLine, Boolean letzteFrage) {
        Context ctx = this.getContext();
        Log.d("starteFragevonString",currentLine);
        String FrageTyp = String.valueOf(currentLine.charAt(1));
        /**
         * Dieser Block behandelt Fragen vom Typ SingleChoice
         */
        if(FrageTyp.equals("S")){
            String antwortMöglichkeiten = new String();
            String frage = new String();
            int currentChar = 5;
            int startSubstring = 5;
            while(currentLine.charAt(currentChar)!='>'&& currentChar<currentLine.length()){
                currentChar++;
            }
            frage = currentLine.substring(startSubstring,currentChar);

            while(currentChar<currentLine.length()-5){
                currentChar= currentChar+5;
                startSubstring=currentChar;

                while(currentLine.charAt(currentChar)!='>' && currentChar < currentLine.length()){
                    currentChar++;
                }
                antwortMöglichkeiten = antwortMöglichkeiten + currentLine.substring(startSubstring,currentChar)+"\n";
            }

            antwortMöglichkeiten = antwortMöglichkeiten.trim();
            frage = frage.trim();

            Intent i = new Intent(ctx, Fragen_Singlechoice.class);
            i.putExtra("Frage", frage);
            i.putExtra("Antworten", antwortMöglichkeiten);
            i.putExtra("letzteFrage", letzteFrage);
            startActivityForResult(i, REQ_CODE_FRAGE_VON_STRING);
        }
        /**
         * Ende des Blocks
         */

        /**
         * Dieser Block behandelt Fragen vom Typ MultipleChoice
         */
        if(FrageTyp.equals("M")){
            String antwortMöglichkeiten = new String();
            String frage = new String();
            int currentChar = 5;
            int startSubstring = 5;
            while(currentLine.charAt(currentChar)!='>'&& currentChar<currentLine.length()){
                currentChar++;
            }
            frage = currentLine.substring(startSubstring,currentChar);


            while(currentChar<currentLine.length()-5){
                currentChar+=5;
                startSubstring=currentChar;
                while(currentLine.charAt(currentChar)!='>'&&currentChar<currentLine.length()){
                    currentChar++;
                }
                antwortMöglichkeiten = antwortMöglichkeiten + currentLine.substring(startSubstring,currentChar)+"\n";//ToDo: Trennen mit \n oder \r?

            }
            antwortMöglichkeiten = antwortMöglichkeiten.trim();
            frage = frage.trim();

            Intent i = new Intent(ctx, Fragen_Multiplechoice.class);
            i.putExtra("Frage", frage);
            i.putExtra("Antworten", antwortMöglichkeiten);
            i.putExtra("letzteFrage", letzteFrage);

            startActivityForResult(i, REQ_CODE_FRAGE_VON_STRING);
        }
        /**
         * Ende des Blocks
         */

        /**
         * Dieser Block behandelt Fragen vom Typ Freitext
         */
        if(FrageTyp.equals("F")){
            String frage = new String();
            int currentChar = 5;
            int startSubstring = 5;
            while(currentLine.charAt(currentChar)!= '>'&&currentChar< currentLine.length()){
                currentChar++;
            }
            frage = currentLine.substring(startSubstring, currentChar);
            frage = frage.trim();


            Intent i = new Intent(ctx, Fragen_Freifeld.class);
            i.putExtra("Frage", frage);
            i.putExtra("letzteFrage", letzteFrage);

            startActivityForResult(i, REQ_CODE_FRAGE_VON_STRING);

        }
        /**
         * Ende des Blocks
         */
    }

    /**
     * Autor Tobias
     * empfängt die Antworten der einzelnen Teilfragen und erstellt den Antwortbogen
     * @param requestCode
     * @param resultCode
     * @param data
     */
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        //STAND: 07.07.16
        super.onActivityResult(requestCode, resultCode, data);
        ;

        Log.d("onActivityR", "Empfangen");
        //Log.d("AntwortbogenList",  String.valueOf(Antwortbogen_List.size()));
        Log.d("AntwortbogenFA",  String.valueOf(AntwortenFromActivity.size()+1));

        AntwortenFromActivity.add(data.getStringExtra("Antworten"));

        if(Antwortbogen_List.size() == AntwortenFromActivity.size()+1){

            for(int i = 1; i< Antwortbogen_List.size(); i++){
                Antwortbogen_List.set(i,Antwortbogen_List.get(i)+AntwortenFromActivity.get(i-1)+"\n");
            }

            File antwortbogen = new File(FinishedFB, "AntwortBogen_"+System.currentTimeMillis()+".txt");
            BufferedWriter bw = null;

            FileWriter fw = null;
            try {
                fw = new FileWriter(antwortbogen);
                bw = new BufferedWriter(fw);
                for (String s: Antwortbogen_List){
                    bw.write(s);
                }
                if(bw!=null){
                    bw.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

            Log.d("onActivityR", "Antwortbogen_List.size() == AntwortenFromActivity.size()+1");
            getFileInFragebogen().delete();
            Intent intent = new Intent(ctx, MainActivity.class);
            startActivity(intent);
        }

    }

    /**
     *
     * Autor: Tobias
     *
     * Sendet das File an den Server
     * @param antwortbogen
     */
    private void sendFile(File antwortbogen) {
        Context ctx = this.getContext();
        if(internetAvailable()){
            String s = fileToString(antwortbogen);
            //String s = simple_encoder(fileToString(antwortbogen));

            //TODO: Boolean?
            sendToServer(s);
            antwortbogen.delete();

        }

    }

    /**
     * Autor: Tobias
     * Wandelt das File in einen String um
     * @param antwortbogen
     * @return String antwortbogen
     */
    private String fileToString(File antwortbogen) {
        String s = new String();
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(antwortbogen);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        DataInputStream in = new DataInputStream(fis);
        BufferedReader br =
                new BufferedReader(new InputStreamReader(in));
        String strLine;
        try {
            while ((strLine = br.readLine()) != null) {
                if(s.length()==0){
                    s = s + strLine;
                }
                else{
                    s = s + "\n" + strLine;
                }
            }
            in.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        return s;
    }

    /**
     * Author Sophie
     * @return Gibt an ob eine Internetverbindung besteht
     */
    private boolean internetAvailable() {
        Context ctx = this.getContext();

        ConnectivityManager connectivityManager
                = (ConnectivityManager) ctx.getSystemService(ctx.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /**
     * Autor Sophie
     *
     * Sendet String an Server
     * @param textToSend
     */
    public void sendToServer(final String textToSend){

        // weil bei internet sachen ziemlich viel gleichzeitig ausgeführt wird
        new Thread(new Runnable() {
            // blockiert sonst andere threads bsp layout
            @Override
            public void run() {
                try {
                    Log.d("sendToServer", "Datei wird gesendet");
                    // try catch weil bei inet sachen schnell was schief geht
                    String textparam = "text1=" + URLEncoder.encode(simple_decoder(textToSend), "UTF-8");
                    // erstelle zu versendenden text in UTF8 Codierung

                    URL scripturl = new URL(scripturlstring);
                    // neues url objekt
                    HttpURLConnection connection = (HttpURLConnection) scripturl.openConnection();
                    // holen uns die connection und casten sie auf http
                    connection.setDoOutput(true);
                    // signalisiere hinsenden
                    connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                    // was für eine art content
                    connection.setFixedLengthStreamingMode(textparam.getBytes().length);
                    // wie lang ist dieser content

                    OutputStreamWriter contentWriter = new OutputStreamWriter(connection.getOutputStream());
                    // neues writerObjekt über conntection

                    //BufferedReader br = new BufferedReader(sr);

                    contentWriter.write(textparam);

                    // text übergeben
                    contentWriter.flush();
                    // kontrolliere ob er leer ist
                    contentWriter.close();
                    // schließe stream

                    connection.disconnect();
                    // schließe die verbindung
                    /*SharedPreferences updateIdSp = ctx.getSharedPreferences("update",0);
                    updateID = updateIdSp.getInt("id",1);
                    updateID++;
                    SharedPreferences.Editor editor = updateIdSp.edit();
                    editor.putInt("id", updateID);
                    editor.commit();*/

                } catch (MalformedURLException e) {
                    // abbruch falls etwas schief geht
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

        }).start();
    }

    /**
     * Autor Tobias
     * Erstellt für alle Datenbankeinträgen seit dem letzten App-Start einen Fragebogen und legt diesen ab
     */
    private void DatenbankToFile() {


        String appname, time, action;
        DatabaseOperationsEvent db = new DatabaseOperationsEvent(ctx);
        Cursor CR = db.getInformation(db);
        SharedPreferences username = ctx.getSharedPreferences("user",0);
        String user = username.getString("username","nothing");

        if(!isCursorEmpty(CR)) {

            do {
                appname = CR.getString(0);
                time = CR.getString(1);
                action = CR.getString(2);
                String filename = time + "{" + action+"}"+ appname +".txt";
                String firstLine = "<"+ time + ">" + "<"+appname+">"+"<"+action+">"+"<"+user+">";
                String eFB = getEventFB(firstLine);

                File newFragebogen = new File(UnfinishedFB, filename);
                BufferedWriter bw = null;


                FileWriter fw = null;
                try {
                    fw = new FileWriter(newFragebogen);
                    bw = new BufferedWriter(fw);
                    bw.write(eFB);
                    if(bw!=null){
                        bw.close();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }

                db.deleteEntry(db,appname,time, action);

            } while (CR.moveToNext());

        }

    }
    /**
     * Autorin Sophie
     * Gibt an ob ein Cursor leer ist
     * @param cursor
     * @return boolean
     */
    public boolean isCursorEmpty(Cursor cursor){
        if(!cursor.moveToFirst() || cursor.getCount() == 0) return true;
        return false;
    }

    /**
     * Autor: Tobias
     * Erstellt eine Kopie des Standardfragebogens mit spezifischer erster Zeile
     * @param firstLine <time><appname><action><username><vergangeneZeit>
     * @return Auszufüllender Fragebogen
     */

    private String getEventFB(String firstLine) {
        String s = new String();

        File[] eFB = EventFB.listFiles();

        if(eFB.length>0) {
            try {
                FileInputStream fis = new FileInputStream(eFB[0]);
                DataInputStream in = new DataInputStream(fis);
                BufferedReader br = new BufferedReader(new InputStreamReader(in));
                String strLine = br.readLine();
                s = strLine + firstLine;
                while ((strLine = br.readLine()) != null) {
                    if(strLine.length()>3) {
                        s = s + "\n" + strLine;
                    }
                }
                in.close();

            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        else{
            s =     "<E><3>" + firstLine + "\n" +
                "<S>:<Hast du dir Konkurrenzprodukte vor dem Download angesehen?>###<ja>###<nein>\n" +
                "<M>:<Was hat deine Download-Entscheidung beeinflusst>###<Bewertung im Play-Store>###<Empfehlungen von Freunden>###<Datenschutz-Einstellungen der App>\n" +
                "<F>:<Was für Erwartungen hast du an die App?>";
            Toast.makeText(ctx, getResources().getString(R.string.genrischeFragebogen), Toast.LENGTH_LONG).show();
    }
        Log.d("getEventFB", s);
        s=s.trim();
        return s;
    }

    /**
     * Autor Tobias
     * Sehr simpler Encoder, wird nach in einem späteren Update ersetzt
     * @param input String der verschlüsselt werden soll
     * @return verschlüsseltes Input
     */
    private String simple_encoder(String input){
        String output = new String();
        for(int i = 0; i < input.length()-1; i=i+2){
            output = output + input.charAt(i+1) + input.charAt(i);
        }
        return output;
    }

    /**
     * Autor Tobias
     * Sehr simpler Decoder - wird in einem späteren Update ersetzt
     * @param input String der entschlüsselt werden soll
     * @return Input entschlüsselt
     */
    private String simple_decoder(String input){
        String output = new String();
        for(int i = 0; i < input.length()-1; i=i+2){
            output = output + input.charAt(i+1) + input.charAt(i);
        }
        return output;
    }
    public void getFromServer(String filename) {
        final Context ctx = this.getContext();


        new Thread(new Runnable() {
            // immer bei internet krams machen //
            @Override
            public void run() {

                try {

                    URL scripturl = new URL(scripturlstring2);
                    HttpURLConnection connection = (HttpURLConnection) scripturl.openConnection();
                    InputStream answerInputStream = connection.getInputStream();
                    while(true) {
                        BufferedReader br = new BufferedReader(new InputStreamReader(answerInputStream));
                        String s = new String();
                        String currentLine = new String();
                        while ((currentLine = br.readLine()) != null) {
                            s = s + currentLine;
                        }
                        if (s.length() > 0) {


                            char kindOfData = 0;
                            String dataType = s.substring(1, 2);

                            if (dataType.equals("M"))
                                kindOfData = 1;

                            if (dataType.equals("E"))
                                kindOfData = 2;

                            if (dataType.equals("R"))
                                kindOfData = 3;

                            if (kindOfData == 0) {
                                Toast.makeText(ctx, "GETFROMSERVER: kind of data wurde nicht erkannt", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(ctx, "GETFROMSERVER: kind of data wurde erkannt, sehr gut !", Toast.LENGTH_SHORT).show();
                            }

                            DateFormat dfmt = new SimpleDateFormat("yy.MM.dd_HH.mm.ss");
                            Date today = Calendar.getInstance().getTime();
                            String reportDate = dfmt.format(today);

                            if (kindOfData == 1) {

                                reportDate += ".txt";
                                File m = new File(Messages, reportDate);
                                m.createNewFile();
                                FileWriter fw = new FileWriter(m);
                                fw.write(s);
                                fw.close();
                            } else if (kindOfData == 2) {

                                ;
                                File[] fileArray = EventFB.listFiles();
                                if (fileArray.length > 0) {
                                    fileArray[0].delete();
                                }

                                reportDate += ".txt";
                                File m = new File(EventFB, reportDate);
                                m.createNewFile();
                                FileWriter fw = new FileWriter(m);
                                fw.write(s);
                                fw.close();
                            } else if (kindOfData == 3) {
                                reportDate += ".txt";
                                File w = new File(UnfinishedFB, reportDate);
                                w.createNewFile();
                                FileWriter fw = new FileWriter(w);
                                fw.write(s);
                                fw.close();
                            }
                        }
                    }

                } catch (MalformedURLException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }


        }).start();

    }
}
