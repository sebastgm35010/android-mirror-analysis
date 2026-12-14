package com.google.android.libraries.navigation.internal.cy;

import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.zq.an;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ev f22341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public an f22342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f22345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m f22346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f22347g;

    @Override // com.google.android.libraries.navigation.internal.cy.ab
    public final ac a() {
        String str;
        m mVar;
        if (this.f22347g != 3 || (str = this.f22345e) == null || (mVar = this.f22346f) == null) {
            throw new IllegalStateException();
        }
        return new h(this.f22343c, this.f22344d, str, mVar, null, this.f22342b);
    }

    @Override // com.google.android.libraries.navigation.internal.cy.ab
    public final void b(m mVar) {
        Objects.requireNonNull(mVar);
        this.f22346f = mVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.ab
    public final void c(String str) {
        Objects.requireNonNull(str);
        this.f22345e = str;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.ab
    public final void d(int i7) {
        this.f22344d = i7;
        this.f22347g = (byte) (this.f22347g | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.cy.ab
    public final void e(int i7) {
        this.f22343c = i7;
        this.f22347g = (byte) (this.f22347g | 1);
    }
}
