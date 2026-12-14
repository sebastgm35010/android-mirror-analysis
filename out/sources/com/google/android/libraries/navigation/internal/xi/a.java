package com.google.android.libraries.navigation.internal.xi;

import android.net.Uri;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ya.an f39185a = com.google.android.libraries.navigation.internal.ya.a.f39427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ah f39186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f39187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f39188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Uri f39189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private cy f39190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private er f39191g;

    @Override // com.google.android.libraries.navigation.internal.xi.l
    public final m a() {
        Uri uri;
        cy cyVar;
        ah ahVar;
        if (this.f39191g == null) {
            int i7 = er.f39868d;
            this.f39191g = lr.f40142a;
        }
        if (this.f39188d == 3 && (uri = this.f39189e) != null && (cyVar = this.f39190f) != null && (ahVar = this.f39186b) != null) {
            return new b(uri, cyVar, this.f39185a, this.f39191g, ahVar, this.f39187c);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f39189e == null) {
            sb.append(" uri");
        }
        if (this.f39190f == null) {
            sb.append(" schema");
        }
        if (this.f39186b == null) {
            sb.append(" variantConfig");
        }
        if ((this.f39188d & 1) == 0) {
            sb.append(" useGeneratedExtensionRegistry");
        }
        if ((this.f39188d & 2) == 0) {
            sb.append(" enableTracing");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.xi.l
    public final void b() {
        this.f39188d = (byte) (this.f39188d | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.xi.l
    public final void c(cy cyVar) {
        if (cyVar == null) {
            throw new NullPointerException("Null schema");
        }
        this.f39190f = cyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.xi.l
    public final void d(Uri uri) {
        if (uri == null) {
            throw new NullPointerException("Null uri");
        }
        this.f39189e = uri;
    }
}
