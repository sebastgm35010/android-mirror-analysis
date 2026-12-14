package p2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.adapter.BrowseCardAdapter;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f59836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f59837b;

    public static synchronized c c(Context context) {
        try {
            if (f59836a == null) {
                f59836a = new c();
                f59837b = d.c(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f59836a;
    }

    public void a(String str, Bitmap bitmap, String str2) {
        if (str2 == null) {
            return;
        }
        SQLiteDatabase writableDatabase = f59837b.getWritableDatabase();
        if (writableDatabase.isOpen()) {
            Cursor cursorQuery = writableDatabase.query("webpageDB", null, "url_res=?", new String[]{str2}, null, null, null);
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
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("icon_res", byteArray);
            contentValues.put("title_res", str);
            contentValues.put("url_res", str2);
            try {
                writableDatabase.insert("webpageDB", null, contentValues);
            } catch (Exception unused) {
                writableDatabase.update("webpageDB", contentValues, null, null);
            }
        }
    }

    public void b(String str) {
        try {
            SQLiteDatabase writableDatabase = f59837b.getWritableDatabase();
            if (writableDatabase.isOpen()) {
                writableDatabase.delete("webpageDB", "url_res= ?", new String[]{str});
            }
        } catch (Exception e7) {
            L.e("WebPageDao", e7);
        }
    }

    public List d() {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase readableDatabase = f59837b.getReadableDatabase();
            if (readableDatabase.isOpen()) {
                Cursor cursorQuery = readableDatabase.query("webpageDB", new String[]{"*"}, null, null, null, null, "_id");
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        try {
                            BrowseCardAdapter.a aVar = new BrowseCardAdapter.a();
                            byte[] blob = cursorQuery.getBlob(cursorQuery.getColumnIndex("icon_res"));
                            aVar.f53806a = BitmapFactory.decodeByteArray(blob, 0, blob.length);
                            aVar.f53807b = cursorQuery.getString(cursorQuery.getColumnIndex("title_res"));
                            aVar.f53808c = cursorQuery.getString(cursorQuery.getColumnIndex("url_res"));
                            arrayList.add(aVar);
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

    public synchronized void e(String str, String str2) {
        if (str2 == null) {
            return;
        }
        SQLiteDatabase writableDatabase = f59837b.getWritableDatabase();
        if (writableDatabase.isOpen()) {
            Cursor cursorQuery = writableDatabase.query("webpageDB", null, "url_res=?", new String[]{str}, null, null, null);
            try {
                L.d("WebPageDao", "updateByUrl cursor = " + cursorQuery);
                if (cursorQuery == null) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } else {
                    cursorQuery.close();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("url_res", str2);
                    try {
                        writableDatabase.update("webpageDB", contentValues, "url_res=?", new String[]{str});
                    } catch (Exception unused) {
                        writableDatabase.update("webpageDB", contentValues, null, null);
                    }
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
    }
}
