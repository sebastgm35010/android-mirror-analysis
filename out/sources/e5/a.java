package e5;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import k5.f;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f47416b = "a";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f47417c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicInteger f47418a = new AtomicInteger();

    private a() {
    }

    private void e(SQLiteDatabase sQLiteDatabase, String str) {
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || str == null) {
            return;
        }
        sQLiteDatabase.delete("net_easyconn_carman_thirdapp_AppInfo", "packageName = ? ", new String[]{str});
    }

    public static synchronized a g() {
        try {
            if (f47417c == null) {
                f47417c = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f47417c;
    }

    public synchronized void a(AppInfo appInfo) {
        if (appInfo == null) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = b.d().getWritableDatabase();
            if (writableDatabase.isOpen()) {
                String package_name = appInfo.getPackage_name();
                Cursor cursorQuery = writableDatabase.query("net_easyconn_carman_thirdapp_AppInfo", null, "packageName=?", new String[]{package_name + ""}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToNext()) {
                            cursorQuery.close();
                            return;
                        }
                    } catch (Throwable th) {
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                ContentValues contentValues = new ContentValues();
                String userId = appInfo.getUserId();
                int is_landscape_srceen = appInfo.getIs_landscape_srceen();
                if (!TextUtils.isEmpty(package_name)) {
                    contentValues.put("packageName", package_name);
                }
                if (!TextUtils.isEmpty(userId)) {
                    contentValues.put(HttpConstants.USER_ID, userId);
                }
                contentValues.put("is_landscape_srceen", Integer.valueOf(is_landscape_srceen));
                contentValues.put("sync_service", (Integer) 0);
                contentValues.put("edit_status", (Integer) 0);
                try {
                    writableDatabase.insert("net_easyconn_carman_thirdapp_AppInfo", null, contentValues);
                } catch (Exception unused) {
                    writableDatabase.update("net_easyconn_carman_thirdapp_AppInfo", contentValues, null, null);
                }
            }
        } catch (Exception e7) {
            L.e(f47416b, e7);
        }
    }

    public void b(List list) {
        SQLiteDatabase writableDatabase = b.d().getWritableDatabase();
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            writableDatabase.beginTransaction();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AppInfo appInfo = (AppInfo) it.next();
                if (writableDatabase.isOpen()) {
                    ContentValues contentValues = new ContentValues();
                    String package_name = appInfo.getPackage_name();
                    appInfo.getPosition();
                    int is_landscape_srceen = appInfo.getIs_landscape_srceen();
                    String userId = appInfo.getUserId();
                    if (!TextUtils.isEmpty(package_name)) {
                        contentValues.put("packageName", package_name);
                    }
                    if (!TextUtils.isEmpty(userId)) {
                        contentValues.put(HttpConstants.USER_ID, userId);
                    }
                    contentValues.put("is_landscape_srceen", Integer.valueOf(is_landscape_srceen));
                    contentValues.put("edit_status", (Integer) 0);
                    try {
                        try {
                            writableDatabase.insert("net_easyconn_carman_thirdapp_AppInfo", null, contentValues);
                        } catch (Exception e7) {
                            L.e(f47416b, e7);
                        }
                    } catch (Exception unused) {
                        writableDatabase.update("net_easyconn_carman_thirdapp_AppInfo", contentValues, null, null);
                    }
                }
            }
            writableDatabase.setTransactionSuccessful();
        } catch (Exception e8) {
            L.e(f47416b, e8);
        } finally {
            if (writableDatabase.inTransaction()) {
                writableDatabase.endTransaction();
            }
        }
    }

    public int c(List list) {
        int iDelete = 0;
        if (list != null && list.size() > 0) {
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            boolean z6 = false;
            while (it.hasNext()) {
                String package_name = ((AppInfo) it.next()).getPackage_name();
                if (package_name != null && package_name.length() > 0) {
                    if (z6) {
                        sb.append(" or ");
                    }
                    sb.append("packageName");
                    sb.append(" = ");
                    sb.append("'");
                    sb.append(package_name);
                    sb.append("'");
                    z6 = true;
                }
            }
            String string = sb.toString();
            if (string.length() > 0) {
                SQLiteDatabase writableDatabase = b.d().getWritableDatabase();
                if (writableDatabase.isOpen()) {
                    try {
                        writableDatabase.beginTransaction();
                        iDelete = writableDatabase.delete("net_easyconn_carman_thirdapp_AppInfo", string, null);
                        writableDatabase.setTransactionSuccessful();
                    } catch (Exception e7) {
                        L.e(f47416b, e7);
                    } finally {
                        if (writableDatabase.inTransaction()) {
                            writableDatabase.endTransaction();
                        }
                    }
                }
            }
        }
        return iDelete;
    }

    public void d(Context context, AppInfo appInfo) {
        f(context, "packageName", appInfo.getPackage_name());
    }

    public void f(Context context, String str, String str2) {
        try {
            SQLiteDatabase writableDatabase = b.d().getWritableDatabase();
            if (writableDatabase.isOpen()) {
                writableDatabase.delete("net_easyconn_carman_thirdapp_AppInfo", str + "= ?", new String[]{str2});
            }
        } catch (Exception e7) {
            L.e(f47416b, e7);
        }
    }

    public synchronized List h() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            try {
                SQLiteDatabase readableDatabase = b.d().getReadableDatabase();
                if (readableDatabase.isOpen()) {
                    Cursor cursorQuery = readableDatabase.query("net_easyconn_carman_thirdapp_AppInfo", new String[]{"*"}, String.format("%s = ?", "edit_status"), new String[]{"0"}, null, null, null);
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                AppInfo appInfo = new AppInfo();
                                appInfo.setPackage_name(cursorQuery.getString(cursorQuery.getColumnIndex("packageName")));
                                appInfo.setIs_landscape_srceen(cursorQuery.getInt(cursorQuery.getColumnIndex("is_landscape_srceen")));
                                appInfo.setUserId(cursorQuery.getString(cursorQuery.getColumnIndex(HttpConstants.USER_ID)));
                                if (f.i(appInfo.getPackage_name(), x.a())) {
                                    appInfo.setName(f.g(x.a(), appInfo.getPackage_name()));
                                    arrayList.add(appInfo);
                                } else {
                                    e(readableDatabase, appInfo.getPackage_name());
                                }
                            } catch (Throwable th) {
                                try {
                                    cursorQuery.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Exception e7) {
                L.e(f47416b, e7);
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return arrayList;
    }

    public synchronized void i(String str, int i7, String str2, String str3) {
        try {
            SQLiteDatabase writableDatabase = b.d().getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put(str, Integer.valueOf(i7));
            contentValues.put("sync_service", (Integer) 0);
            writableDatabase.update("net_easyconn_carman_thirdapp_AppInfo", contentValues, str2 + "= ?", new String[]{str3});
        } catch (Exception e7) {
            L.e(f47416b, e7);
        }
    }
}
