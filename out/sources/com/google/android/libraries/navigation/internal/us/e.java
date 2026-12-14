package com.google.android.libraries.navigation.internal.us;

import android.content.Context;
import android.text.Spanned;
import com.google.android.libraries.navigation.internal.aco.da;

/* JADX INFO: loaded from: classes4.dex */
public class e implements com.google.android.libraries.navigation.internal.ur.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Spanned f37773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Spanned f37774b;

    public e(int i7, Context context, boolean z6, boolean z7, boolean z8, String str, Spanned spanned, Spanned spanned2, com.google.android.libraries.navigation.internal.ur.c.a aVar, da daVar) {
        this.f37773a = spanned;
        this.f37774b = spanned2;
    }

    @Override // com.google.android.libraries.navigation.internal.ur.c
    public Spanned a() {
        return this.f37774b;
    }

    @Override // com.google.android.libraries.navigation.internal.ur.c
    public Spanned b() {
        return this.f37773a;
    }

    @Override // com.google.android.libraries.navigation.internal.ur.c
    public void c(Spanned spanned) {
        this.f37774b = spanned;
    }

    @Override // com.google.android.libraries.navigation.internal.ur.c
    public void d(Spanned spanned) {
        this.f37773a = spanned;
    }
}
