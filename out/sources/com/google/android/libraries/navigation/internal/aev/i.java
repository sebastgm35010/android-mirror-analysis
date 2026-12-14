package com.google.android.libraries.navigation.internal.aev;

import com.google.android.libraries.navigation.internal.aer.ar;
import com.google.android.libraries.navigation.internal.aer.ax;
import com.google.android.libraries.navigation.internal.aer.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected ax f18886k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicInteger f18887l;

    public i(ar arVar) {
        super(arVar);
        this.f18887l = new AtomicInteger(new Random().nextInt());
        this.f18886k = new g();
    }

    private final void i(r rVar, ax axVar) {
        if (rVar == this.f18882j && axVar.equals(this.f18886k)) {
            return;
        }
        this.f18879g.f(rVar, axVar);
        this.f18882j = rVar;
        this.f18886k = axVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aev.f
    protected final void g() {
        ArrayList arrayList = new ArrayList();
        for (d dVar : f()) {
            if (dVar.f18872c == r.READY) {
                arrayList.add(dVar);
            }
        }
        if (!arrayList.isEmpty()) {
            i(r.READY, h(arrayList));
            return;
        }
        Iterator it = f().iterator();
        while (it.hasNext()) {
            r rVar = ((d) it.next()).f18872c;
            r rVar2 = r.CONNECTING;
            if (rVar == rVar2 || rVar == r.IDLE) {
                i(rVar2, new g());
                return;
            }
        }
        i(r.TRANSIENT_FAILURE, h(f()));
    }

    protected final ax h(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((d) it.next()).f18873d);
        }
        return new h(arrayList, this.f18887l);
    }
}
