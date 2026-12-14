package com.google.android.libraries.navigation.internal.ic;

import android.app.Application;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public class k implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f26167a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ic.k");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f26168b = i.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f26169c;

    public k(Application application) {
        this.f26169c = new j(application);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:25:0x007f
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // com.google.android.libraries.navigation.internal.ic.i
    public final void a(com.google.android.libraries.navigation.internal.ic.t r5, byte[] r6) {
        /*
            r4 = this;
            com.google.android.libraries.navigation.internal.io.ap r0 = com.google.android.libraries.navigation.internal.io.ap.GMM_STORAGE
            r0.f()
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            com.google.android.libraries.navigation.internal.ic.s r1 = r5.f26193a
            java.lang.String r1 = r1.a()
            java.lang.String r2 = "_key_pri"
            r0.put(r2, r1)
            java.lang.String r1 = "_key_sec"
            java.lang.String r2 = r5.f26194b
            r0.put(r1, r2)
            java.lang.String r1 = "_data"
            r0.put(r1, r6)
            r6 = 0
            com.google.android.libraries.navigation.internal.ic.j r1 = r4.f26169c     // Catch: android.database.sqlite.SQLiteException -> L4a
            android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L4a
            java.lang.String r2 = "gmm_storage_table"
            long r0 = r1.replaceOrThrow(r2, r6, r0)     // Catch: android.database.sqlite.SQLiteException -> L4a
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L4c
            com.google.android.libraries.navigation.internal.ye.j r0 = com.google.android.libraries.navigation.internal.ic.k.f26167a     // Catch: android.database.sqlite.SQLiteException -> L4a
            com.google.android.libraries.navigation.internal.nb.a r1 = com.google.android.libraries.navigation.internal.nb.a.f29224a     // Catch: android.database.sqlite.SQLiteException -> L4a
            com.google.android.libraries.navigation.internal.ye.h r0 = r0.d(r1)     // Catch: android.database.sqlite.SQLiteException -> L4a
            r1 = 636(0x27c, float:8.91E-43)
            com.google.android.libraries.navigation.internal.ye.z r0 = r0.F(r1)     // Catch: android.database.sqlite.SQLiteException -> L4a
            com.google.android.libraries.navigation.internal.ye.h r0 = (com.google.android.libraries.navigation.internal.ye.h) r0     // Catch: android.database.sqlite.SQLiteException -> L4a
            java.lang.String r1 = "replaceOrThrow of %s failed"
            r0.s(r1, r5)     // Catch: android.database.sqlite.SQLiteException -> L4a
            return
        L4a:
            r5 = move-exception
            goto L4d
        L4c:
            return
        L4d:
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L7a
            java.io.FileReader r1 = new java.io.FileReader     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L7a
            java.lang.String r2 = "/proc/sys/fs/file-nr"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L7a
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L7a
            java.lang.String r6 = r0.readLine()     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71
            java.lang.String r6 = r6.trim()     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71
            java.lang.String r1 = "\t"
            java.lang.String[] r6 = r6.split(r1)     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71
            r1 = 0
            r6 = r6[r1]     // Catch: java.lang.Throwable -> L6e java.lang.Exception -> L71
            r0.close()     // Catch: java.io.IOException -> L7f
            goto L7f
        L6e:
            r5 = move-exception
            r6 = r0
            goto L74
        L71:
            r6 = r0
            goto L7a
        L73:
            r5 = move-exception
        L74:
            if (r6 == 0) goto L79
            r6.close()     // Catch: java.io.IOException -> L79
        L79:
            throw r5
        L7a:
            if (r6 == 0) goto L7f
            r6.close()     // Catch: java.io.IOException -> L7f
        L7f:
            java.io.File r6 = new java.io.File     // Catch: java.lang.Exception -> L8b
            java.lang.String r0 = "/proc/self/fd"
            r6.<init>(r0)     // Catch: java.lang.Exception -> L8b
            java.io.File[] r6 = r6.listFiles()     // Catch: java.lang.Exception -> L8b
            int r6 = r6.length     // Catch: java.lang.Exception -> L8b
        L8b:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.ic.k.a(com.google.android.libraries.navigation.internal.ic.t, byte[]):void");
    }

    @Override // com.google.android.libraries.navigation.internal.ic.i
    public final byte[] b(t tVar) {
        Cursor cursorQuery = this.f26169c.getReadableDatabase().query("gmm_storage_table", new String[]{"_data"}, "_key_pri = ? AND _key_sec = ?", new String[]{tVar.f26193a.a(), tVar.f26194b}, null, null, null);
        try {
            try {
                byte[] blob = cursorQuery.moveToNext() ? cursorQuery.getBlob(0) : null;
                cursorQuery.close();
                return blob;
            } catch (SQLiteException e7) {
                Object[] objArr = new Object[1];
                String str = Build.TYPE;
                Object obj = tVar;
                if (!str.equals("eng")) {
                    obj = tVar;
                    if (!str.equals("userdebug")) {
                        obj = "<stripped>";
                    }
                }
                objArr[0] = obj;
                SQLiteException sQLiteException = new SQLiteException(String.format("Failed to read from GmmStorage for key %s", objArr), e7);
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(638)).o();
                throw sQLiteException;
            } catch (IllegalStateException e8) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(637)).s("Tried to read %s Record may have exceeded the 2MB SQLite row limit. See b/64893655.  Please upload your gmm_storage.db to the bug!", tVar);
                throw e8;
            }
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ic.i
    public final void c(t tVar) {
        this.f26169c.getWritableDatabase().delete("gmm_storage_table", "_key_pri = ? AND _key_sec = ?", new String[]{tVar.f26193a.a(), tVar.f26194b});
    }
}
