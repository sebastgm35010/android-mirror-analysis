package org.chromium.net.impl;

import android.content.Context;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class JavaCronetProvider extends e6.d {
    public JavaCronetProvider(Context context) {
        super(context);
    }

    @Override // e6.d
    public e6.b.a c() {
        return new e6.e.a(new h(this.f47423a));
    }

    @Override // e6.d
    public String e() {
        return "Fallback-Cronet-Provider";
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof JavaCronetProvider) && this.f47423a.equals(((JavaCronetProvider) obj).f47423a));
    }

    @Override // e6.d
    public String f() {
        return e.a();
    }

    @Override // e6.d
    public boolean g() {
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{JavaCronetProvider.class, this.f47423a});
    }
}
