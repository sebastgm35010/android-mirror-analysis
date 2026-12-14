package com.google.android.libraries.navigation.internal.gb;

import com.google.android.libraries.navigation.internal.afc.em;
import com.google.android.libraries.navigation.internal.afc.ep;
import com.google.android.libraries.navigation.internal.afc.eq;
import com.google.android.libraries.navigation.internal.afc.et;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f24679a;

    public i(et etVar) {
        this.f24679a = ((eq) etVar.d()).aT();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final j next() {
        ep next = ((em) this.f24679a).next();
        return new j(next.getKey(), next.getValue());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f24679a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
