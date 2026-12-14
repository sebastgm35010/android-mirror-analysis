package com.google.android.libraries.navigation.internal.mo;

import android.view.View;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cw;
import com.google.android.libraries.navigation.internal.mk.cx;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.mu.x;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ml.a f28950a;

    public c(com.google.android.libraries.navigation.internal.ml.a aVar) {
        this.f28950a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.cx
    public final boolean a(cw cwVar, Object obj, ck ckVar) {
        if (!(cwVar instanceof a)) {
            return false;
        }
        View view = ckVar.f28817c;
        int iOrdinal = ((a) cwVar).ordinal();
        if (iOrdinal == 0) {
            if (!(view instanceof com.google.android.libraries.navigation.internal.xq.a)) {
                return false;
            }
            if (obj instanceof ap) {
                this.f28950a.d(view, (ap) obj);
                throw null;
            }
            if (obj instanceof Integer) {
                throw null;
            }
            if (obj != null) {
                return false;
            }
            this.f28950a.x(null);
            return false;
        }
        if (iOrdinal == 1) {
            if (!(view instanceof com.google.android.libraries.navigation.internal.xq.a)) {
                return false;
            }
            if (obj instanceof x) {
                this.f28950a.b(view, (x) obj);
                throw null;
            }
            if (obj instanceof Number) {
                ((Number) obj).intValue();
                throw null;
            }
            if (obj != null) {
                return false;
            }
            this.f28950a.w(null);
            return false;
        }
        if (iOrdinal == 2) {
            if (!(view instanceof com.google.android.libraries.navigation.internal.xq.a)) {
                return false;
            }
            if (obj instanceof ap) {
                this.f28950a.d(view, (ap) obj);
                throw null;
            }
            if (obj instanceof Integer) {
                throw null;
            }
            if (obj != null) {
                return false;
            }
            this.f28950a.x(null);
            return false;
        }
        if (iOrdinal != 3 || !(view instanceof com.google.android.libraries.navigation.internal.xq.a)) {
            return false;
        }
        if (obj instanceof ap) {
            this.f28950a.d(view, (ap) obj);
            throw null;
        }
        if (obj instanceof Integer) {
            throw null;
        }
        if (obj != null) {
            return false;
        }
        this.f28950a.x(null);
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.cx
    public final boolean b(cw cwVar, ck ckVar) {
        return false;
    }
}
