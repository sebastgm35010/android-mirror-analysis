package com.google.android.libraries.navigation.internal.sc;

import com.google.android.libraries.navigation.internal.bs.bd;

/* JADX INFO: loaded from: classes4.dex */
public abstract class aa {
    public abstract ab a();

    public abstract void b(boolean z6);

    public abstract void c(boolean z6);

    public final ab d() {
        bd bdVarA;
        ab abVarA = a();
        if (abVarA.a() == null || abVarA.h() == null || (bdVarA = abVarA.a()) == null || bdVarA.S == null || abVarA.m() == null) {
            return abVarA;
        }
        throw new IllegalArgumentException();
    }
}
