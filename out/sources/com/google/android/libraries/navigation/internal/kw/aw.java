package com.google.android.libraries.navigation.internal.kw;

import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aq f28008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final com.google.android.libraries.navigation.internal.ku.d[] f28009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28011d;

    protected aw(aq aqVar, @Nullable com.google.android.libraries.navigation.internal.ku.d[] dVarArr, boolean z6, int i7) {
        this.f28008a = aqVar;
        this.f28009b = dVarArr;
        this.f28010c = z6;
        this.f28011d = i7;
    }

    @Nullable
    public final ao a() {
        return this.f28008a.f27994b;
    }

    protected abstract void b(com.google.android.libraries.navigation.internal.kv.b bVar, com.google.android.libraries.navigation.internal.lw.r rVar) throws RemoteException;
}
