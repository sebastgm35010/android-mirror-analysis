package com.carbit.map.server;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.f;
import fi.iki.elonen.a;
import java.io.File;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0001%B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J1\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R3\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0019j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002`\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR3\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0019j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u001a8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001e¨\u0006&"}, d2 = {"Lcom/carbit/map/server/HttpServer;", "Lfi/iki/elonen/a;", "Ljava/io/File;", "file", "", bc.aJ, "x", "y", "", "getTile", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[B", "Lfi/iki/elonen/a$k;", f.aC, "Lfi/iki/elonen/a$m;", "serve", "(Lfi/iki/elonen/a$k;)Lfi/iki/elonen/a$m;", "Landroid/content/Context;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "dataFolder", "Ljava/lang/String;", "getDataFolder", "()Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "fileMap", "Ljava/util/HashMap;", "getFileMap", "()Ljava/util/HashMap;", "formatMap", "getFormatMap", "", "port", "<init>", "(Landroid/content/Context;I)V", "Companion", "module_map_data_server_release"}, k = 1, mv = {1, 5, 1})
public final class HttpServer extends a {

    @NotNull
    private static final String TAG = "HttpServer";

    @NotNull
    private final Context context;

    @NotNull
    private final String dataFolder;

    @NotNull
    private final HashMap<String, File> fileMap;

    @NotNull
    private final HashMap<String, String> formatMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpServer(@NotNull Context context, int i7) {
        super(i7);
        Intrinsics.j(context, "context");
        this.context = context;
        this.dataFolder = MapResourceUtil.INSTANCE.getDataFolder();
        this.fileMap = new HashMap<>();
        this.formatMap = new HashMap<>();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00df  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e6  */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00a3: MOVE (r4 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:164), block:B:12:0x00a3 */
    private final byte[] getTile(File file, String z6, String x6, String y6) throws Throwable {
        Cursor cursor;
        SQLiteDatabase sQLiteDatabaseOpenDatabase;
        Cursor cursor2;
        Cursor cursorQuery;
        byte[] blob;
        try {
            try {
                int iPow = (((int) Math.pow(2.0d, Double.parseDouble(z6))) - 1) - Integer.parseInt(y6);
                sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, 1);
                try {
                    cursorQuery = sQLiteDatabaseOpenDatabase.query("tiles", new String[]{"tile_data"}, "tile_column=? and tile_row=? and zoom_level=?", new String[]{x6, String.valueOf(iPow), z6}, null, null, null);
                    if (cursorQuery == null) {
                        blob = null;
                    } else {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                blob = cursorQuery.getBlob(0);
                                Log.d(TAG, ((Object) file.getName()) + " zxy:" + z6 + ' ' + x6 + ' ' + y6 + " -> level column row: " + z6 + ' ' + x6 + ' ' + iPow + " ,data size is: " + blob.length);
                                cursorQuery.close();
                                sQLiteDatabaseOpenDatabase.close();
                            } else {
                                blob = null;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            StringBuilder sb = new StringBuilder();
                            sb.append((Object) file.getName());
                            sb.append(' ');
                            sb.append((Object) e.getMessage());
                            Log.e(TAG, sb.toString());
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (sQLiteDatabaseOpenDatabase == null) {
                                return null;
                            }
                            sQLiteDatabaseOpenDatabase.close();
                            return null;
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    sQLiteDatabaseOpenDatabase.close();
                    return blob;
                } catch (Exception e8) {
                    e = e8;
                    cursorQuery = null;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append((Object) file.getName());
                    sb2.append(' ');
                    sb2.append((Object) e.getMessage());
                    Log.e(TAG, sb2.toString());
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (sQLiteDatabaseOpenDatabase == null) {
                        return null;
                    }
                    sQLiteDatabaseOpenDatabase.close();
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursor = null;
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (sQLiteDatabaseOpenDatabase != null) {
                        sQLiteDatabaseOpenDatabase.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursor2;
            }
        } catch (Exception e9) {
            e = e9;
            sQLiteDatabaseOpenDatabase = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
            sQLiteDatabaseOpenDatabase = null;
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final String getDataFolder() {
        return this.dataFolder;
    }

    @NotNull
    public final HashMap<String, File> getFileMap() {
        return this.fileMap;
    }

    @NotNull
    public final HashMap<String, String> getFormatMap() {
        return this.formatMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d3, code lost:
    
        if (r9.equals("txt") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f4, code lost:
    
        if (r9.equals("pbf") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f7, code lost:
    
        r12 = fi.iki.elonen.a.newFixedLengthResponse(fi.iki.elonen.a.m.c.OK, "application/x-protobuf", new java.io.ByteArrayInputStream(com.google.protobuf.ByteString.copyFrom(r12).toByteArray()), r12.length);
        r12.n(true);
        r12.a(com.google.common.net.HttpHeaders.CONTENT_ENCODING, "gzip");
        kotlin.jvm.internal.Intrinsics.i(r12, "response");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x011d, code lost:
    
        return r12;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // fi.iki.elonen.a
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public fi.iki.elonen.a.m serve(@org.jetbrains.annotations.Nullable fi.iki.elonen.a.k r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.carbit.map.server.HttpServer.serve(fi.iki.elonen.a$k):fi.iki.elonen.a$m");
    }
}
