package com.google.android.libraries.navigation.internal.ya;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class af extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ah f39433a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(ah ahVar, ah ahVar2) {
        super(ahVar2);
        this.f39433a = ahVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.ah
    public final ah b() {
        throw new UnsupportedOperationException("already specified skipNulls");
    }

    @Override // com.google.android.libraries.navigation.internal.ya.ah
    public final void c(Appendable appendable, Iterator it) throws IOException {
        ar.r(appendable, "appendable");
        ar.r(it, "parts");
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                appendable.append(this.f39433a.a(next));
                break;
            }
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            if (next2 != null) {
                appendable.append(this.f39433a.f39436c);
                appendable.append(this.f39433a.a(next2));
            }
        }
    }
}
