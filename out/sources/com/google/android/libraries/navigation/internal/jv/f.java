package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.yu.at;
import com.google.android.libraries.navigation.internal.yu.au;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27027a;

    public f(int i7, com.google.android.libraries.navigation.internal.mb.b bVar) {
        super(bVar.c());
        this.f27027a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.jv.g
    public final synchronized void y(at atVar) {
        try {
            super.y(atVar);
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            int i7 = this.f27027a;
            au auVar = (au) atVar.f15117b;
            au auVar2 = au.f41011a;
            auVar.f41013b |= 524288;
            auVar.f41028q = i7;
        } catch (Throwable th) {
            throw th;
        }
    }
}
