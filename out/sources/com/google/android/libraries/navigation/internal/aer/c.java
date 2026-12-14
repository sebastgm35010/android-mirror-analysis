package com.google.android.libraries.navigation.internal.aer;

import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f18396a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final IdentityHashMap f18397c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IdentityHashMap f18398b;

    static {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        f18397c = identityHashMap;
        f18396a = new c(identityHashMap);
    }

    public c(IdentityHashMap identityHashMap) {
        this.f18398b = identityHashMap;
    }

    public final Object a(b bVar) {
        return this.f18398b.get(bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f18398b.size() != cVar.f18398b.size()) {
            return false;
        }
        for (Map.Entry entry : this.f18398b.entrySet()) {
            if (!cVar.f18398b.containsKey(entry.getKey()) || !com.google.android.libraries.navigation.internal.ya.am.a(entry.getValue(), cVar.f18398b.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.f18398b.entrySet()) {
            iHashCode += Arrays.hashCode(new Object[]{entry.getKey(), entry.getValue()});
        }
        return iHashCode;
    }

    public final String toString() {
        return this.f18398b.toString();
    }
}
