package com.carbit.map.server;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.io.File;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"getInfo", "Lcom/carbit/map/server/MbtilesInfo;", "Ljava/io/File;", "module_map_data_server_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapResourceUtilKt {
    /* JADX WARN: Code duplicated, block: B:48:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d3  */
    @Nullable
    public static final MbtilesInfo getInfo(@Nullable File file) throws Throwable {
        SQLiteDatabase sQLiteDatabaseOpenDatabase;
        Cursor cursorQuery;
        Cursor cursor = null;
        if (file == null) {
            return null;
        }
        try {
            sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, 1);
            try {
                cursorQuery = sQLiteDatabaseOpenDatabase.query(TtmlNode.TAG_METADATA, new String[]{"name", EasyDriveProp.VALUE}, null, null, null, null, null);
                if (cursorQuery == null) {
                    sQLiteDatabaseOpenDatabase.close();
                    return null;
                }
                try {
                    try {
                        HashMap map = new HashMap();
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(0);
                            Intrinsics.i(string, "cursor.getString(0)");
                            String string2 = cursorQuery.getString(1);
                            Intrinsics.i(string2, "cursor.getString(1)");
                            map.put(string, string2);
                        }
                        String str = (String) map.get("name");
                        String str2 = (String) map.get(WiseOpenHianalyticsData.UNION_VERSION);
                        if (str2 == null) {
                            str2 = "1";
                        }
                        String str3 = str2;
                        String str4 = (String) map.get("area");
                        String str5 = (String) map.get("format");
                        if (str5 == null) {
                            str5 = "pbf";
                        }
                        MbtilesInfo mbtilesInfo = new MbtilesInfo(str, str3, str4, str5, (String) map.get("maptype"), (String) map.get("copyright"));
                        Log.d(MapResourceUtil.TAG, mbtilesInfo.toString());
                        cursorQuery.close();
                        sQLiteDatabaseOpenDatabase.close();
                        return mbtilesInfo;
                    } catch (Exception e7) {
                        e = e7;
                        e.printStackTrace();
                        String message = e.getMessage();
                        if (message == null) {
                            message = "error msg is null";
                        }
                        Log.e(MapResourceUtil.TAG, message);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (sQLiteDatabaseOpenDatabase != null) {
                            sQLiteDatabaseOpenDatabase.close();
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (sQLiteDatabaseOpenDatabase != null) {
                        sQLiteDatabaseOpenDatabase.close();
                    }
                    throw th;
                }
            } catch (Exception e8) {
                e = e8;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                if (sQLiteDatabaseOpenDatabase != null) {
                    sQLiteDatabaseOpenDatabase.close();
                }
                throw th;
            }
        } catch (Exception e9) {
            e = e9;
            sQLiteDatabaseOpenDatabase = null;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabaseOpenDatabase = null;
        }
    }
}
