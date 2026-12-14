package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SQLiteOpenHelper f46393b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Context f46394d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicInteger f46395a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SQLiteDatabase f46396c;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final i f46397a = new i();

        private a() {
        }
    }

    public static i a(Context context) {
        if (f46394d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            f46394d = applicationContext;
            f46393b = h.a(applicationContext);
        }
        return a.f46397a;
    }

    public synchronized void b() {
        try {
            if (this.f46395a.decrementAndGet() == 0) {
                this.f46396c.close();
            }
        } catch (Throwable unused) {
        }
    }

    private i() {
        this.f46395a = new AtomicInteger();
    }

    public synchronized SQLiteDatabase a() {
        try {
            if (this.f46395a.incrementAndGet() == 1) {
                this.f46396c = f46393b.getWritableDatabase();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f46396c;
    }
}
