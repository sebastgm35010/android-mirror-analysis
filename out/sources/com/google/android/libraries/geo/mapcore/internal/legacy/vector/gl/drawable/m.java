package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.navigation.internal.ps.bm;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
abstract class m {
    public abstract com.google.android.libraries.navigation.internal.ps.ai a();

    public abstract int b();

    public int c() {
        throw null;
    }

    public final boolean d() {
        return c() > 1;
    }

    public final bm[] e() {
        return b() == 2 ? a().f32386n : a().f32387o;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            return Arrays.equals(e(), ((m) obj).e());
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(e());
    }
}
