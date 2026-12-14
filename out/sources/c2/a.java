package c2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.database.model.NativeSetting;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.j;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class a extends d2.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f1806k = "a";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static Map f1807l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static a f1808m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f1809a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1810b = "user_settings";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f1811c = "uuid";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f1812d = HttpConstants.USER_ID;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f1813e = "time";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f1814f = "sync_service";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f1815g = "id";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f1816h = "setting_name";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f1817i = "setting_value";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SQLiteOpenHelper f1818j;

    /* JADX INFO: renamed from: c2.a$a, reason: collision with other inner class name */
    class RunnableC0020a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f1819b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ String f1820f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ int f1821g0;

        /* JADX INFO: renamed from: c2.a$a$a, reason: collision with other inner class name */
        class RunnableC0021a implements Runnable {
            RunnableC0021a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0020a runnableC0020a = RunnableC0020a.this;
                ((BaseActivity) runnableC0020a.f1819b).j(runnableC0020a.f1820f0, runnableC0020a.f1821g0);
            }
        }

        RunnableC0020a(Context context, String str, int i7) {
            this.f1819b = context;
            this.f1820f0 = str;
            this.f1821g0 = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.f1819b;
            if (context instanceof BaseActivity) {
                ((BaseActivity) context).g(new e2.a("edit", 2));
                ((BaseActivity) this.f1819b).runOnUiThread(new RunnableC0021a());
            }
            if (a.this.f1809a.containsKey(this.f1820f0)) {
                try {
                    Iterator it = ((List) a.this.f1809a.get(this.f1820f0)).iterator();
                    while (it.hasNext()) {
                        ((Callable) it.next()).call();
                    }
                } catch (Exception e7) {
                    L.e(a.f1806k, e7);
                }
            }
        }
    }

    private a(Context context) {
        this.f1818j = b.d(context);
    }

    public static synchronized a c(Context context) {
        try {
            if (f1808m == null) {
                f1808m = new a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1808m;
    }

    private synchronized int d(Context context, String str) {
        Map mapE = e(context);
        if (!mapE.containsKey(str)) {
            return -1;
        }
        return ((NativeSetting) mapE.get(str)).getSetting_value();
    }

    private static synchronized Map m(Context context, Map map) {
        SQLiteDatabase readableDatabase;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (map == null) {
                map = new HashMap();
            } else {
                map.clear();
            }
            Cursor cursorQuery = null;
            try {
                readableDatabase = c(context).f1818j.getReadableDatabase();
                try {
                    if (readableDatabase.isOpen()) {
                        cursorQuery = readableDatabase.query("user_settings", new String[]{"*"}, null, null, null, null, null, null);
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("uuid"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(HttpConstants.USER_ID));
                            long j7 = cursorQuery.getLong(cursorQuery.getColumnIndex("time"));
                            cursorQuery.getInt(cursorQuery.getColumnIndex("sync_service"));
                            int i7 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("setting_name"));
                            int i8 = cursorQuery.getInt(cursorQuery.getColumnIndex("setting_value"));
                            NativeSetting nativeSetting = new NativeSetting();
                            nativeSetting.setUuid(string);
                            nativeSetting.setUser_id(string2);
                            nativeSetting.setTime(j7);
                            nativeSetting.setId(i7);
                            nativeSetting.setSetting_value(i8);
                            map.put(string3, nativeSetting);
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Exception unused) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (readableDatabase != null) {
                    }
                    L.e(f1806k, "Query All setting cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    return map;
                } catch (Throwable th) {
                    th = th;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (readableDatabase != null) {
                        readableDatabase.close();
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                readableDatabase = null;
            } catch (Throwable th2) {
                th = th2;
                readableDatabase = null;
            }
            readableDatabase.close();
            L.e(f1806k, "Query All setting cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th3) {
            throw th3;
        }
        return map;
    }

    public void b(String str, Callable callable) {
        if (this.f1809a.containsKey(str)) {
            if (((List) this.f1809a.get(str)).contains(callable)) {
                return;
            }
            ((List) this.f1809a.get(str)).add(callable);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(callable);
            this.f1809a.put(str, arrayList);
        }
    }

    public synchronized Map e(Context context) {
        Map map = f1807l;
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap();
        f1807l = map2;
        return m(context, map2);
    }

    public boolean f(Context context) {
        int iD = d(context, "key_easy_connect_wifi");
        return iD == -1 || iD == 1;
    }

    public boolean g(Context context) {
        return l(context, "key_inner_project_tips", false);
    }

    public boolean h(Context context) {
        int iD = d(context, "key_net_share");
        return iD == -1 || iD == 1;
    }

    public boolean i(Context context) {
        int iD = d(context, "screen_always_light");
        return iD == -1 || iD == 1;
    }

    public int j(Context context) {
        return d(context, "screen_ori");
    }

    public boolean k(Context context, String str) {
        int iD = d(context, str);
        return iD == -1 || iD == 1;
    }

    public boolean l(Context context, String str, boolean z6) {
        int iD = d(context, str);
        if (z6) {
            if (iD != -1 && iD != 1) {
                return false;
            }
        } else if (iD != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0150 A[Catch: all -> 0x0030, TRY_ENTER, TryCatch #0 {all -> 0x0030, blocks: (B:4:0x0007, B:6:0x0029, B:9:0x0033, B:35:0x011a, B:36:0x011d, B:37:0x0120, B:48:0x013d, B:53:0x0150, B:55:0x0155, B:56:0x015b, B:45:0x0134, B:47:0x0139), top: B:59:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0155 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:4:0x0007, B:6:0x0029, B:9:0x0033, B:35:0x011a, B:36:0x011d, B:37:0x0120, B:48:0x013d, B:53:0x0150, B:55:0x0155, B:56:0x015b, B:45:0x0134, B:47:0x0139), top: B:59:0x0007 }] */
    public synchronized int n(Context context, String str, int i7) {
        Cursor cursor;
        SQLiteDatabase writableDatabase;
        Cursor cursor2;
        try {
            L.p(f1806k, "update()->>key:" + str + " value:" + i7);
            if (f1807l == null) {
                f1807l = e(context);
            }
            String userId = Accounts.getUserId(context);
            String strG = f2.a.g(context);
            try {
                writableDatabase = this.f1818j.getWritableDatabase();
                try {
                    if (writableDatabase.isOpen()) {
                        writableDatabase.beginTransaction();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
                        contentValues.put("sync_service", (Integer) 0);
                        contentValues.put("setting_value", Integer.valueOf(i7));
                        Cursor cursorQuery = writableDatabase.query("user_settings", new String[]{"*"}, String.format("%s = ?", "setting_name"), new String[]{str}, null, null, null, null);
                        try {
                            if (cursorQuery.moveToNext()) {
                                writableDatabase.update("user_settings", contentValues, "_id = ?", new String[]{Integer.toString(cursorQuery.getInt(cursorQuery.getColumnIndex("_id")))});
                                ((NativeSetting) f1807l.get(str)).setSetting_value(i7);
                            } else {
                                if (TextUtils.isEmpty(userId)) {
                                    contentValues.put("uuid", strG);
                                } else {
                                    contentValues.put(HttpConstants.USER_ID, userId);
                                }
                                contentValues.put("setting_name", str);
                                writableDatabase.insert("user_settings", null, contentValues);
                                NativeSetting nativeSetting = new NativeSetting();
                                nativeSetting.setUuid(strG);
                                nativeSetting.setUser_id(userId);
                                nativeSetting.setTime(System.currentTimeMillis());
                                nativeSetting.setSetting_value(i7);
                                f1807l.put(str, nativeSetting);
                            }
                            writableDatabase.setTransactionSuccessful();
                            cursor2 = cursorQuery;
                        } catch (Exception e7) {
                            e = e7;
                            cursor = cursorQuery;
                            try {
                                L.e(f1806k, e);
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (writableDatabase != null) {
                                    writableDatabase.endTransaction();
                                }
                                j.i().f(new RunnableC0020a(context, str, i7));
                                return 0;
                            } catch (Throwable th) {
                                th = th;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (writableDatabase != null) {
                                    writableDatabase.endTransaction();
                                    writableDatabase.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (writableDatabase != null) {
                                writableDatabase.endTransaction();
                                writableDatabase.close();
                            }
                            throw th;
                        }
                    } else {
                        cursor2 = null;
                    }
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    writableDatabase.endTransaction();
                } catch (Exception e8) {
                    e = e8;
                    cursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    cursor = null;
                }
            } catch (Exception e9) {
                e = e9;
                cursor = null;
                writableDatabase = null;
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
                writableDatabase = null;
            }
            writableDatabase.close();
            j.i().f(new RunnableC0020a(context, str, i7));
        } catch (Throwable th5) {
            throw th5;
        }
        return 0;
    }

    public synchronized int o(Context context, String str, boolean z6) {
        return n(context, str, z6 ? 1 : 0);
    }
}
