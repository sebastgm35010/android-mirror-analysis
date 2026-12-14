package com.google.android.libraries.navigation.internal.yz;

import com.google.android.libraries.navigation.internal.ya.am;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f42172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42173c;

    public n(String str, int i7, boolean z6) {
        this.f42171a = str;
        this.f42173c = i7;
        this.f42172b = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (am.a(this.f42171a, nVar.f42171a) && this.f42173c == nVar.f42173c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f42171a, Integer.valueOf(this.f42173c)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.f42171a.length() + 8);
        String str = this.f42171a;
        if (str.indexOf(58) >= 0) {
            sb.append('[');
            sb.append(this.f42171a);
            sb.append(']');
        } else {
            sb.append(str);
        }
        if (this.f42173c >= 0) {
            sb.append(':');
            sb.append(this.f42173c);
        }
        return sb.toString();
    }
}
