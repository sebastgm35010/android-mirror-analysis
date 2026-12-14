package com.google.android.libraries.navigation.internal.c;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Comparator f21453a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f21454b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f21455c = new ArrayList(64);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21456d = 0;

    private final synchronized void c() {
        while (this.f21456d > 4096) {
            byte[] bArr = (byte[]) this.f21454b.remove(0);
            this.f21455c.remove(bArr);
            this.f21456d -= bArr.length;
        }
    }

    public final synchronized void a(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if (length <= 4096) {
                this.f21454b.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.f21455c, bArr, f21453a);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.f21455c.add(iBinarySearch, bArr);
                this.f21456d += length;
                c();
            }
        }
    }

    public final synchronized byte[] b(int i7) {
        for (int i8 = 0; i8 < this.f21455c.size(); i8++) {
            byte[] bArr = (byte[]) this.f21455c.get(i8);
            int length = bArr.length;
            if (length >= i7) {
                this.f21456d -= length;
                this.f21455c.remove(i8);
                this.f21454b.remove(bArr);
                return bArr;
            }
        }
        return new byte[i7];
    }
}
