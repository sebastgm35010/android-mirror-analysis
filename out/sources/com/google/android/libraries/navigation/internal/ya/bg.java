package com.google.android.libraries.navigation.internal.ya;

import com.mapbox.search.result.SearchAddress;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class bg implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CharSequence f39464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bj f39465b;

    public bg(bj bjVar, CharSequence charSequence) {
        this.f39464a = charSequence;
        this.f39465b = bjVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f39465b.h(this.f39464a);
    }

    public final String toString() {
        ah ahVar = new ah(SearchAddress.SEPARATOR);
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        StringBuilder sbG = ahVar.g(sb, this);
        sbG.append(']');
        return sbG.toString();
    }
}
