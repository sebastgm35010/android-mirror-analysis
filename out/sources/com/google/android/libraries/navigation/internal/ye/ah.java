package com.google.android.libraries.navigation.internal.ye;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ah {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ah f40254c = new ad();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ah f40255d = new ad();

    protected ah() {
    }

    static ah c(ah ahVar, ah ahVar2) {
        ah ahVar3;
        ah ahVar4;
        if (ahVar == null) {
            return ahVar2;
        }
        if (ahVar2 == null || ahVar == (ahVar3 = f40254c) || ahVar2 == (ahVar4 = f40255d)) {
            return ahVar;
        }
        return (ahVar2 == ahVar3 || ahVar == ahVar4) ? ahVar2 : new ae(ahVar, ahVar2);
    }

    protected abstract void a();
}
