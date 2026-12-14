package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.ace.hc;
import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.afc.ig;
import com.google.android.libraries.navigation.internal.afc.ik;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends nj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31741a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gi f31742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Iterator f31743c;

    public e(f fVar) {
        this.f31742b = fVar.f31800b.f31801a.p().a();
        this.f31743c = ((com.google.android.libraries.navigation.internal.yc.er) fVar.f31799a).iterator();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final hc next() {
        gi giVar = this.f31742b;
        if (giVar.hasNext()) {
            ik next = ((ig) giVar).next();
            this.f31741a = next.a();
            return (hc) next.getKey();
        }
        if (!this.f31743c.hasNext()) {
            throw new IllegalStateException("Calling next() on an exhausted iterator");
        }
        this.f31741a = 0;
        return (hc) this.f31743c.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f31742b.hasNext() || this.f31743c.hasNext();
    }
}
