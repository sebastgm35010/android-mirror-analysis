package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.navigation.internal.ps.ba;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class af {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ba f4064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f4065c;

    public af(ba baVar, int i7) {
        this.f4064b = baVar;
        this.f4065c = i7;
    }

    public boolean equals(Object obj) {
        af afVar;
        return (obj instanceof af) && (afVar = (af) obj) != null && this.f4064b.equals(afVar.f4064b) && this.f4065c == afVar.f4065c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4064b, Integer.valueOf(this.f4065c)});
    }
}
