package com.google.android.libraries.navigation.internal.mq;

/* JADX INFO: loaded from: classes4.dex */
final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f29001a;

    public final void a() {
        this.f29001a = null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof i) && l.b(this, (i) obj);
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.mq.i
    public final Object get() {
        return this.f29001a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f29001a);
    }
}
