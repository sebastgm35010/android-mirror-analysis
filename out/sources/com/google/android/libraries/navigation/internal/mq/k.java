package com.google.android.libraries.navigation.internal.mq;

import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends WeakReference implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f29003b;

    public k(Object obj, Map map) {
        super(obj, l.f29004a);
        this.f29002a = System.identityHashCode(obj);
        this.f29003b = map;
    }

    public final void a() {
        synchronized (this.f29003b) {
            this.f29003b.remove(this);
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof i) && l.b(this, (i) obj);
        }
        return true;
    }

    public final int hashCode() {
        return this.f29002a;
    }
}
