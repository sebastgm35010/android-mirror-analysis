package com.google.android.libraries.navigation.internal.gb;

import com.google.android.libraries.navigation.internal.kd.al;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile f f24718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f24719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f24720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f24721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.wo.b f24722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final n f24724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f24725h;

    public o(int i7, f fVar, n nVar, String str) {
        this.f24720c = new ArrayList();
        this.f24723f = false;
        this.f24719b = i7;
        this.f24724g = nVar;
        if (fVar != null) {
            this.f24721d = fVar;
        } else {
            this.f24721d = f24718a;
        }
        if (str.isEmpty()) {
            this.f24722e = com.google.android.libraries.navigation.internal.wo.b.e(nVar);
        } else {
            this.f24722e = com.google.android.libraries.navigation.internal.wo.b.a(com.google.android.libraries.navigation.internal.wo.b.a(com.google.android.libraries.navigation.internal.wo.b.e(nVar), com.google.android.libraries.navigation.internal.wo.b.d(": ")), com.google.android.libraries.navigation.internal.wo.b.d(str));
        }
        com.google.android.libraries.navigation.internal.kc.a aVar = fVar == null ? null : fVar.f24643c;
        if (aVar == null || !nVar.f24717n) {
            this.f24725h = null;
        } else {
            this.f24725h = b.a(nVar.f24716m, n.ALL_OBJECT_POOL.f24716m, al.f27400u, al.f27401v, aVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final synchronized String a() {
        return "size: " + this.f24720c.size();
    }

    protected final synchronized int b(List list, float f7) {
        int size;
        int i7;
        try {
            size = list.size();
            float f8 = size;
            while (true) {
                i7 = (int) (f7 * f8);
                if (list.size() <= i7) {
                    break;
                }
                list.remove(list.size() - 1);
            }
            if (this.f24723f && this.f24720c.isEmpty()) {
                f fVar = this.f24721d;
                if (fVar != null) {
                    fVar.e(this);
                }
                this.f24723f = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return size - i7;
    }

    public final synchronized Object c() {
        int size;
        try {
            size = this.f24720c.size();
            a aVar = this.f24725h;
            if (aVar != null && this.f24724g.f24717n) {
                if (size != 0) {
                    aVar.a();
                } else {
                    aVar.b();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return size == 0 ? d() : this.f24720c.remove(size - 1);
    }

    protected abstract Object d();

    public final synchronized void e() {
        h(0.0f);
    }

    protected final synchronized void f(List list, Object obj) {
        f fVar;
        try {
            if (!this.f24723f && (fVar = this.f24721d) != null) {
                fVar.c(this, this.f24722e);
                this.f24723f = true;
            }
            list.add(obj);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void g(Object obj) {
        if (this.f24720c.size() >= this.f24719b) {
            return;
        }
        f(this.f24720c, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final synchronized void h(float f7) {
        b(this.f24720c, f7);
    }

    public final synchronized String toString() {
        return "ObjectPool[name: " + this.f24722e.f38794a + "; " + this.f24720c.size() + "/" + this.f24719b + "]";
    }

    public o(int i7, String str) {
        this(i7, null, n.OTHER, str);
    }
}
