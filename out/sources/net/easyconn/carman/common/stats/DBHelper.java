package net.easyconn.carman.common.stats;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes7.dex */
public class DBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "test5.db";
    private static final int DATABASE_VERSION_NEW = 6;
    private static final int DATABASE_VERSION_OLD = 5;
    public static final String _id = "_id";
    public static final String data = "data";
    private static DBHelper instance = null;
    public static final String name = "name";
    public static final String t_action = "action";
    public static final String time = "time";
    public static final String uploaded = "uploaded";
    public static final String uploadedTime = "uploadedTime";

    private DBHelper(Context context) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 6);
    }

    public static DBHelper getInstance(Context context) {
        if (instance == null) {
            synchronized (DBHelper.class) {
                instance = new DBHelper(context);
            }
        }
        return instance;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS action (_id INTEGER PRIMARY KEY AUTOINCREMENT, name VARCHAR, data TEXT, time VARCHAR,uploadedTime VARCHAR,uploaded INTEGER)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS error (_id INTEGER PRIMARY KEY AUTOINCREMENT, data TEXT, time VARCHAR,uploadedTime VARCHAR,uploaded INTEGER)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS server_action (_id INTEGER PRIMARY KEY AUTOINCREMENT, type VARCHAR,name VARCHAR,value VARCHAR,lastExeTime VARCHAR)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS third_app (_id INTEGER PRIMARY KEY AUTOINCREMENT, name VARCHAR,packageName VARCHAR,versionName VARCHAR,versionCode VARCHAR,position VARCHAR,uploadedTime VARCHAR,uploaded INTEGER)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i8) {
        if (i7 == 5 && i8 == 6) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS third_app (_id INTEGER PRIMARY KEY AUTOINCREMENT, name VARCHAR,packageName VARCHAR,versionName VARCHAR,versionCode VARCHAR,position VARCHAR,uploadedTime VARCHAR,uploaded INTEGER)");
        }
    }
}
