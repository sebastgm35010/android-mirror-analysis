package com.google.android.libraries.navigation.internal.mp;

import com.google.android.libraries.navigation.internal.mk.cc;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.ll;

/* JADX INFO: loaded from: classes4.dex */
public class i implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m[] f28970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28971d;

    public i(m... mVarArr) {
        int i7 = 0;
        while (true) {
            int length = mVarArr.length;
            if (i7 >= length) {
                this.f28970c = mVarArr;
                this.f28971d = length;
                return;
            } else {
                if (mVarArr[i7] == null) {
                    throw new NullPointerException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Child node at index ", " was null"));
                }
                i7++;
            }
        }
    }

    private final void a(int i7) {
        int i8 = this.f28971d + i7;
        m[] mVarArr = this.f28970c;
        int length = mVarArr.length;
        if (i8 > length) {
            m[] mVarArr2 = (m[]) ll.a(mVarArr, length + i7 + 5);
            System.arraycopy(this.f28970c, 0, mVarArr2, 0, this.f28971d);
            this.f28970c = mVarArr2;
        }
    }

    public static cc g(m[] mVarArr, int i7) {
        while (true) {
            i7--;
            if (i7 < 0) {
                return null;
            }
            m mVar = mVarArr[i7];
            if (mVar instanceof aa) {
                return ((aa) mVar).f28952a;
            }
            if (mVar instanceof k) {
                m[] mVarArr2 = ((k) mVar).f28974a;
                cc ccVarG = g(mVarArr2, mVarArr2.length);
                if (ccVarG != null) {
                    return ccVarG;
                }
            }
        }
    }

    public final void h(m... mVarArr) {
        int i7 = 0;
        while (true) {
            int length = mVarArr.length;
            if (i7 >= length) {
                a(length);
                System.arraycopy(mVarArr, 0, this.f28970c, this.f28971d, length);
                this.f28971d += length;
                return;
            }
            ar.r(mVarArr[i7], com.google.android.libraries.navigation.internal.b.b.j(i7, "Property at index ", " was null"));
            i7++;
        }
    }

    public final void i(m mVar) {
        if (mVar != m.f28975e) {
            a(1);
            m[] mVarArr = this.f28970c;
            int i7 = this.f28971d;
            this.f28971d = i7 + 1;
            mVarArr[i7] = mVar;
        }
    }
}
