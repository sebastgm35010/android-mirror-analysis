package c2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class b extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1824b = "b";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static SQLiteOpenHelper f1825f0;

    private b(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i7) {
        super(context, str, cursorFactory, i7);
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS user_settings(_id integer primary key autoincrement, uuid text, user_id text, time long, sync_service integer DEFAULT 0, id integer, setting_name text, setting_value integer)");
    }

    private void c(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("drop table if exists " + str);
    }

    public static synchronized SQLiteOpenHelper d(Context context) {
        try {
            if (f1825f0 == null) {
                f1825f0 = new b(context, "settings.db", null, 3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1825f0;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i8) {
        if (i8 <= i7 || i8 != 3) {
            return;
        }
        c(sQLiteDatabase, "settings.db");
        L.e(f1824b, "onUpgrade");
    }
}
