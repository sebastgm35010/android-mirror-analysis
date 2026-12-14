package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class ag extends Exception {
    public ag(ai aiVar, String str, int i7) {
        super(String.format(Locale.US, "More %s styles in %s than limit (%d)", str, aiVar.f4071b, Integer.valueOf(i7)));
    }
}
