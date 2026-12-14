package net.easyconn.carman.mirror.vm;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes7.dex */
public class h extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Integer f56169b = 1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static String f56170f0 = "pkg_name";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static String f56171g0 = "dpi_ratio";

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static String f56172h0 = "resolution_ratio";

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final h f56173a = new h(net.easyconn.carman.common.base.x.a());
    }

    public static h d() {
        return b.f56173a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS dynamic_dpi_resolution (" + f56170f0 + " TEXT PRIMARY KEY, " + f56171g0 + " varchar(8), " + f56172h0 + " varchar(8))");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i8) {
    }

    private h(Context context) {
        super(context, "Vm2DB.db", (SQLiteDatabase.CursorFactory) null, f56169b.intValue());
    }
}
