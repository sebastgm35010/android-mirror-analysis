package com.google.android.libraries.navigation.internal.yg;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements com.google.android.libraries.navigation.internal.ye.ab {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f40358d = new HashSet(Arrays.asList(Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f40360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f40361c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f40362e = "[CONTEXT ";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40359a = " ]";

    public e(StringBuilder sb) {
        this.f40360b = sb;
    }

    private static int b(String str, int i7) {
        while (i7 < str.length()) {
            char cCharAt = str.charAt(i7);
            if (cCharAt < ' ' || cCharAt == '\"' || cCharAt == '\\') {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.ye.ab
    public final void a(String str, Object obj) {
        if (this.f40361c) {
            this.f40360b.append(' ');
        } else {
            StringBuilder sb = this.f40360b;
            if (sb.length() > 0) {
                sb.append((sb.length() > 1000 || sb.indexOf("\n") != -1) ? '\n' : ' ');
            }
            this.f40360b.append(this.f40362e);
            this.f40361c = true;
        }
        StringBuilder sb2 = this.f40360b;
        sb2.append(str);
        sb2.append('=');
        if (obj == null) {
            sb2.append(true);
            return;
        }
        if (f40358d.contains(obj.getClass())) {
            sb2.append(obj);
            return;
        }
        sb2.append('\"');
        String string = obj.toString();
        int i7 = 0;
        int iB = b(string, 0);
        while (iB != -1) {
            sb2.append((CharSequence) string, i7, iB);
            i7 = iB + 1;
            char cCharAt = string.charAt(iB);
            if (cCharAt == '\t') {
                cCharAt = 't';
            } else if (cCharAt == '\n') {
                cCharAt = 'n';
            } else if (cCharAt != '\r') {
                if (cCharAt != '\"' && cCharAt != '\\') {
                    sb2.append((char) 65533);
                }
                iB = b(string, i7);
            } else {
                cCharAt = 'r';
            }
            sb2.append("\\");
            sb2.append(cCharAt);
            iB = b(string, i7);
        }
        sb2.append((CharSequence) string, i7, string.length());
        sb2.append('\"');
    }
}
