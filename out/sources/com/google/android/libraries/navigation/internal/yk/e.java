package com.google.android.libraries.navigation.internal.yk;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f40482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yg.b f40483d;

    static {
        EnumMap enumMap = new EnumMap(com.google.android.libraries.navigation.internal.yg.b.class);
        for (com.google.android.libraries.navigation.internal.yg.b bVar : com.google.android.libraries.navigation.internal.yg.b.values()) {
            e[] eVarArr = new e[10];
            for (int i7 = 0; i7 < 10; i7++) {
                eVarArr[i7] = new e(i7, bVar, com.google.android.libraries.navigation.internal.yg.c.f40346a);
            }
            enumMap.put(bVar, eVarArr);
        }
        f40482c = Collections.unmodifiableMap(enumMap);
    }

    public e(int i7, com.google.android.libraries.navigation.internal.yg.b bVar, com.google.android.libraries.navigation.internal.yg.c cVar) {
        super(cVar, i7);
        com.google.android.libraries.navigation.internal.ym.b.c(bVar, "format char");
        this.f40483d = bVar;
        if (cVar.c()) {
            String str = bVar.f40345o;
            return;
        }
        int i8 = bVar.f40342l;
        i8 = cVar.d() ? i8 & 65503 : i8;
        StringBuilder sb = new StringBuilder("%");
        cVar.f(sb);
        sb.append((char) i8);
    }

    @Override // com.google.android.libraries.navigation.internal.yk.c
    public final void a(d dVar, Object obj) {
        dVar.d(obj, this.f40483d, this.f40481b);
    }
}
