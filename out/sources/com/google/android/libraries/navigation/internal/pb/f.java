package com.google.android.libraries.navigation.internal.pb;

import com.google.android.libraries.navigation.internal.abv.h;
import com.google.android.libraries.navigation.internal.abv.j;
import com.google.android.libraries.navigation.internal.yc.em;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f31053a;

    public f(List list) {
        this.f31053a = list;
    }

    public static f a(j jVar) {
        em emVar = new em();
        if (jVar != null) {
            int size = jVar.f11153b.size();
            for (int i7 = 0; i7 < size; i7++) {
                d dVarB = d.b((h) jVar.f11153b.get(i7));
                if (dVarB != null) {
                    emVar.h(dVarB);
                }
            }
        }
        return new f(emVar.g());
    }
}
