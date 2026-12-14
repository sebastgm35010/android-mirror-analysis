package com.google.android.libraries.navigation.internal.mk;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class am implements cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cx[] f28731a;

    public am(List list) {
        this.f28731a = (cx[]) list.toArray(new cx[list.size()]);
    }

    @Override // com.google.android.libraries.navigation.internal.mk.cx
    public final boolean a(cw cwVar, Object obj, ck ckVar) {
        for (cx cxVar : this.f28731a) {
            if (cxVar.a(cwVar, obj, ckVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.cx
    public final boolean b(cw cwVar, ck ckVar) {
        for (cx cxVar : this.f28731a) {
            if (cxVar.b(cwVar, ckVar)) {
                return true;
            }
        }
        return false;
    }
}
