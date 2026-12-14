package com.google.android.libraries.navigation.internal.jy;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.nk;

/* JADX INFO: loaded from: classes4.dex */
final class k implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final o f27254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ l f27255b;

    public k(l lVar, o oVar) {
        this.f27255b = lVar;
        this.f27254a = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        com.google.android.libraries.navigation.internal.mz.i.a();
        t tVar = this.f27255b.f27256a;
        if (tVar.f27277c.f27250d) {
            i iVar2 = tVar.f27277c;
            if (!iVar2.f27251e.getAndSet(true)) {
                try {
                    SQLiteDatabase sQLiteDatabaseA = iVar2.f27248b.a();
                    try {
                        sQLiteDatabaseA.beginTransaction();
                        try {
                            i.d(sQLiteDatabaseA);
                            sQLiteDatabaseA.setTransactionSuccessful();
                            iVar2.f27250d = false;
                            sQLiteDatabaseA.endTransaction();
                            sQLiteDatabaseA.close();
                        } catch (Throwable th) {
                            sQLiteDatabaseA.endTransaction();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        if (sQLiteDatabaseA != null) {
                            try {
                                sQLiteDatabaseA.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (Exception unused) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 749)).p("Exception while trying to reset ue3 db, won't try again");
                }
            }
        }
        if (tVar.f27277c.f27250d) {
            return;
        }
        o oVar2 = this.f27254a;
        i iVar3 = tVar.f27277c;
        boolean z6 = iVar3.f27250d;
        b bVar = (b) oVar2;
        com.google.android.libraries.navigation.internal.fz.h hVar = bVar.f27235a;
        er erVar = bVar.f27236b;
        if (!z6) {
            try {
                SQLiteDatabase sQLiteDatabaseA2 = iVar3.f27248b.a();
                try {
                    sQLiteDatabaseA2.beginTransaction();
                    try {
                        nk it = erVar.iterator();
                        while (it.hasNext()) {
                            com.google.android.libraries.navigation.internal.jv.c cVar = (com.google.android.libraries.navigation.internal.jv.c) it.next();
                            long epochMilli = iVar3.f27249c.g().toEpochMilli() - (iVar3.f27249c.c() - cVar.f27014c);
                            String strB = i.b(hVar);
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("user_account_id", strB);
                            contentValues.put("ue3", cVar.e().m());
                            contentValues.put("timestamp", Long.valueOf(epochMilli));
                            sQLiteDatabaseA2.insert("userevent3_table", null, contentValues);
                        }
                        sQLiteDatabaseA2.setTransactionSuccessful();
                        sQLiteDatabaseA2.endTransaction();
                        sQLiteDatabaseA2.close();
                    } catch (Throwable th4) {
                        sQLiteDatabaseA2.endTransaction();
                        throw th4;
                    }
                } catch (Throwable th5) {
                    if (sQLiteDatabaseA2 != null) {
                        try {
                            sQLiteDatabaseA2.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                    }
                    throw th5;
                }
            } catch (Exception unused2) {
                iVar3.f27250d = true;
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 750)).p("FailedEventsDatabase saveEvents failed");
            }
        }
        erVar.size();
        if (hVar.b()) {
            return;
        }
        hVar.d();
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        com.google.android.libraries.navigation.internal.fz.h hVar = ((b) this.f27254a).f27235a;
        if (hVar.g()) {
            this.f27255b.e(hVar);
        } else {
            this.f27255b.d();
        }
    }
}
