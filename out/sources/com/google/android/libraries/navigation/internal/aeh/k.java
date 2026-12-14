package com.google.android.libraries.navigation.internal.aeh;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import org.xml.sax.Attributes;

/* JADX INFO: loaded from: classes4.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    n f18138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Attributes f18139b;

    public k(Attributes attributes) {
        this.f18138a = null;
        this.f18139b = attributes;
        String strD = o.d(TtmlNode.TAG_STYLE, attributes);
        if (strD != null) {
            this.f18138a = new n(strD);
        }
    }

    public final Float a(String str) {
        String strC = c(str);
        if (strC == null) {
            return null;
        }
        try {
            return Float.valueOf(Float.parseFloat(strC));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public final Integer b(String str) {
        String strC = c(str);
        if (strC == null) {
            return null;
        }
        if (!strC.startsWith("#") || (strC.length() != 4 && strC.length() != 7)) {
            return (Integer) c.f18112a.get(strC);
        }
        try {
            int i7 = Integer.parseInt(strC.substring(1), 16);
            if (strC.length() == 4) {
                int i8 = i7 & 3840;
                int i9 = i7 & PsExtractor.VIDEO_STREAM_MASK;
                int i10 = i7 & 15;
                i7 = i10 | (i8 << 12) | (i8 << 8) | (i9 << 4) | (i9 << 8) | (i10 << 4);
            }
            return Integer.valueOf(i7);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public final String c(String str) {
        n nVar = this.f18138a;
        String strA = nVar != null ? nVar.a(str) : null;
        return strA == null ? o.d(str, this.f18139b) : strA;
    }
}
