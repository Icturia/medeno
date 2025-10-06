package com.example.medino.medino;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

/**
 * @author Tobias
 *
 * Created on 04.06.2016.
 */
public class DatabaseOperationsEvent extends SQLiteOpenHelper {

    public static final int database_version = 1;
    public String CREATE_QUERRY = "CREATE TABLE " + TableDataEvent.TableInfo.TABLE_NAME + "("+ TableDataEvent.TableInfo.APP_NAME + " TEXT,"+ TableDataEvent.TableInfo.TIME + " TEXT,"+ TableDataEvent.TableInfo.ACTION+" TEXT );";

    public DatabaseOperationsEvent(Context context){

        super (context, TableDataEvent.TableInfo.DATABASE_NAME, null, database_version);
        Log.d("Database operations", "Database created");

    }
    @Override
    public void onCreate(SQLiteDatabase sdb) {
        sdb.execSQL(CREATE_QUERRY);
        Log.d("Database operations", "Table created");



    }

    /**
     * Legt Informationen in Datenbank ab
     * @param dop Name der Datenbank
     * @param app_name  Name der App
     * @param time Zeitpunkt des Events
     * @param action Art des Events
     */
    public void putInformation(DatabaseOperationsEvent dop, String app_name, String time, String action){
        SQLiteDatabase SQ = dop.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(TableDataEvent.TableInfo.APP_NAME, app_name);
        cv.put(TableDataEvent.TableInfo.TIME, time);
        cv.put(TableDataEvent.TableInfo.ACTION, action);
        long k = SQ.insert(TableDataEvent.TableInfo.TABLE_NAME, null, cv);
        Log.d("Database operations", "One row inserted");

    }

    /**
     * Gibt alle Datenbankeinträge zurück
     * @param dop Name der Datenbank
     * @return Cursor mit allen Datenbankeinträgen
     */
    public Cursor getInformation(DatabaseOperationsEvent dop){
        SQLiteDatabase SQ = dop.getReadableDatabase();
        String[] columns = {TableDataEvent.TableInfo.APP_NAME, TableDataEvent.TableInfo.TIME, TableDataEvent.TableInfo.ACTION };
        Cursor CR = SQ.query(TableDataEvent.TableInfo.TABLE_NAME, columns, null, null, null, null, null);
        return CR;
    }

    /**
     * Löscht den ausgewählten Datenbankeintrag
     * @param dop Name der DB-Instanz
     * @param app_name Name des zu löschenden Eintrags
     * @param time Eventzeitpunkt des zu löschenden Eintrags
     * @param action Event-Art des zu löschenden Eintrags
     */
    public void deleteEntry(DatabaseOperationsEvent dop, String app_name, String time, String action){
        String selection = TableDataEvent.TableInfo.APP_NAME + " LIKE ? AND " + TableDataEvent.TableInfo.TIME + " LIKE ? AND " + TableDataEvent.TableInfo.ACTION+ " LIKE ?";
        String args[] = {app_name, time, action};
        SQLiteDatabase SQ = dop.getWritableDatabase();
        SQ.delete(TableDataEvent.TableInfo.TABLE_NAME, selection, args);


    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
