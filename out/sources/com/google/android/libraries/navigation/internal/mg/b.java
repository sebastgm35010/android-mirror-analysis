package com.google.android.libraries.navigation.internal.mg;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f28692a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a[] f28693b;

    /* JADX WARN: Code duplicated, block: B:26:0x004c A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Switch 'out' block B:26:0x004c for B:23:0x0045 already processed. Defaulting to fallback option. */
    private b() {
        a[] aVarArr;
        int iMax = 0;
        for (int i7 : com.google.android.libraries.navigation.internal.adk.a.values$ar$edu$b46a8d2b_0()) {
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            iMax = Math.max(iMax, i8);
        }
        this.f28693b = new a[iMax + 1];
        for (int i9 : com.google.android.libraries.navigation.internal.adk.a.values$ar$edu$b46a8d2b_0()) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                throw null;
            }
            if (i10 != 17 && i10 != 27 && i10 != 78 && i10 != 82) {
                switch (i10) {
                    default:
                        switch (i10) {
                            default:
                                switch (i10) {
                                    default:
                                        switch (i10) {
                                            case 56:
                                            case 57:
                                            case 58:
                                            case 59:
                                            case 60:
                                            case 61:
                                            case 62:
                                            case 63:
                                            case 64:
                                            case 65:
                                            case 66:
                                            case 67:
                                            case 68:
                                            case 69:
                                            case 70:
                                            case 71:
                                            case 72:
                                            case 73:
                                                break;
                                            default:
                                                continue;
                                        }
                                    case 31:
                                    case 32:
                                    case 33:
                                    case 34:
                                    case 35:
                                    case 36:
                                    case 37:
                                    case 38:
                                    case 39:
                                    case 40:
                                    case 41:
                                    case 42:
                                    case 43:
                                    case 44:
                                    case 45:
                                    case 46:
                                    case 47:
                                    case 48:
                                    case 49:
                                        aVarArr = this.f28693b;
                                        if (i9 != 0) {
                                            throw null;
                                        }
                                        a aVar = new a();
                                        aVarArr[i10] = aVar;
                                        int i11 = er.f39868d;
                                        aVar.f28691a = lr.f40142a;
                                        break;
                                        break;
                                }
                            case 19:
                            case 20:
                            case 21:
                                aVarArr = this.f28693b;
                                if (i9 != 0) {
                                    throw null;
                                }
                                a aVar2 = new a();
                                aVarArr[i10] = aVar2;
                                int i12 = er.f39868d;
                                aVar2.f28691a = lr.f40142a;
                                break;
                                break;
                        }
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        aVarArr = this.f28693b;
                        if (i9 != 0) {
                            throw null;
                        }
                        a aVar3 = new a();
                        aVarArr[i10] = aVar3;
                        int i13 = er.f39868d;
                        aVar3.f28691a = lr.f40142a;
                        break;
                        break;
                }
            } else {
                aVarArr = this.f28693b;
                if (i9 != 0) {
                    throw null;
                }
                a aVar4 = new a();
                aVarArr[i10] = aVar4;
                int i14 = er.f39868d;
                aVar4.f28691a = lr.f40142a;
            }
        }
    }
}
