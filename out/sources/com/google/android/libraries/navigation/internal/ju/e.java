package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ys.ce;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ce f26966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private em f26967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private er f26968c;

    @Override // com.google.android.libraries.navigation.internal.ju.s
    public final t a() {
        em emVar = this.f26967b;
        if (emVar != null) {
            this.f26968c = emVar.g();
        } else if (this.f26968c == null) {
            int i7 = er.f39868d;
            this.f26968c = lr.f40142a;
        }
        ce ceVar = this.f26966a;
        if (ceVar != null) {
            return new f(this.f26968c, ceVar);
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.libraries.navigation.internal.ju.s
    public final em b() {
        if (this.f26967b == null) {
            this.f26967b = new em();
        }
        return this.f26967b;
    }
}
