package com.google.android.libraries.navigation.internal.kz;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ab extends k implements com.google.android.libraries.navigation.internal.kv.i {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private static volatile Executor f28092t;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Set f28093s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    private final Account f28094u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected ab(Context context, Looper looper, int i7, p pVar, com.google.android.libraries.navigation.internal.kw.r rVar, com.google.android.libraries.navigation.internal.kw.au auVar) {
        super(context, looper, ad.f28104d, com.google.android.libraries.navigation.internal.ku.h.f27870a, i7, new z(rVar), new aa(auVar), pVar.f28216e);
        synchronized (ad.f28102b) {
            try {
                if (ad.f28104d == null) {
                    ad.f28104d = new ag(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f28094u = pVar.f28212a;
        Set set = pVar.f28214c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((com.google.android.libraries.navigation.internal.kv.aa) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f28093s = set;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    public final com.google.android.libraries.navigation.internal.ku.d[] B() {
        return new com.google.android.libraries.navigation.internal.ku.d[0];
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    @Nullable
    protected final void D() {
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    @Nullable
    public final Account I() {
        return this.f28094u;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k, com.google.android.libraries.navigation.internal.kv.i
    public int a() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.kv.i
    @NonNull
    public final Set g() {
        return n() ? this.f28093s : Collections.emptySet();
    }
}
