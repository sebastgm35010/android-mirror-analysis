package com.google.android.libraries.navigation.internal.oh;

import com.google.android.libraries.navigation.internal.pl.n;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f29902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f29903b;

    public c(n nVar, e eVar) {
        this.f29902a = nVar;
        this.f29903b = eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.f29903b.equals(this.f29903b) && cVar.f29902a.equals(this.f29902a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f29902a, this.f29903b});
    }
}
