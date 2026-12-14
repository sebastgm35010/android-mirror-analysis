package com.google.android.libraries.navigation.internal.sy;

import android.app.Application;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f36330a;

    public w(Application application, Executor executor, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.gk.d dVar) {
        final k kVar = new k(executor, bVar, dVar, application.getDir("tts-cache", 0).getAbsolutePath(), dVar.O().f17376k > 0 ? dVar.O().f17376k : 52428800L, dVar.O().f17377l > 0 ? dVar.O().f17377l : 1000);
        executor.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sy.i
            @Override // java.lang.Runnable
            public final void run() {
                kVar.d();
            }
        });
        this.f36330a = kVar;
    }

    static String b(v vVar) {
        g gVar = (g) vVar;
        String strA = gVar.f36278e != 0 ? u.a(1) : "";
        String str = gVar.f36277d;
        return Integer.toString(str.isEmpty() ? Arrays.hashCode(new Object[]{gVar.f36274a, gVar.f36275b, Integer.valueOf(gVar.f36276c), strA}) : Arrays.hashCode(new Object[]{gVar.f36274a, gVar.f36275b, Integer.valueOf(gVar.f36276c), strA, str}));
    }

    public final File a(v vVar) {
        String strA;
        k kVar = this.f36330a;
        String strB = b(vVar);
        if (!kVar.f(strB) || (strA = this.f36330a.a(strB)) == null) {
            return null;
        }
        return new File(strA);
    }
}
