package com.google.android.libraries.navigation.internal.mq;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f28998a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f28999b = new WeakHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReferenceQueue f29000c = new ReferenceQueue();

    private final void d() {
        while (true) {
            Reference referencePoll = this.f29000c.poll();
            if (referencePoll == null) {
                return;
            }
            Object objRemove = this.f28999b.remove(referencePoll);
            if (objRemove != null) {
                this.f28998a.remove(objRemove);
            }
        }
    }

    protected abstract Reference a(Object obj, ReferenceQueue referenceQueue);

    public final Object b(Object obj) {
        d();
        Reference reference = (Reference) this.f28998a.get(obj);
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    public final void c(Object obj, Object obj2) {
        d();
        Reference reference = (Reference) this.f28998a.get(obj);
        if (reference != null) {
            this.f28999b.remove(reference);
        }
        Reference referenceA = a(obj2, this.f29000c);
        this.f28998a.put(obj, referenceA);
        this.f28999b.put(referenceA, obj);
    }
}
