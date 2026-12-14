package com.google.android.libraries.navigation.internal.qg;

import android.graphics.Bitmap;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.google.android.libraries.navigation.internal.kd.ak;
import com.google.android.libraries.navigation.internal.kd.al;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class o implements RequestListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.kl.a f33638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w f33639b;

    public o(w wVar, com.google.android.libraries.navigation.internal.kl.a aVar) {
        this.f33638a = aVar;
        this.f33639b = wVar;
    }

    @Override // com.bumptech.glide.request.RequestListener
    public final boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z6) {
        int i7 = w.f33665p;
        if (glideException != null) {
            glideException.getMessage();
        }
        w wVar = this.f33639b;
        final com.google.android.libraries.navigation.internal.kl.a aVar = this.f33638a;
        Objects.requireNonNull(aVar);
        wVar.f33672f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qg.n
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d A[PHI: r6
  0x002d: PHI (r6v2 int) = (r6v1 int), (r6v3 int), (r6v3 int) binds: [B:5:0x0020, B:7:0x0023, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bumptech.glide.request.RequestListener
    public final /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z6) {
        int iA;
        final Bitmap bitmap = (Bitmap) obj;
        com.google.android.libraries.navigation.internal.kb.j jVar = (com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f33639b.f33669c.a()).a(al.f27402w);
        int i7 = i.f33631a[dataSource.ordinal()];
        if (i7 != 1) {
            int i8 = 2;
            if (i7 != 2) {
                i8 = 3;
                if (i7 == 3 || i7 == 4) {
                    iA = ak.a(i8);
                } else {
                    iA = ak.a(4);
                }
            } else {
                iA = ak.a(i8);
            }
        } else {
            iA = ak.a(1);
        }
        jVar.b(iA);
        w wVar = this.f33639b;
        wVar.f33672f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qg.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f33635a.f33638a.a(bitmap);
            }
        });
        return true;
    }
}
