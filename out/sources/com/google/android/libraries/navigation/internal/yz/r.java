package com.google.android.libraries.navigation.internal.yz;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.kl;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements Comparable, Serializable {
    private static final long serialVersionUID = -1105194233979842380L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient Charset f42183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f42184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile transient v f42185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile transient String f42186h;

    public r(String str, String str2, String str3, String str4, String str5, Charset charset) {
        this.f42179a = b(str);
        this.f42180b = str2;
        this.f42181c = str3;
        this.f42184f = str4;
        this.f42182d = str5;
        this.f42183e = charset;
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        return str.toLowerCase(Locale.ENGLISH);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        this.f42183e = Charset.forName((String) object);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f42183e.name());
    }

    public final v a() {
        v vVar;
        if (this.f42185g == null) {
            String str = this.f42184f;
            if (str == null) {
                vVar = v.f42199a;
            } else {
                Charset charset = this.f42183e;
                ar.q(str);
                ar.q(charset);
                v vVar2 = new v();
                if (!str.isEmpty()) {
                    String strName = charset.name();
                    int length = strName.length();
                    int i7 = 0;
                    boolean z6 = true;
                    if ((length < 9 || !strName.regionMatches(true, length - 9, "SHIFT_JIS", 0, 9)) && (length < 11 || !strName.regionMatches(true, length - 11, "WINDOWS-31J", 0, 11))) {
                        z6 = false;
                    }
                    while (i7 <= str.length()) {
                        int iIndexOf = str.indexOf(38, i7);
                        if (iIndexOf == -1) {
                            iIndexOf = str.length();
                        }
                        int iIndexOf2 = str.indexOf(61, i7);
                        if (iIndexOf2 > iIndexOf) {
                            iIndexOf2 = -1;
                        }
                        vVar2.t(v.f(str, i7, iIndexOf2 == -1 ? iIndexOf : iIndexOf2, charset, z6), iIndexOf2 == -1 ? "" : v.f(str, iIndexOf2 + 1, iIndexOf, charset, z6));
                        i7 = iIndexOf + 1;
                    }
                }
                vVar = new v(new kl(vVar2.f42201b));
            }
            this.f42185g = vVar;
        }
        return this.f42185g;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        r rVar = (r) obj;
        ar.q(rVar);
        return toString().compareTo(rVar.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            return toString().equals(obj.toString());
        }
        return false;
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        if (this.f42186h == null) {
            String str = this.f42179a;
            int length = str != null ? str.length() + 1 : 0;
            String str2 = this.f42180b;
            if (str2 != null) {
                length += str2.length() + 2;
            }
            String str3 = this.f42181c;
            if (str3 != null) {
                length += str3.length();
            }
            String str4 = this.f42184f;
            if (str4 != null) {
                length += str4.length() + 1;
            }
            String str5 = this.f42182d;
            if (str5 != null) {
                length += str5.length() + 1;
            }
            StringBuilder sb = new StringBuilder(length);
            String str6 = this.f42179a;
            if (str6 != null) {
                sb.append(str6);
                sb.append(':');
            }
            if (this.f42180b != null) {
                sb.append("//");
                sb.append(this.f42180b);
            }
            String str7 = this.f42181c;
            if (str7 != null) {
                sb.append(str7);
            }
            if (this.f42184f != null) {
                sb.append('?');
                sb.append(this.f42184f);
            }
            if (this.f42182d != null) {
                sb.append('#');
                sb.append(this.f42182d);
            }
            this.f42186h = sb.toString();
        }
        return this.f42186h;
    }

    public r(String str, String str2, String str3, String str4, String str5, Charset charset, String str6) {
        this.f42179a = str;
        this.f42180b = str2;
        this.f42181c = str3;
        this.f42184f = str4;
        this.f42182d = str5;
        this.f42183e = charset;
        this.f42186h = str6;
    }
}
