package com.google.android.libraries.navigation.internal.js;

import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yw.d;
import com.google.android.libraries.navigation.internal.yw.f;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26936a;

    public c(d dVar) {
        ar.q(dVar);
        f fVar = dVar.f42062c;
        String strD = a.d(fVar == null ? f.f42065a : fVar);
        if ((dVar.f42061b & 2) != 0) {
            strD = strD + ":" + dVar.f42063d;
        }
        this.f26936a = strD;
    }

    public static an b(String str) {
        return an.h(a.a(str)).b(new aa() { // from class: com.google.android.libraries.navigation.internal.js.b
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return new c((d) obj);
            }
        });
    }

    public final c a(long j7) {
        com.google.android.libraries.navigation.internal.yw.c cVar = (com.google.android.libraries.navigation.internal.yw.c) d.f42059a.q();
        d dVarA = a.a(this.f26936a);
        ar.q(dVarA);
        f fVar = dVarA.f42062c;
        if (fVar == null) {
            fVar = f.f42065a;
        }
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        d dVar = (d) cVar.f15117b;
        fVar.getClass();
        dVar.f42062c = fVar;
        dVar.f42061b |= 1;
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        d dVar2 = (d) cVar.f15117b;
        dVar2.f42061b |= 2;
        dVar2.f42063d = j7;
        return new c((d) cVar.v());
    }

    public final d c() {
        return a.a(this.f26936a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return this.f26936a.equals(((c) obj).f26936a);
    }

    public final int hashCode() {
        return this.f26936a.hashCode();
    }
}
