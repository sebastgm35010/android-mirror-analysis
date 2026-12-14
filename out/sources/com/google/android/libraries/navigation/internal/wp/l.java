package com.google.android.libraries.navigation.internal.wp;

import android.content.Context;
import android.database.ContentObserver;
import androidx.annotation.GuardedBy;
import androidx.core.content.PermissionChecker;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("GservicesLoader.class")
    private static l f38835b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38836a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentObserver f38837c;

    private l() {
        this.f38836a = null;
        this.f38837c = null;
    }

    public static l b(Context context) {
        l lVar;
        synchronized (l.class) {
            try {
                if (f38835b == null) {
                    f38835b = PermissionChecker.checkSelfPermission(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new l(context) : new l();
                }
                lVar = f38835b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    static synchronized void d() {
        Context context;
        try {
            l lVar = f38835b;
            if (lVar != null && (context = lVar.f38836a) != null && lVar.f38837c != null) {
                context.getContentResolver().unregisterContentObserver(f38835b.f38837c);
            }
            f38835b = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.wp.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        Context context = this.f38836a;
        if (context != null && !com.google.android.libraries.navigation.internal.mv.a.b(context)) {
            try {
                return (String) g.a(new h() { // from class: com.google.android.libraries.navigation.internal.wp.j
                    @Override // com.google.android.libraries.navigation.internal.wp.h
                    public final Object a() {
                        return com.google.android.libraries.navigation.internal.lz.c.f28647a.a(this.f38833a.f38836a.getContentResolver(), str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException unused) {
            }
        }
        return null;
    }

    private l(Context context) {
        this.f38836a = context;
        k kVar = new k();
        this.f38837c = kVar;
        context.getContentResolver().registerContentObserver(com.google.android.libraries.navigation.internal.lz.d.f28648a, true, kVar);
    }
}
