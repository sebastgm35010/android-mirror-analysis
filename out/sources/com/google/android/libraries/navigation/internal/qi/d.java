package com.google.android.libraries.navigation.internal.qi;

import android.graphics.BitmapFactory;

/* JADX INFO: loaded from: classes4.dex */
final class d extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f33723c;

    public d(k kVar, byte[] bArr) {
        super(kVar);
        this.f33723c = bArr;
    }

    @Override // com.google.android.libraries.navigation.internal.qi.f
    protected final /* bridge */ /* synthetic */ Object b() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPurgeable = true;
        options.inInputShareable = true;
        byte[] bArr = this.f33723c;
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
    }
}
