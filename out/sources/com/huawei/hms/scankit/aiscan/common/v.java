package com.huawei.hms.scankit.aiscan.common;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f43811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<i> f43812b;

    public v(h hVar) {
        this.f43811a = hVar;
        ArrayList arrayList = new ArrayList();
        this.f43812b = arrayList;
        arrayList.add(new i(hVar, new int[]{1}));
    }

    private i a(int i7) {
        if (i7 >= this.f43812b.size()) {
            List<i> list = this.f43812b;
            i iVarC = list.get(list.size() - 1);
            for (int size = this.f43812b.size(); size <= i7; size++) {
                h hVar = this.f43811a;
                iVarC = iVarC.c(new i(hVar, new int[]{1, hVar.a((size - 1) + hVar.a())}));
                this.f43812b.add(iVarC);
            }
        }
        return this.f43812b.get(i7);
    }

    public void a(int[] iArr, int i7) {
        if (i7 != 0) {
            int length = iArr.length - i7;
            if (length > 0) {
                i iVarA = a(i7);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] iArrA = new i(this.f43811a, iArr2).a(i7, 1).b(iVarA)[1].a();
                int length2 = i7 - iArrA.length;
                for (int i8 = 0; i8 < length2; i8++) {
                    iArr[length + i8] = 0;
                }
                System.arraycopy(iArrA, 0, iArr, length + length2, iArrA.length);
                return;
            }
            throw new IllegalArgumentException("No data bytes provided");
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}
