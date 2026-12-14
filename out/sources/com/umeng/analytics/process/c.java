package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f46608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, a> f46609b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f46610c;

    private c() {
    }

    static c a(Context context) {
        if (f46608a == null) {
            synchronized (c.class) {
                try {
                    if (f46608a == null) {
                        f46608a = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c cVar = f46608a;
        cVar.f46610c = context;
        return cVar;
    }

    private a c(String str) {
        if (this.f46609b.get(str) != null) {
            return this.f46609b.get(str);
        }
        a aVarA = a.a(this.f46610c, str);
        this.f46609b.put(str, aVarA);
        return aVarA;
    }

    synchronized void b(String str) {
        c(str).b();
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AtomicInteger f46611a = new AtomicInteger();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SQLiteOpenHelper f46612b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private SQLiteDatabase f46613c;

        private a() {
        }

        static a a(Context context, String str) {
            Context appContext = UMGlobalContext.getAppContext(context);
            a aVar = new a();
            aVar.f46612b = b.a(appContext, str);
            return aVar;
        }

        synchronized void b() {
            try {
                if (this.f46611a.decrementAndGet() == 0) {
                    this.f46613c.close();
                }
            } catch (Throwable unused) {
            }
        }

        synchronized SQLiteDatabase a() {
            try {
                if (this.f46611a.incrementAndGet() == 1) {
                    this.f46613c = this.f46612b.getWritableDatabase();
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f46613c;
        }
    }

    synchronized SQLiteDatabase a(String str) {
        return c(str).a();
    }
}
