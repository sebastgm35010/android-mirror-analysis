package com.google.android.libraries.navigation.internal.pt;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class au implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f32843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f32845c = new HashSet();

    public au(Map map, int i7) {
        this.f32843a = map;
        this.f32844b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.r
    public final boolean a(com.google.android.libraries.navigation.internal.ny.f fVar, q qVar, p pVar) {
        r rVar = (r) this.f32843a.get(fVar);
        if (rVar == null) {
            return false;
        }
        if (this.f32845c.contains(fVar)) {
            if (rVar.a(fVar, qVar, pVar)) {
                return true;
            }
            this.f32845c.remove(fVar);
            return false;
        }
        Set set = this.f32845c;
        if (set.size() >= this.f32844b || !rVar.a(fVar, qVar, pVar)) {
            return false;
        }
        this.f32845c.add(fVar);
        return true;
    }
}
