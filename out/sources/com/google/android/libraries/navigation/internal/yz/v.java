package com.google.android.libraries.navigation.internal.yz;

import com.google.android.exoplayer2.C;
import com.google.android.libraries.navigation.internal.yc.cs;
import com.google.android.libraries.navigation.internal.yc.dg;
import com.google.android.libraries.navigation.internal.yc.hj;
import com.google.android.libraries.navigation.internal.yc.hk;
import com.google.android.libraries.navigation.internal.yc.jz;
import j$.net.URLDecoder;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends dg implements Cloneable, Serializable {
    private static final long serialVersionUID = -3053773769157973706L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hk f42201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Charset f42200c = Charset.forName(C.ISO88591_NAME);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f42199a = new v(cs.f39805a);

    public v(hk hkVar) {
        this.f42201b = new l(hkVar);
    }

    public static String f(String str, int i7, int i8, Charset charset, boolean z6) {
        try {
            return z6 ? new String(URLDecoder.decode(str.substring(i7, i8), C.ISO88591_NAME).getBytes(f42200c), charset) : URLDecoder.decode(str.substring(i7, i8), charset.name());
        } catch (UnsupportedEncodingException | IllegalArgumentException unused) {
            return str.substring(i7, i8);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dg
    protected final hk a() {
        return this.f42201b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dj, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f42201b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dg, com.google.android.libraries.navigation.internal.yc.dj
    /* JADX INFO: renamed from: b */
    protected final /* synthetic */ jz aF() {
        return this.f42201b;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final v clone() {
        return new v(new hj(this.f42201b));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dk
    public final String toString() {
        return q.b(this, u.f42197a, t.f42193a);
    }

    public v() {
        this(new hj(12));
    }
}
