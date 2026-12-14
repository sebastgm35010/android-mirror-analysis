package com.google.android.libraries.navigation.internal.fo;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ye.j;
import com.google.android.libraries.navigation.internal.yu.v;
import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.fp.a f24426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.fq.a f24427b;

    public h() {
        com.google.android.libraries.navigation.internal.fp.h hVar = new com.google.android.libraries.navigation.internal.fp.h("unsuccessful-startup", v.f41422b);
        com.google.android.libraries.navigation.internal.fq.a aVar = new com.google.android.libraries.navigation.internal.fq.a();
        int i7 = b.f24413d;
        this.f24427b = aVar;
        this.f24426a = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.fo.e
    public final void a(final Context context) {
        try {
            com.google.android.libraries.navigation.internal.fs.a.a(new Callable() { // from class: com.google.android.libraries.navigation.internal.fo.f
                @Override // java.util.concurrent.Callable
                public final Object call() throws com.google.android.libraries.navigation.internal.fq.b {
                    File file = new File(context.getFilesDir(), this.f24422a.f24427b.f24440a);
                    try {
                        file.delete();
                        return null;
                    } catch (Exception e7) {
                        String strValueOf = String.valueOf(file.getName());
                        throw new com.google.android.libraries.navigation.internal.fq.b("Failed to unset marker file: ".concat(strValueOf), e7, file.getName());
                    }
                }
            });
        } catch (Exception unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) j.f40274b.F((char) 430)).p("Unable to unset marker");
        }
        try {
            if (((Boolean) com.google.android.libraries.navigation.internal.fs.a.a(new Callable() { // from class: com.google.android.libraries.navigation.internal.fo.g
                @Override // java.util.concurrent.Callable
                public final Object call() throws com.google.android.libraries.navigation.internal.fp.b {
                    this.f24424a.f24426a.a(context);
                    return Boolean.TRUE;
                }
            })).booleanValue()) {
                return;
            }
            j.a aVar = j.f40274b;
            new RuntimeException("Unable to reset unsuccessful startup detector");
            ((com.google.android.libraries.navigation.internal.ye.h) aVar.F(428)).o();
        } catch (Exception unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) j.f40274b.F((char) 429)).p("Error resetting unsuccessful startup crashloop counter");
        }
    }
}
