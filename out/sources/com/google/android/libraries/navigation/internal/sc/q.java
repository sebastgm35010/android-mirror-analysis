package com.google.android.libraries.navigation.internal.sc;

import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f35283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bl f35284b;

    public q(v vVar, bl blVar) {
        this.f35283a = vVar;
        this.f35284b = blVar;
    }

    public final bh a(ab abVar) {
        if (abVar.o() == null) {
            return this.f35283a.a().a(abVar);
        }
        bh bhVarA = this.f35283a.a().a(abVar);
        Long lO = abVar.o();
        Objects.requireNonNull(lO);
        return ax.k(bhVarA, lO.longValue(), TimeUnit.MILLISECONDS, this.f35284b);
    }
}
