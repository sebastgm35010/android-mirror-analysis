package com.google.android.libraries.navigation.internal.de;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
final class p implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Uri f22523f = Uri.parse("content://com.google.settings/partner");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f22524g = {EasyDriveProp.VALUE};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f22525h = {"use_location_for_services"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bl f22527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f22529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f22530e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dd.c f22531i = new com.google.android.libraries.navigation.internal.dd.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f22532j;

    public p(Context context, bl blVar, n nVar, com.google.android.libraries.navigation.internal.ir.e eVar) {
        this.f22526a = context.getApplicationContext();
        this.f22527b = blVar;
        this.f22530e = nVar;
        this.f22532j = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:22:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x004e A[Catch: Exception -> 0x0052, TRY_LEAVE, TryCatch #3 {Exception -> 0x0052, blocks: (B:7:0x0009, B:12:0x002d, B:23:0x004e, B:21:0x004b, B:20:0x0048, B:9:0x001c, B:11:0x0022, B:17:0x0043), top: B:47:0x0009, inners: #0, #1 }] */
    @Override // java.lang.Runnable
    public final void run() {
        int iC;
        int iD;
        int iB;
        if (this.f22529d) {
            if (this.f22528c) {
                try {
                    Cursor cursorA = new com.google.android.libraries.navigation.internal.iq.e(this.f22526a).a(f22523f, f22524g, f22525h);
                    if (cursorA != null) {
                        try {
                            if (cursorA.moveToNext()) {
                                boolean zEquals = "1".equals(cursorA.getString(0));
                                cursorA.close();
                                if (zEquals) {
                                    n nVar = this.f22530e;
                                    iC = nVar.c();
                                    iB = nVar.b();
                                    iD = nVar.d();
                                }
                            } else if (cursorA != null) {
                                cursorA.close();
                            }
                        } catch (Throwable th) {
                            try {
                                cursorA.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } else if (cursorA != null) {
                        cursorA.close();
                    }
                } catch (Exception unused) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 158)).p("Failed to get 'Use Location for Services' setting");
                }
                iC = com.google.android.libraries.navigation.internal.dd.b.f22426e;
                iD = iC;
                iB = iD;
            } else {
                n nVar2 = this.f22530e;
                iC = nVar2.c();
                iB = nVar2.b();
                iD = nVar2.d();
            }
            com.google.android.libraries.navigation.internal.dd.c cVar = this.f22531i;
            boolean zB = cVar.b();
            synchronized (cVar) {
                this.f22531i.f22428a = iC;
                this.f22531i.f22429b = iB;
                this.f22531i.f22430c = iD;
            }
            if (zB && !this.f22531i.b()) {
                this.f22532j.a(new com.google.android.libraries.navigation.internal.di.p(null));
            }
            this.f22532j.a(new com.google.android.libraries.navigation.internal.dd.f(this.f22531i));
            this.f22527b.schedule(this, 5000L, TimeUnit.MILLISECONDS);
        }
    }
}
