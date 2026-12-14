package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.ace.fq;

/* JADX INFO: loaded from: classes4.dex */
public final class bk extends bl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f32533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fq f32534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32536d;

    public bk(int i7, int i8, byte[] bArr, ba baVar, int i9, fq fqVar) {
        super(baVar, i9);
        this.f32535c = i7;
        this.f32536d = i8;
        this.f32533a = bArr;
        this.f32534b = fqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bl
    public final int a() {
        return 6;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bl
    public final int b() {
        return this.f32535c;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bl
    public final int c() {
        return this.f32536d;
    }
}
