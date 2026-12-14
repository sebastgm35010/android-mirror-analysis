package com.google.android.libraries.navigation.internal.ya;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ah f39434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39435b;

    public ag(ah ahVar, String str) {
        this.f39434a = ahVar;
        ar.q(str);
        this.f39435b = str;
    }

    public final String a(Map map) {
        Iterator it = map.entrySet().iterator();
        StringBuilder sb = new StringBuilder();
        try {
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                sb.append(this.f39434a.a(entry.getKey()));
                sb.append((CharSequence) this.f39435b);
                sb.append(this.f39434a.a(entry.getValue()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.f39434a.f39436c);
                    Map.Entry entry2 = (Map.Entry) it.next();
                    sb.append(this.f39434a.a(entry2.getKey()));
                    sb.append((CharSequence) this.f39435b);
                    sb.append(this.f39434a.a(entry2.getValue()));
                }
            }
            return sb.toString();
        } catch (IOException e7) {
            throw new AssertionError(e7);
        }
    }
}
