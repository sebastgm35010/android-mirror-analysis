package net.easyconn.carman.common.stats;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.utils.L;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class DBManager {
    private static final String TAG = "DBManager";
    private DBHelper helper;
    private SQLiteDatabase readableDatabase;
    private SQLiteDatabase writableDatabase;

    public DBManager(Context context) {
        synchronized (this) {
            DBHelper dBHelper = DBHelper.getInstance(context);
            this.helper = dBHelper;
            this.writableDatabase = dBHelper.getWritableDatabase();
            this.readableDatabase = this.helper.getReadableDatabase();
        }
    }

    public void addActions(List<Action> list) {
    }

    public void addConfigProps(List<ConfigProp> list) {
        try {
            this.writableDatabase.beginTransaction();
            for (ConfigProp configProp : list) {
                this.writableDatabase.execSQL("INSERT INTO server_action VALUES(null, ?,?, ?, ?)", new Object[]{configProp.getType(), configProp.getName(), configProp.getValue(), configProp.getLastExeTime()});
            }
            this.writableDatabase.setTransactionSuccessful();
        } finally {
            this.writableDatabase.endTransaction();
        }
    }

    public void addErrors(List<Error> list) {
        try {
            this.writableDatabase.beginTransaction();
            for (Error error : list) {
                this.writableDatabase.execSQL("INSERT INTO error VALUES(null, ?, ?, ?, ?)", new Object[]{error.getData(), error.getTime(), error.getUploadedTime(), Integer.valueOf(error.getUploaded())});
            }
            this.writableDatabase.setTransactionSuccessful();
        } finally {
            this.writableDatabase.endTransaction();
        }
    }

    public void addThirdApp(List<ThirdApp> list) {
        try {
            this.writableDatabase.beginTransaction();
            for (ThirdApp thirdApp : list) {
                this.writableDatabase.execSQL("INSERT INTO third_app VALUES(null, ?, ?, ?, ?,?,?)", new Object[]{thirdApp.getName(), thirdApp.getPackageName(), thirdApp.getVersionName(), thirdApp.getVersionCode(), thirdApp.getPosition(), thirdApp.getUploadedTime(), Integer.valueOf(thirdApp.getUploaded())});
            }
            this.writableDatabase.setTransactionSuccessful();
        } finally {
            this.writableDatabase.endTransaction();
        }
    }

    public void closeDB() {
        this.readableDatabase.close();
        this.writableDatabase.close();
    }

    public void delAllRecords(String str) {
        this.writableDatabase.execSQL("DELETE FROM ? ", new String[]{str});
    }

    public void deleteActions(String str, String str2, String[] strArr) {
        try {
            this.writableDatabase.beginTransaction();
            this.writableDatabase.delete(str, str2, strArr);
            this.writableDatabase.setTransactionSuccessful();
        } finally {
            this.writableDatabase.endTransaction();
        }
    }

    public boolean deleteDatabase(Context context, String str) {
        return context.deleteDatabase(str);
    }

    public void deleteErrors(String str, String str2, String[] strArr) {
        try {
            this.writableDatabase.beginTransaction();
            this.writableDatabase.delete(str, str2, strArr);
            this.writableDatabase.setTransactionSuccessful();
        } finally {
            this.writableDatabase.endTransaction();
        }
    }

    public void deleteThirdApps(String str, String str2, String[] strArr) {
        try {
            this.writableDatabase.beginTransaction();
            this.writableDatabase.delete(str, str2, strArr);
            this.writableDatabase.setTransactionSuccessful();
        } finally {
            this.writableDatabase.endTransaction();
        }
    }

    public List<Action> queryActionsByConditions(String str, String[] strArr, String str2, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQueryTheCursorByCondtions = queryTheCursorByCondtions(str, strArr, str2, strArr2);
        while (cursorQueryTheCursorByCondtions.moveToNext()) {
            Action action = new Action();
            action._id = Integer.parseInt(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("_id")));
            action.name = cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("name"));
            try {
                action.data = new JSONObject(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("data")));
            } catch (JSONException e7) {
                L.e(TAG, e7);
            }
            action.time = cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("time"));
            action.uploadedTime = cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex(DBHelper.uploadedTime));
            action.uploaded = Integer.parseInt(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex(DBHelper.uploaded)));
            arrayList.add(action);
        }
        cursorQueryTheCursorByCondtions.close();
        return arrayList;
    }

    public List<ConfigProp> queryConfigs(String str, String[] strArr, String str2, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQueryTheCursorByCondtions = queryTheCursorByCondtions(str, strArr, str2, strArr2);
        while (cursorQueryTheCursorByCondtions.moveToNext()) {
            ConfigProp configProp = new ConfigProp();
            configProp.setId(Integer.parseInt(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("_id"))));
            configProp.setName(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("name")));
            configProp.setValue(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex(EasyDriveProp.VALUE)));
            configProp.setLastExeTime(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("lastExeTime")));
            arrayList.add(configProp);
        }
        cursorQueryTheCursorByCondtions.close();
        return arrayList;
    }

    public List<Error> queryErrorsByCondtions(String str, String[] strArr, String str2, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQueryTheCursorByCondtions = queryTheCursorByCondtions(str, strArr, str2, strArr2);
        while (cursorQueryTheCursorByCondtions.moveToNext()) {
            Error error = new Error();
            error.setId(Integer.parseInt(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("_id"))));
            try {
                error.setData(new JSONObject(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("data"))));
            } catch (JSONException e7) {
                L.e(TAG, e7);
            }
            error.setTime(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("time")));
            error.setUploadedTime(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex(DBHelper.uploadedTime)));
            error.setUploaded(Integer.parseInt(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex(DBHelper.uploaded))));
            arrayList.add(error);
        }
        cursorQueryTheCursorByCondtions.close();
        return arrayList;
    }

    public Cursor queryTheCursorByCondtions(String str, String[] strArr, String str2, String[] strArr2) {
        return this.readableDatabase.query(str, strArr, str2, strArr2, null, null, null, null);
    }

    public List<ThirdApp> queryThirdAppsByConditions(String[] strArr, String str, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQueryTheCursorByCondtions = queryTheCursorByCondtions("third_app", strArr, str, strArr2);
        while (cursorQueryTheCursorByCondtions.moveToNext()) {
            ThirdApp thirdApp = new ThirdApp();
            thirdApp.set_id(cursorQueryTheCursorByCondtions.getInt(cursorQueryTheCursorByCondtions.getColumnIndex("_id")));
            thirdApp.setName(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("name")));
            thirdApp.setPackageName(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("packageName")));
            thirdApp.setVersionName(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("versionName")));
            thirdApp.setVersionCode(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("versionCode")));
            thirdApp.setPosition(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex("position")));
            thirdApp.setUploadedTime(cursorQueryTheCursorByCondtions.getString(cursorQueryTheCursorByCondtions.getColumnIndex(DBHelper.uploadedTime)));
            thirdApp.setUploaded(cursorQueryTheCursorByCondtions.getInt(cursorQueryTheCursorByCondtions.getColumnIndex(DBHelper.uploaded)));
            arrayList.add(thirdApp);
        }
        cursorQueryTheCursorByCondtions.close();
        return arrayList;
    }

    public void update(String str, ContentValues contentValues, String str2, String[] strArr) {
        try {
            this.writableDatabase.beginTransaction();
            this.writableDatabase.update(str, contentValues, str2, strArr);
            this.writableDatabase.setTransactionSuccessful();
        } finally {
            this.writableDatabase.endTransaction();
        }
    }

    public void addThirdApp(ThirdApp thirdApp) {
        try {
            this.writableDatabase.beginTransaction();
            this.writableDatabase.execSQL("INSERT INTO third_app VALUES(null, ?, ?, ?, ?,?,?,?)", new Object[]{thirdApp.getName(), thirdApp.getPackageName(), thirdApp.getVersionName(), thirdApp.getVersionCode(), thirdApp.getPosition(), thirdApp.getUploadedTime(), Integer.valueOf(thirdApp.getUploaded())});
            this.writableDatabase.setTransactionSuccessful();
        } finally {
            this.writableDatabase.endTransaction();
        }
    }
}
