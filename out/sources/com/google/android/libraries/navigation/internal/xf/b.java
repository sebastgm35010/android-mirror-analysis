package com.google.android.libraries.navigation.internal.xf;

import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.di;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.google.android.libraries.navigation.internal.wz.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dg f39179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ar f39180b;

    private b(dg dgVar) {
        ar arVar = ar.f15069a;
        di diVar = di.f15213a;
        this.f39180b = ar.f15069a;
        this.f39179a = dgVar;
    }

    public static b b(cy cyVar) {
        return new b(cyVar.z());
    }

    @Override // com.google.android.libraries.navigation.internal.wz.e
    public final /* bridge */ /* synthetic */ Object a(com.google.android.libraries.navigation.internal.wz.d dVar) throws IOException {
        InputStream inputStreamB = c.b(dVar);
        try {
            Object objH = this.f39179a.h(inputStreamB, this.f39180b);
            if (inputStreamB != null) {
                inputStreamB.close();
            }
            return objH;
        } catch (Throwable th) {
            if (inputStreamB != null) {
                try {
                    inputStreamB.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
