package com.google.android.libraries.navigation.internal.vf;

import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.nj;
import com.google.android.libraries.navigation.internal.yu.bg;
import com.google.android.libraries.navigation.internal.yu.dd;
import com.google.android.libraries.navigation.internal.yu.de;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b f37973c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public de f37974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public de f37975b = de.f41241a;

    private b() {
    }

    public static synchronized b a() {
        try {
            if (f37973c == null) {
                f37973c = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f37973c;
    }

    private static ez c(de deVar) {
        return da.c(deVar.f41243b).f(new aa() { // from class: com.google.android.libraries.navigation.internal.vf.a
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return Integer.valueOf(((bg) obj).f41063b);
            }
        });
    }

    public final synchronized void b(de deVar) {
        try {
            ez ezVarC = c(this.f37975b);
            ez ezVarC2 = c(deVar);
            dd ddVar = (dd) de.f41241a.q();
            nj njVarListIterator = ezVarC.entrySet().listIterator();
            while (njVarListIterator.hasNext()) {
                Map.Entry entry = (Map.Entry) njVarListIterator.next();
                if (ezVarC2.containsKey(entry.getKey())) {
                    bg bgVar = (bg) ezVarC2.get(entry.getKey());
                    if (bgVar.f41064c > ((bg) entry.getValue()).f41064c) {
                        ddVar.a(bgVar);
                    } else {
                        ddVar.a((bg) entry.getValue());
                    }
                } else {
                    ddVar.a((bg) entry.getValue());
                }
            }
            nj njVarListIterator2 = ezVarC2.entrySet().listIterator();
            while (njVarListIterator2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) njVarListIterator2.next();
                if (!ezVarC.containsKey(entry2.getKey())) {
                    ddVar.a((bg) entry2.getValue());
                }
            }
            this.f37975b = (de) ddVar.v();
        } catch (Throwable th) {
            throw th;
        }
    }
}
