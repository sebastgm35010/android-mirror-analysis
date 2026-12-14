package com.google.android.libraries.navigation.internal.wk;

import com.google.android.libraries.navigation.internal.mu.x;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumMap f38710a = new EnumMap(a.class);

    public d(b bVar) {
        for (a aVar : a.values()) {
            EnumMap enumMap = new EnumMap(c.class);
            for (c cVar : c.values()) {
                enumMap.put(cVar, (x) ((EnumMap) bVar.f38706a.get(aVar)).get(cVar));
            }
            this.f38710a.put(aVar, enumMap);
        }
    }

    public final x a(a aVar, c cVar) {
        return (x) ((EnumMap) this.f38710a.get(aVar)).get(cVar);
    }
}
