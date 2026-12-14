package com.google.android.libraries.navigation.internal.yz;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class q {
    public static r a(String str) {
        String str2;
        String strSubstring;
        String strSubstring2;
        Charset charset = t.f42193a;
        ar.q(str);
        ar.q(charset);
        int i7 = 0;
        int i8 = 0;
        while (i8 < str.length() && ":/\\?#".indexOf(str.charAt(i8)) < 0) {
            i8++;
        }
        if (i8 <= 0 || !str.startsWith(":", i8)) {
            str2 = null;
        } else {
            String strSubstring3 = str.substring(0, i8);
            int i9 = i8 + 1;
            str2 = strSubstring3;
            i7 = i9;
        }
        if (str.startsWith("//", i7)) {
            int i10 = i7 + 2;
            int i11 = i10;
            while (i11 < str.length() && "/\\?#".indexOf(str.charAt(i11)) < 0) {
                i11++;
            }
            int i12 = i11;
            strSubstring = str.substring(i10, i11);
            i7 = i12;
        } else {
            strSubstring = null;
        }
        int i13 = i7;
        while (i13 < str.length() && "?#".indexOf(str.charAt(i13)) < 0) {
            i13++;
        }
        String strSubstring4 = i13 > i7 ? str.substring(i7, i13) : null;
        if (str.startsWith("?", i13)) {
            int i14 = i13 + 1;
            while (i13 < str.length() && str.charAt(i13) != '#') {
                i13++;
            }
            strSubstring2 = str.substring(i14, i13);
        } else {
            strSubstring2 = null;
        }
        String strSubstring5 = str.startsWith("#", i13) ? str.substring(i13 + 1) : null;
        return ((str2 == null || str2.equals(r.b(str2))) && t.f42193a.equals(charset)) ? new r(str2, strSubstring, strSubstring4, strSubstring2, strSubstring5, charset, str) : new r(str2, strSubstring, strSubstring4, strSubstring2, strSubstring5, charset);
    }

    static String b(v vVar, u uVar, Charset charset) {
        ar.q(charset);
        StringBuilder sb = new StringBuilder();
        try {
            Iterator it = vVar.u().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                sb.append((CharSequence) t.a((String) entry.getKey(), charset));
                if (!"".equals(entry.getValue())) {
                    sb.append('=').append(t.a((String) entry.getValue(), charset));
                }
                if (it.hasNext()) {
                    sb.append('&');
                }
            }
            return sb.toString();
        } catch (IOException e7) {
            throw new AssertionError(e7);
        }
    }
}
