package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.PinConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends com.google.android.libraries.navigation.internal.lr.a {
    @Override // com.google.android.libraries.navigation.internal.lr.b
    public final com.google.android.libraries.navigation.internal.lg.l a() {
        return new com.google.android.libraries.navigation.internal.lg.n(x.b());
    }

    @Override // com.google.android.libraries.navigation.internal.lr.b
    public final com.google.android.libraries.navigation.internal.lg.l b(float f7) {
        return new com.google.android.libraries.navigation.internal.lg.n(new p(x.b(), f7));
    }

    @Override // com.google.android.libraries.navigation.internal.lr.b
    public final com.google.android.libraries.navigation.internal.lg.l c(@NonNull String str) {
        return new com.google.android.libraries.navigation.internal.lg.n(new o(str));
    }

    @Override // com.google.android.libraries.navigation.internal.lr.b
    public final com.google.android.libraries.navigation.internal.lg.l d(@NonNull Bitmap bitmap) {
        return new com.google.android.libraries.navigation.internal.lg.n(new r(bitmap));
    }

    @Override // com.google.android.libraries.navigation.internal.lr.b
    public final com.google.android.libraries.navigation.internal.lg.l e(@NonNull String str) {
        return new com.google.android.libraries.navigation.internal.lg.n(new q(str));
    }

    @Override // com.google.android.libraries.navigation.internal.lr.b
    public final com.google.android.libraries.navigation.internal.lg.l f(@NonNull String str) {
        return new com.google.android.libraries.navigation.internal.lg.n(new t(str));
    }

    @Override // com.google.android.libraries.navigation.internal.lr.b
    public final com.google.android.libraries.navigation.internal.lg.l g(PinConfig pinConfig) {
        return new com.google.android.libraries.navigation.internal.lg.n(new u(pinConfig));
    }

    @Override // com.google.android.libraries.navigation.internal.lr.b
    public final com.google.android.libraries.navigation.internal.lg.l h(int i7) {
        return new com.google.android.libraries.navigation.internal.lg.n(new v(i7));
    }
}
