package com.google.android.libraries.navigation.internal.fi;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import com.google.android.libraries.navigation.internal.ps.z;
import com.google.android.libraries.navigation.internal.qg.d;
import com.google.android.libraries.navigation.internal.qh.e;
import com.google.android.libraries.navigation.internal.qh.f;
import com.google.android.libraries.navigation.internal.qh.g;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.aq;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f24398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f24399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.fh.b f24400c;

    public a(com.google.android.libraries.navigation.internal.fh.b bVar, an anVar, com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f24398a = new d(aVar);
        this.f24400c = bVar;
        this.f24399b = (e) anVar.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.qh.f
    public final Bitmap a(g gVar, Bitmap[] bitmapArr, Rect rect) {
        int length;
        Bitmap bitmapDecodeByteArray;
        Bitmap bitmap;
        com.google.android.libraries.navigation.internal.qh.a aVar = (com.google.android.libraries.navigation.internal.qh.a) gVar;
        Bitmap[] bitmapArr2 = new Bitmap[aVar.f33708a.size()];
        for (int i7 = 0; i7 < aVar.f33708a.size(); i7++) {
            z zVar = (z) aVar.f33708a.get(i7);
            if (bitmapArr == null || (bitmap = bitmapArr[i7]) == null) {
                String strF = zVar.f();
                byte[] bArrG = zVar.g();
                if (!aq.c(strF) || (bArrG != null && bArrG.length != 0)) {
                    if (bArrG == null || bArrG.length == 0) {
                        bArrG = this.f24400c.a();
                    }
                    if (bArrG == null || (length = bArrG.length) == 0 || (bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrG, 0, length)) == null) {
                        return null;
                    }
                    bitmapArr2[i7] = bitmapDecodeByteArray;
                }
            } else {
                bitmapArr2[i7] = bitmap;
            }
        }
        return this.f24398a.a(bitmapArr2, gVar, rect);
    }

    @Override // com.google.android.libraries.navigation.internal.qh.f
    public final boolean b(String str, Integer num, com.google.android.libraries.navigation.internal.ps.aq aqVar) {
        d(str);
        if (this.f24399b == null || aqVar == null || num == null) {
            return false;
        }
        d("paint-parameters-epoch-".concat(num.toString()));
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.qh.b
    public final void c(String str) {
        this.f24400c.a();
    }

    public final void d(String str) {
        this.f24400c.b();
    }
}
