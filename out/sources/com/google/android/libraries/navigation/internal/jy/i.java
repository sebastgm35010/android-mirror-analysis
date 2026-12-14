package com.google.android.libraries.navigation.internal.jy;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f27247a = {"_id", "user_account_id", "ue3", "timestamp"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hk.b f27248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f27249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f27250d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f27251e = new AtomicBoolean(false);

    public i(Context context, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f27249c = bVar;
        this.f27248b = new g(context);
    }

    public static String b(com.google.android.libraries.navigation.internal.fz.h hVar) {
        return hVar.b() ? "" : hVar.d();
    }

    public static void c(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table userevent3_table(_id integer primary key autoincrement, user_account_id text not null, ue3 blob not null, timestamp bigint not null); ");
        sQLiteDatabase.execSQL("create index account_timestamp_idx on userevent3_table(user_account_id, timestamp);");
    }

    public static void d(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS userevent3_table;");
        c(sQLiteDatabase);
    }

    public final er a(com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        com.google.android.libraries.navigation.internal.jv.o oVar;
        if (this.f27250d) {
            int i7 = er.f39868d;
            return lr.f40142a;
        }
        em emVar = new em();
        try {
            SQLiteDatabase sQLiteDatabaseA = this.f27248b.a();
            try {
                sQLiteDatabaseA.beginTransaction();
                try {
                    Cursor cursor = (Cursor) aaVar.a(sQLiteDatabaseA);
                    try {
                        int count = cursor.getCount();
                        ArrayList arrayList = new ArrayList(count);
                        if (count == 0) {
                            sQLiteDatabaseA.setTransactionSuccessful();
                            er erVarG = emVar.g();
                            cursor.close();
                            sQLiteDatabaseA.endTransaction();
                            sQLiteDatabaseA.close();
                            return erVarG;
                        }
                        cursor.moveToFirst();
                        for (long j7 = 0; j7 < count; j7++) {
                            int i8 = cursor.getInt(cursor.getColumnIndex("_id"));
                            String string = cursor.getString(cursor.getColumnIndex("user_account_id"));
                            byte[] blob = cursor.getBlob(cursor.getColumnIndex("ue3"));
                            long j8 = cursor.getLong(cursor.getColumnIndex("timestamp"));
                            lc lcVar = (lc) com.google.android.libraries.navigation.internal.ht.a.a(blob, (dg) lc.f17489a.H(7));
                            if (lcVar != null) {
                                long jC = this.f27249c.c();
                                oVar = new com.google.android.libraries.navigation.internal.jv.o(lcVar, jC, jC - (this.f27249c.g().toEpochMilli() - j8));
                                String str = lcVar.f17494e;
                                if (!str.isEmpty()) {
                                    oVar.h(str);
                                }
                            } else {
                                ht.d("message=gmm.UserEvent3");
                                oVar = null;
                            }
                            an anVarH = an.h(oVar);
                            arrayList.add(Integer.toString(i8));
                            if (anVarH.g()) {
                                emVar.h(new a(string, (com.google.android.libraries.navigation.internal.jv.c) anVarH.c()));
                            }
                            cursor.moveToNext();
                        }
                        StringBuilder sb = new StringBuilder("_id = ? ");
                        for (int i9 = 1; i9 < arrayList.size(); i9++) {
                            sb.append(" OR _id = ? ");
                        }
                        sQLiteDatabaseA.delete("userevent3_table", sb.toString(), (String[]) arrayList.toArray(new String[0]));
                        sQLiteDatabaseA.setTransactionSuccessful();
                        cursor.close();
                        sQLiteDatabaseA.endTransaction();
                        sQLiteDatabaseA.close();
                        return emVar.g();
                    } catch (Throwable th) {
                        if (cursor == null) {
                            throw th;
                        }
                        try {
                            cursor.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    sQLiteDatabaseA.endTransaction();
                    throw th3;
                }
            } catch (Throwable th4) {
                if (sQLiteDatabaseA == null) {
                    throw th4;
                }
                try {
                    sQLiteDatabaseA.close();
                    throw th4;
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                    throw th4;
                }
            }
        } catch (Exception unused) {
            this.f27250d = true;
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 747)).p("FailedEventsDatabase recoverFreshEvents failed");
        }
    }
}
