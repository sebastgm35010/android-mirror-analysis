package com.google.android.libraries.navigation.internal.ol;

import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.geo.mapcore.api.model.z;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f30039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z f30040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f30041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f30042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f30043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f30044f;

    public a() {
        this.f30044f = e.f30068a;
    }

    public final d a() {
        return new d(this.f30039a, this.f30041c, this.f30042d, this.f30043e, this.f30044f);
    }

    public final void b(d dVar) {
        this.f30039a = dVar.f30060i;
        this.f30040b = dVar.f30061j;
        this.f30041c = dVar.f30062k;
        this.f30042d = dVar.f30063l;
        this.f30043e = dVar.f30064m;
        this.f30044f = dVar.f30065n;
    }

    public final void c(int i7, Object obj) {
        if (obj != null) {
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            if (i8 == 0) {
                e((z) obj);
                return;
            }
            if (i8 == 1) {
                this.f30041c = ((Float) obj).floatValue();
                return;
            }
            if (i8 == 2) {
                this.f30042d = ((Float) obj).floatValue();
            } else if (i8 == 3) {
                this.f30043e = ((Float) obj).floatValue();
            } else {
                if (i8 != 4) {
                    throw new IllegalArgumentException("Invalid camera position property ".concat(b.a(i7)));
                }
                this.f30044f = (e) obj;
            }
        }
    }

    public final void d(r rVar) {
        this.f30039a = rVar;
        this.f30040b = com.google.android.libraries.geo.mapcore.api.model.h.c(rVar);
    }

    public final void e(z zVar) {
        this.f30040b = zVar;
        this.f30039a = com.google.android.libraries.geo.mapcore.api.model.h.a(zVar);
    }

    public a(d dVar) {
        this.f30044f = e.f30068a;
        this.f30039a = dVar.f30060i;
        this.f30040b = dVar.f30061j;
        this.f30041c = dVar.f30062k;
        this.f30042d = dVar.f30063l;
        this.f30043e = dVar.f30064m;
        this.f30044f = dVar.f30065n;
    }
}
