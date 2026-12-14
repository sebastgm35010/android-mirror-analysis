package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.navigation.internal.ps.bm;

/* JADX INFO: loaded from: classes4.dex */
final class b extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile transient int f4149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile transient boolean f4150d;

    public b(com.google.android.libraries.navigation.internal.ps.ai aiVar, int i7) {
        super(aiVar, i7);
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.m
    public final int c() {
        int iG;
        int i7;
        if (!this.f4150d) {
            synchronized (this) {
                try {
                    if (!this.f4150d) {
                        bm[] bmVarArrE = e();
                        int length = bmVarArrE.length;
                        if (length == 0) {
                            iG = 1;
                        } else {
                            int[] iArr = new int[length];
                            for (int i8 = 0; i8 < bmVarArrE.length; i8++) {
                                bm bmVar = bmVarArrE[i8];
                                int[] iArr2 = bmVar.f32544e;
                                if (iArr2.length == 0) {
                                    i7 = 1;
                                } else {
                                    i7 = 0;
                                    for (int i9 : iArr2) {
                                        i7 += i9;
                                    }
                                    if ((bmVar.f32544e.length & 1) == 1) {
                                        i7 += i7;
                                    }
                                }
                                iArr[i8] = i7;
                            }
                            iG = iArr[0];
                            for (int i10 = 1; i10 < length; i10++) {
                                int i11 = iArr[i10];
                                iG = (iG * i11) / com.google.android.libraries.navigation.internal.hp.l.g(iG, i11);
                            }
                        }
                        this.f4149c = iG;
                        this.f4150d = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f4149c;
    }
}
