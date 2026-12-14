package com.google.android.libraries.navigation.internal.xf;

import android.net.Uri;
import android.os.Process;
import com.google.android.libraries.navigation.internal.adh.cy;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements com.google.android.libraries.navigation.internal.wz.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.xb.a[] f39182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cy f39183b;

    public e(cy cyVar) {
        this.f39183b = cyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wz.e
    public final /* bridge */ /* synthetic */ Object a(com.google.android.libraries.navigation.internal.wz.d dVar) throws IOException {
        String str = ".mobstore_tmp-" + Process.myPid() + "-" + Thread.currentThread().getId() + "-" + System.currentTimeMillis() + "-" + d.f39181a.getAndIncrement();
        Uri uri = dVar.f39139e;
        Uri uriBuild = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(str)).build();
        List listA = dVar.a(dVar.f39135a.j(uriBuild));
        com.google.android.libraries.navigation.internal.xb.a[] aVarArr = this.f39182a;
        if (aVarArr != null) {
            for (int i7 = 0; i7 <= 0; i7++) {
                aVarArr[i7].b(listA);
            }
        }
        try {
            OutputStream outputStream = (OutputStream) listA.get(0);
            try {
                this.f39183b.l(outputStream);
                com.google.android.libraries.navigation.internal.xb.a[] aVarArr2 = this.f39182a;
                if (aVarArr2 != null) {
                    for (int i8 = 0; i8 <= 0; i8++) {
                        aVarArr2[i8].a();
                    }
                }
                if (outputStream != null) {
                    outputStream.close();
                }
                dVar.f39135a.g(uriBuild, dVar.f39139e);
                return null;
            } catch (Throwable th) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e7) {
            try {
                dVar.f39135a.k(uriBuild);
            } catch (FileNotFoundException unused) {
            }
            if (e7 instanceof IOException) {
                throw ((IOException) e7);
            }
            throw new IOException(e7);
        }
    }
}
