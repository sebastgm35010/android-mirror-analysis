package com.google.android.libraries.navigation.internal.qi;

import com.google.android.libraries.navigation.internal.hm.x;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.ya.aa;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Reference f33725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ k f33726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Reference f33727c;

    public f(k kVar) {
        this.f33726b = kVar;
    }

    private static final Object e(Reference reference) {
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    protected abstract aa a(Object obj);

    protected abstract Object b();

    public Object c() {
        Object objE = e(this.f33725a);
        if (objE != null) {
            return objE;
        }
        synchronized (this) {
            try {
                Object objE2 = e(this.f33725a);
                if (objE2 != null) {
                    return objE2;
                }
                Object objB = b();
                if (objB == null) {
                    return null;
                }
                this.f33725a = new SoftReference(objB);
                return objB;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final ah d(x xVar) {
        synchronized (this) {
            try {
                aa aaVarA = (aa) e(this.f33727c);
                if (aaVarA == null) {
                    Object objC = c();
                    aaVarA = objC == null ? null : a(objC);
                    this.f33727c = aaVarA == null ? null : new SoftReference(aaVarA);
                }
                if (aaVarA != null) {
                    return (ah) aaVarA.a(xVar);
                }
                this.f33726b.l();
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
