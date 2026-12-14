package com.google.android.libraries.navigation.internal.gk;

import com.google.android.libraries.navigation.internal.aef.az;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.yc.em;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f25025a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.gk.k");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f25026b;

    public k(az azVar) {
        em emVar = new em();
        for (String str : azVar.f16422b) {
            try {
                emVar.h(Pattern.compile(str));
            } catch (PatternSyntaxException e7) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f25025a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F(548)).s("Invalid denylist regex: %s", str);
            }
        }
        this.f25026b = emVar.g();
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g("denylistedPatterns", this.f25026b);
        return akVarB.toString();
    }
}
