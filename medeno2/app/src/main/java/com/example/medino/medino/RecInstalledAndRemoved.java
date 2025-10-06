package com.example.medino.medino;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.support.v4.app.NotificationCompat;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * Receiver für alle Broadcasts PACKAGE_ADDED und PACKAGE_REMOVED
 * Speichert Zeit, durchgeführte Aktion und Name der App in der Datenbank und benachrichtigt den User
 * @author Tobias
 * Created on 24.05.2016.
 */
public class RecInstalledAndRemoved extends BroadcastReceiver {

    /**
     * Erstellt Datenbankeintrag für jede neu installierten App
     *
     * @param context
     * @param intent
     */
    @Override
    public void onReceive(Context context, Intent intent) {
        //STAND: 07.07.16

        String time = getTime();
        Uri data = intent.getData();

        String package_name = data.getEncodedSchemeSpecificPart();
        final PackageManager pm = context.getPackageManager();
        ApplicationInfo ai;
        try {
            ai = pm.getApplicationInfo( package_name, 0);
        } catch (final PackageManager.NameNotFoundException e) {
            ai = null;
        }
        final String app_name = (String) (ai != null ? pm.getApplicationLabel(ai) : "(unknown)");
        String action = null;
        if(intent.getAction().equals("android.intent.action.PACKAGE_ADDED")){
            action = "installiert";
        }
        else{
            action = "deinstalliert";
        }
        DatabaseOperationsEvent DB = new DatabaseOperationsEvent(context);
        if(action.equals("installiert")) {
            DB.putInformation(DB, app_name, time, action);
            makeNotification(context, action);
        }
    }



    /**
     *
     * @return String mit dem aktuellen Datum im Format yy.MM.dd_HH.mm.ss
     */

    private String getTime() {
        DateFormat dfmt = new SimpleDateFormat( "yy.MM.dd_HH.mm.ss" );
        Date today = Calendar.getInstance().getTime();
        String time = dfmt.format(today);
        return time;

    }

    /**
     * Benachrichtigt den User in der Statusleiste, dass ein neuer Fragebogen vorliegt
     * @param context
     * @param action
     */
    private void makeNotification(Context context, String action) {
        //STAND: 07.07.16
        Intent intent = new Intent(context, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        //context.startActivity(intent);
        PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, 0);
        NotificationCompat.Builder mBuilder = new NotificationCompat.Builder(context)
                // set as Logo
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle("Neues Event enteckt!")
                .setLargeIcon(BitmapFactory.decodeResource(context.getResources(),R.drawable.logo))
                .setContentText("Klicke hier um den Fragebogen auszufüllen")
                //make the notification disappear by clicking on it
                .setAutoCancel(true)
                .setContentIntent(pendingIntent);
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        notificationManager.notify( 54654, mBuilder.build());
    }
}
