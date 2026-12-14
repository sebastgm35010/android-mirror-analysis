package com.google.android.libraries.navigation.internal.yz;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.Serializable;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements Cloneable, Serializable {
    private static final long serialVersionUID = -8238943980617262692L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Charset f42187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f42188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f42189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f42190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f42191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private v f42192f;

    public s() {
        this.f42187a = t.f42193a;
    }

    public final v a() {
        if (this.f42192f == null) {
            this.f42192f = new v();
        }
        return this.f42192f;
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        s sVar = new s();
        String str = this.f42188b;
        if (str != null) {
            sVar.f42188b = str;
        }
        String str2 = this.f42189c;
        if (str2 != null) {
            sVar.f42189c = str2;
        }
        String str3 = this.f42190d;
        if (str3 != null) {
            sVar.f42190d = str3;
        }
        String str4 = this.f42191e;
        if (str4 != null) {
            sVar.f42191e = str4;
        }
        v vVar = this.f42192f;
        if (vVar != null) {
            sVar.f42192f = vVar.clone();
        }
        return sVar;
    }

    public final String toString() {
        u uVar = u.f42197a;
        String str = this.f42188b;
        String str2 = this.f42189c;
        String str3 = this.f42190d;
        v vVar = this.f42192f;
        String strB = null;
        if (vVar != null && !vVar.A()) {
            strB = q.b(this.f42192f, uVar, this.f42187a);
        }
        return new r(str, str2, str3, strB, this.f42191e, this.f42187a).toString();
    }

    public s(Charset charset) {
        ar.q(charset);
        this.f42187a = charset;
    }
}
