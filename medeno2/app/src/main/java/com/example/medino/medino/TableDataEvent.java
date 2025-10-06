package com.example.medino.medino;

import android.provider.BaseColumns;

/**
 * @author Tobias
 *
 * Definiert grundlegende Informationen der Datenbank
 * Created on 04.06.2016.
 */
public class TableDataEvent {
    //STAND: 07.07.16
    public TableDataEvent(){

    }
    public static abstract class TableInfo implements BaseColumns{
        public static final String APP_NAME = "appname";
        public static final String TIME = "time";
        public static final String ACTION = "action";
        public static final String DATABASE_NAME = "NewEvents";
        public static final String TABLE_NAME = "events";
    }
}