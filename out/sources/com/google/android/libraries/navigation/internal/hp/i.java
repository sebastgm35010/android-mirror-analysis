package com.google.android.libraries.navigation.internal.hp;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f26041c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.hp.i");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final br f26042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final br f26043b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final br f26044d;

    public i(Context context, Executor executor) {
        this.f26042a = c(context, false, "testdata", executor);
        this.f26044d = c(context, true, "testdata", executor);
        this.f26043b = c(context, false, "cache", executor);
    }

    public static File a(Context context, boolean z6, String str) {
        File dir = null;
        if (!z6 && f.e()) {
            try {
                dir = context.getExternalFilesDir(null);
            } catch (Exception unused) {
            }
            dir = f.b(dir);
        }
        if (dir == null) {
            dir = context.getDir("", 0);
        }
        return new File(dir, str);
    }

    private static br c(Context context, boolean z6, String str, Executor executor) {
        br brVarA = bw.a(new g(context, z6, str));
        executor.execute(new h(brVarA));
        return brVarA;
    }

    public final File b() {
        return (File) this.f26044d.a();
    }
}
