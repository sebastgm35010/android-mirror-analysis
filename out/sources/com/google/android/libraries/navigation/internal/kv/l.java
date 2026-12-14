package com.google.android.libraries.navigation.internal.kv;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class l extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public final ac f27920a;

    /* JADX WARN: Illegal instructions before constructor call */
    public l(@NonNull ac acVar) {
        int i7 = acVar.f27911e;
        String str = acVar.f27912f;
        super(i7 + ": " + (str == null ? "" : str));
        this.f27920a = acVar;
    }
}
