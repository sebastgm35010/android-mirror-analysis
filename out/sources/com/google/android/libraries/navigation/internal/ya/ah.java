package com.google.android.libraries.navigation.internal.ya;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class ah {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39436c;

    public ah(ah ahVar) {
        this.f39436c = ahVar.f39436c;
    }

    public static ah e(char c7) {
        return new ah(String.valueOf(c7));
    }

    public CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public ah b() {
        return new ae(this, this);
    }

    public void c(Appendable appendable, Iterator it) throws IOException {
        ar.q(appendable);
        if (it.hasNext()) {
            appendable.append(a(it.next()));
            while (it.hasNext()) {
                appendable.append(this.f39436c);
                appendable.append(a(it.next()));
            }
        }
    }

    public final ag d(String str) {
        return new ag(this, str);
    }

    public final String f(Iterable iterable) {
        Iterator it = iterable.iterator();
        StringBuilder sb = new StringBuilder();
        h(sb, it);
        return sb.toString();
    }

    public final StringBuilder g(StringBuilder sb, Iterable iterable) {
        h(sb, iterable.iterator());
        return sb;
    }

    public final void h(StringBuilder sb, Iterator it) {
        try {
            c(sb, it);
        } catch (IOException e7) {
            throw new AssertionError(e7);
        }
    }

    public ah(String str) {
        ar.q(str);
        this.f39436c = str;
    }
}
