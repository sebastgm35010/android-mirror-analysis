package com.google.android.libraries.navigation.internal.xt;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f39337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ab f39338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ab f39339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f39342f;

    public ad(int[] iArr) {
        this.f39337a = iArr;
        ab abVar = new ab(-1, -1);
        this.f39338b = abVar;
        this.f39339c = abVar;
    }

    private final void d(ab abVar, StringBuilder sb) {
        for (ab abVar2 : abVar.f39333d.values()) {
            sb.append("  ");
            sb.append(abVar);
            sb.append(" -> ");
            sb.append(abVar2);
            sb.append(" [label=\"");
            int[] iArr = this.f39337a;
            sb.append(Arrays.toString(Arrays.copyOfRange(iArr, abVar2.f39330a, Math.min(iArr.length, abVar2.f39331b + 1))));
            sb.append("\"]\n");
            d(abVar2, sb);
        }
    }

    final void a() {
        ab abVar = this.f39339c.f39332c;
        if (abVar != null) {
            this.f39339c = abVar;
        } else {
            this.f39339c = this.f39338b;
            int i7 = this.f39341e;
            if (i7 > 0) {
                this.f39341e = i7 - 1;
            }
            if (this.f39342f > 0) {
                this.f39340d++;
            }
        }
        b();
    }

    final void b() {
        if (this.f39341e == 0) {
            return;
        }
        ab abVar = (ab) this.f39339c.f39333d.get(Integer.valueOf(this.f39337a[this.f39340d]));
        while (true) {
            int i7 = (abVar.f39331b - abVar.f39330a) + 1;
            int i8 = this.f39341e;
            if (i7 > i8) {
                return;
            }
            int i9 = this.f39340d + i7;
            this.f39340d = i9;
            this.f39339c = abVar;
            int i10 = i8 - i7;
            this.f39341e = i10;
            if (i10 > 0) {
                abVar = (ab) abVar.f39333d.get(Integer.valueOf(this.f39337a[i9]));
            }
        }
    }

    public final boolean c(int i7, int i8, int i9, int i10) {
        if (i7 >= 0 && i9 >= 0) {
            int length = this.f39337a.length;
            int iMin = Math.min(length, i8);
            if (iMin - i7 == Math.min(length, i10) - i9) {
                for (int i11 = i7; i11 <= iMin; i11++) {
                    int[] iArr = this.f39337a;
                    if (iArr[i11] != iArr[(i9 + i11) - i7]) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("digraph {\n");
        d(this.f39338b, sb);
        sb.append("}");
        return sb.toString();
    }
}
