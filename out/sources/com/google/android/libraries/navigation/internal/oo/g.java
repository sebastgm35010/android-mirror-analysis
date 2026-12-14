package com.google.android.libraries.navigation.internal.oo;

import com.google.android.libraries.navigation.internal.ps.bx;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30129b;

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        bx bxVar = (bx) obj;
        int i7 = bxVar.f32585a;
        bx bxVar2 = (bx) obj2;
        int i8 = bxVar2.f32585a;
        if (i7 != i8) {
            return i8 - i7;
        }
        int i9 = 536870912 >> i7;
        int i10 = bxVar.f32589e + i9;
        int i11 = bxVar.f32590f + i9;
        int i12 = bxVar2.f32589e + i9;
        int i13 = bxVar2.f32590f + i9;
        int i14 = this.f30128a;
        int iAbs = Math.abs(i10 - i14);
        int i15 = this.f30129b;
        return (iAbs + Math.abs(i11 - i15)) - (Math.abs(i12 - i14) + Math.abs(i13 - i15));
    }
}
