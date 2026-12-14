package p2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.httpapi.response.WhiteAndBlackAppListResponse;
import net.easyconn.carman.mirror.PalaceGridItemVM2LauncherApp;
import net.easyconn.carman.mirror.vm.VM2AppApi;
import net.easyconn.carman.utils.L;
import net.easyconn.custom.home.palace_grid.g;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f59833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f59834b;

    public static synchronized a c(Context context) {
        try {
            if (f59833a == null) {
                f59833a = new a();
                f59834b = b.c(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f59833a;
    }

    public void a(String str) {
        if (str == null) {
            return;
        }
        SQLiteDatabase writableDatabase = f59834b.getWritableDatabase();
        if (writableDatabase.isOpen()) {
            Cursor cursorQuery = writableDatabase.query("net_easyconn_carman_vm2_AppInfo", null, "packageName=?", new String[]{str + ""}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        return;
                    }
                } finally {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("packageName", str);
            try {
                writableDatabase.insert("net_easyconn_carman_vm2_AppInfo", null, contentValues);
            } catch (Exception unused) {
                writableDatabase.update("net_easyconn_carman_vm2_AppInfo", contentValues, null, null);
            }
        }
    }

    public void b(String str) {
        try {
            SQLiteDatabase writableDatabase = f59834b.getWritableDatabase();
            if (writableDatabase.isOpen()) {
                writableDatabase.delete("net_easyconn_carman_vm2_AppInfo", "packageName= ?", new String[]{str});
            }
        } catch (Exception e7) {
            L.e("WebPageDao", e7);
        }
    }

    public List d() {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase readableDatabase = f59834b.getReadableDatabase();
            if (readableDatabase.isOpen()) {
                Cursor cursorQuery = readableDatabase.query("net_easyconn_carman_vm2_AppInfo", new String[]{"*"}, null, null, null, null, "_id");
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        try {
                            for (WhiteAndBlackAppListResponse.AppListBean appListBean : VM2AppApi.f56023d.f()) {
                                String packageName = appListBean.getPackageName();
                                if (packageName.equals(cursorQuery.getString(cursorQuery.getColumnIndex("packageName")))) {
                                    g gVar = new g(packageName + "-vm2", appListBean.getAppName(), PalaceGridItemVM2LauncherApp.class);
                                    gVar.c(appListBean);
                                    arrayList.add(gVar);
                                }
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
            L.e("WebPageDao", e7);
        }
        return arrayList;
    }
}
