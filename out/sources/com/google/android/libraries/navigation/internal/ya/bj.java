package com.google.android.libraries.navigation.internal.ya;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class bj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f39471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f39472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bi f39473c;

    private bj(bi biVar, boolean z6, s sVar) {
        this.f39473c = biVar;
        this.f39472b = z6;
        this.f39471a = sVar;
    }

    public static bj b(char c7) {
        return c(new m(c7));
    }

    public static bj c(s sVar) {
        return new bj(new az(sVar));
    }

    public static bj d(String str) {
        ar.b(str.length() != 0, "The separator may not be the empty string.");
        return str.length() == 1 ? b(str.charAt(0)) : new bj(new bb(str));
    }

    public static bj e(String str) {
        ad adVar = new ad(Pattern.compile(str));
        ar.f(!((ac) adVar.a("")).f39429a.matches(), "The pattern may not match the empty string: %s", adVar);
        return new bj(new bd(adVar));
    }

    public final bj a() {
        return new bj(this.f39473c, true, this.f39471a);
    }

    public final bj f() {
        s sVar = r.f39543b;
        ar.q(sVar);
        return new bj(this.f39473c, this.f39472b, sVar);
    }

    public final Iterable g(CharSequence charSequence) {
        ar.q(charSequence);
        return new bg(this, charSequence);
    }

    public final Iterator h(CharSequence charSequence) {
        return this.f39473c.a(this, charSequence);
    }

    public final List i(CharSequence charSequence) {
        ar.q(charSequence);
        Iterator itH = h(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itH.hasNext()) {
            arrayList.add((String) itH.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public bj(bi biVar) {
        this(biVar, false, p.f39539a);
    }
}
