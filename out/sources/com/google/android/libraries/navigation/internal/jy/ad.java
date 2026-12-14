package com.google.android.libraries.navigation.internal.jy;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.nj;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class ad implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f27230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f27231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f27232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f27233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f27234e;

    public ad(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5) {
        this.f27230a = aVar;
        this.f27231b = aVar2;
        this.f27232c = aVar3;
        this.f27233d = aVar4;
        this.f27234e = aVar5;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final t a() {
        com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) this.f27230a.a();
        bl blVarA = ((com.google.android.libraries.navigation.internal.mz.b) this.f27231b).a();
        com.google.android.libraries.navigation.internal.hl.v vVar = (com.google.android.libraries.navigation.internal.hl.v) this.f27232c.a();
        final t tVar = new t(bVar, this.f27233d, ((j) this.f27234e).a());
        vVar.d(new Runnable() { // from class: com.google.android.libraries.navigation.internal.jy.ac
            @Override // java.lang.Runnable
            public final void run() {
                ez ezVarD;
                com.google.android.libraries.navigation.internal.mz.i.a();
                t tVar2 = tVar;
                long epochMilli = tVar2.f27275a.g().toEpochMilli() - TimeUnit.MINUTES.toMillis(((com.google.android.libraries.navigation.internal.ig.aa) tVar2.f27276b).a().f16545f);
                ev evVar = new ev();
                i iVar = tVar2.f27277c;
                try {
                    SQLiteDatabase sQLiteDatabaseA = iVar.f27248b.a();
                    try {
                        sQLiteDatabaseA.beginTransaction();
                        try {
                            Cursor cursorQuery = sQLiteDatabaseA.query(true, "userevent3_table", new String[]{"user_account_id"}, "1 = 1", null, null, null, null, null);
                            try {
                                int count = cursorQuery.getCount();
                                ArrayList<String> arrayList = new ArrayList(count);
                                if (count == 0) {
                                    sQLiteDatabaseA.setTransactionSuccessful();
                                    ezVarD = evVar.d();
                                    cursorQuery.close();
                                    sQLiteDatabaseA.endTransaction();
                                    sQLiteDatabaseA.close();
                                } else {
                                    cursorQuery.moveToFirst();
                                    for (long j7 = 0; j7 < count; j7++) {
                                        arrayList.add(cursorQuery.getString(cursorQuery.getColumnIndex("user_account_id")));
                                        cursorQuery.moveToNext();
                                    }
                                    for (String str : arrayList) {
                                        int iDelete = sQLiteDatabaseA.delete("userevent3_table", "user_account_id = ? AND timestamp <= ?", new String[]{str, Long.toString(epochMilli)});
                                        if (iDelete > 0) {
                                            evVar.e(str, Integer.valueOf(iDelete));
                                        }
                                    }
                                    sQLiteDatabaseA.setTransactionSuccessful();
                                    cursorQuery.close();
                                    sQLiteDatabaseA.endTransaction();
                                    sQLiteDatabaseA.close();
                                    ezVarD = evVar.d();
                                }
                            } catch (Throwable th) {
                                if (cursorQuery == null) {
                                    throw th;
                                }
                                try {
                                    cursorQuery.close();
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
                    iVar.f27250d = true;
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 748)).p("FailedEventsDatabase clearExpired failed");
                }
                nj njVarListIterator = ezVarD.entrySet().listIterator();
                while (njVarListIterator.hasNext()) {
                    Map.Entry entry = (Map.Entry) njVarListIterator.next();
                    tVar2.f27278d.b((String) entry.getKey(), new com.google.android.libraries.navigation.internal.jv.f(((Integer) entry.getValue()).intValue(), tVar2.f27275a));
                }
            }
        }, blVarA, com.google.android.libraries.navigation.internal.hl.u.ON_STARTUP_FULLY_COMPLETE);
        return tVar;
    }
}
