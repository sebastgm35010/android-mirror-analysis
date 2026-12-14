package e5;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class b extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f47419b = "b";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static SQLiteOpenHelper f47420f0;

    private b(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i7) {
        super(context, str, cursorFactory, i7);
        getWritableDatabase().enableWriteAheadLogging();
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + str + " ( _id integer primary key autoincrement, packageName text UNIQUE, is_landscape_srceen integer, " + HttpConstants.USER_ID + " text, sync_service integer, edit_status integer ) ");
    }

    private void c(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("drop table if exists " + str);
    }

    public static SQLiteOpenHelper d() {
        if (f47420f0 == null) {
            synchronized (b.class) {
                try {
                    if (f47420f0 == null) {
                        f47420f0 = new b(x.a(), "appinfo.db", null, 8);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f47420f0;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        a(sQLiteDatabase, "net_easyconn_carman_thirdapp_AppInfo");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i8) {
        if (i8 <= i7 || i8 == 1) {
            return;
        }
        c(sQLiteDatabase, "net_easyconn_carman_thirdapp_AppInfo");
        onCreate(sQLiteDatabase);
        L.v(f47419b, "onUpgrade");
    }
}
