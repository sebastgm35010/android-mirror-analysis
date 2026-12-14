package com.umeng.commonsdk.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f46881b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f46882a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f46883c;

    private b(Context context) {
        this.f46882a = context;
        this.f46883c = new c(context);
    }

    public static synchronized b a(Context context) {
        try {
            if (f46881b == null) {
                f46881b = new b(context.getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f46881b;
    }

    public c a() {
        return this.f46883c;
    }
}
