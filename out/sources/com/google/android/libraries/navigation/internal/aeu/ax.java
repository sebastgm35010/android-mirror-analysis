package com.google.android.libraries.navigation.internal.aeu;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f18558a = Collections.newSetFromMap(new IdentityHashMap());

    protected abstract void a();

    protected abstract void b();

    public final void c(Object obj, boolean z6) {
        int size = this.f18558a.size();
        if (z6) {
            this.f18558a.add(obj);
            if (size == 0) {
                a();
                return;
            }
            return;
        }
        if (this.f18558a.remove(obj) && size == 1) {
            b();
        }
    }
}
