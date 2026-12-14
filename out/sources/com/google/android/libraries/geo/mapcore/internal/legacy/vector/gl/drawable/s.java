package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.navigation.internal.ace.cz;
import com.google.android.libraries.navigation.internal.ace.fa;
import com.google.android.libraries.navigation.internal.ace.fd;
import com.google.android.libraries.navigation.internal.ace.fe;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.yc.go;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fe f4186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4191f = 0.0f;

    /* JADX WARN: Code duplicated, block: B:101:0x01e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:103:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:105:0x0209  */
    /* JADX WARN: Code duplicated, block: B:107:0x020f  */
    /* JADX WARN: Code duplicated, block: B:109:0x021c  */
    /* JADX WARN: Code duplicated, block: B:111:0x022a  */
    /* JADX WARN: Code duplicated, block: B:112:0x022d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0241  */
    /* JADX WARN: Code duplicated, block: B:116:0x0243  */
    /* JADX WARN: Code duplicated, block: B:120:0x0253  */
    /* JADX WARN: Code duplicated, block: B:122:0x0265  */
    /* JADX WARN: Code duplicated, block: B:123:0x0268  */
    /* JADX WARN: Code duplicated, block: B:128:0x029d A[LOOP:2: B:126:0x0297->B:128:0x029d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x0304  */
    /* JADX WARN: Code duplicated, block: B:137:0x030a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0314  */
    /* JADX WARN: Code duplicated, block: B:142:0x031a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0324  */
    /* JADX WARN: Code duplicated, block: B:147:0x032a  */
    /* JADX WARN: Code duplicated, block: B:149:0x032d  */
    /* JADX WARN: Code duplicated, block: B:151:0x032f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0331  */
    /* JADX WARN: Code duplicated, block: B:64:0x014c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0159  */
    /* JADX WARN: Code duplicated, block: B:69:0x015f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0162  */
    /* JADX WARN: Code duplicated, block: B:72:0x0164  */
    /* JADX WARN: Code duplicated, block: B:73:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x0175  */
    /* JADX WARN: Code duplicated, block: B:79:0x0181  */
    /* JADX WARN: Code duplicated, block: B:81:0x0187  */
    /* JADX WARN: Code duplicated, block: B:85:0x019d A[PHI: r18
  0x019d: PHI (r18v4 java.util.ArrayList) = (r18v3 java.util.ArrayList), (r18v5 java.util.ArrayList) binds: [B:90:0x01b9, B:84:0x019b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01db  */
    /* JADX WARN: Code duplicated, block: B:99:0x01dd  */
    public s(fe feVar, com.google.android.libraries.geo.mapcore.api.model.o oVar) {
        float[] fArr;
        int[] iArrO;
        int[] iArr;
        float[] fArrM;
        float[] fArrM2;
        float[] fArrM3;
        int[] iArr2;
        int i7;
        int length;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z6;
        ArrayList arrayList3;
        int i8;
        int i9;
        int iA;
        int i10;
        int iA2;
        int i11;
        int iA3;
        int i12;
        int iIntValue;
        int i13;
        ArrayList arrayList4;
        boolean z7;
        int[] iArrCopyOfRange;
        float[] fArrCopyOfRange;
        boolean zIsEmpty;
        boolean z8;
        int[] iArr3;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        int i14;
        int i15;
        boolean z9;
        int[] iArr4;
        int i16;
        t tVar;
        int iIntValue2;
        int i17;
        int i18;
        int i19;
        int i20;
        this.f4186a = feVar;
        boolean z10 = oVar instanceof com.google.android.libraries.geo.mapcore.api.model.at;
        try {
            if (z10) {
                int[] iArr5 = u.f4203b;
                fArrM = oVar.m(feVar.f12017c, 0);
                bh bhVar = com.google.android.libraries.navigation.internal.ps.aw.f32476c;
                bh bhVarS = bi.s(bhVar);
                feVar.h(bhVarS);
                if (feVar.A.n(bhVarS.f15126d)) {
                    bh bhVarS2 = bi.s(bhVar);
                    feVar.h(bhVarS2);
                    Object objK = feVar.A.k(bhVarS2.f15126d);
                    fArrM3 = oVar.m((com.google.android.libraries.navigation.internal.adh.x) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK)), 1);
                } else {
                    fArrM3 = null;
                }
                try {
                    bh bhVar2 = com.google.android.libraries.navigation.internal.ps.aw.f32477d;
                    bh bhVarS3 = bi.s(bhVar2);
                    feVar.h(bhVarS3);
                    if (feVar.A.n(bhVarS3.f15126d)) {
                        bh bhVarS4 = bi.s(bhVar2);
                        feVar.h(bhVarS4);
                        Object objK2 = feVar.A.k(bhVarS4.f15126d);
                        fArrM2 = oVar.m((com.google.android.libraries.navigation.internal.adh.x) (objK2 == null ? bhVarS4.f15124b : bhVarS4.c(objK2)), 1);
                        iArrO = null;
                    } else {
                        fArrM2 = null;
                        iArrO = null;
                    }
                    iArr = iArr5;
                    iArr2 = iArrO;
                } catch (IOException e7) {
                    e = e7;
                    fArr = fArrM3;
                    iArrO = null;
                    iArr = u.f4203b;
                    fArrM = u.f4204c;
                    e.printStackTrace();
                    fArrM2 = null;
                    fArrM3 = fArr;
                    iArr2 = null;
                }
            } else {
                int[] iArrO2 = oVar.o(feVar.f12017c, 0);
                float[] fArr5 = u.f4204c;
                bh bhVar3 = com.google.android.libraries.navigation.internal.ps.aw.f32476c;
                bh bhVarS5 = bi.s(bhVar3);
                feVar.h(bhVarS5);
                if (feVar.A.n(bhVarS5.f15126d)) {
                    bh bhVarS6 = bi.s(bhVar3);
                    feVar.h(bhVarS6);
                    Object objK3 = feVar.A.k(bhVarS6.f15126d);
                    iArrO = oVar.o((com.google.android.libraries.navigation.internal.adh.x) (objK3 == null ? bhVarS6.f15124b : bhVarS6.c(objK3)), 1);
                } else {
                    iArrO = null;
                }
                try {
                    bh bhVar4 = com.google.android.libraries.navigation.internal.ps.aw.f32477d;
                    bh bhVarS7 = bi.s(bhVar4);
                    feVar.h(bhVarS7);
                    if (feVar.A.n(bhVarS7.f15126d)) {
                        bh bhVarS8 = bi.s(bhVar4);
                        feVar.h(bhVarS8);
                        Object objK4 = feVar.A.k(bhVarS8.f15126d);
                        int[] iArrO3 = oVar.o((com.google.android.libraries.navigation.internal.adh.x) (objK4 == null ? bhVarS8.f15124b : bhVarS8.c(objK4)), 1);
                        fArrM3 = null;
                        fArrM = fArr5;
                        iArr = iArrO2;
                        iArr2 = iArrO3;
                        fArrM2 = null;
                    } else {
                        fArrM2 = null;
                        fArrM3 = null;
                        fArrM = fArr5;
                        iArr = iArrO2;
                        iArr2 = null;
                    }
                } catch (IOException e8) {
                    e = e8;
                    fArr = null;
                    iArr = u.f4203b;
                    fArrM = u.f4204c;
                    e.printStackTrace();
                    fArrM2 = null;
                    fArrM3 = fArr;
                    iArr2 = null;
                }
            }
        } catch (IOException e9) {
            e = e9;
            fArr = null;
            iArrO = null;
        }
        if (!z10 || fArrM == u.f4204c) {
            if (iArr != u.f4203b) {
                length = iArr.length;
            } else {
                i7 = 0;
            }
            arrayList = new ArrayList();
            arrayList2 = new ArrayList(feVar.f12019e);
            if (arrayList2.isEmpty() || ((Integer) go.d(arrayList2)).intValue() != i7) {
                arrayList2.add(Integer.valueOf(i7));
            }
            if ((feVar.f12016b & 32) != 0) {
                i19 = feVar.f12024j;
                i20 = fa.f12005c;
                if (i20 != 0) {
                    throw null;
                }
                if ((i19 & i20) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            } else {
                z6 = false;
            }
            arrayList3 = new ArrayList();
            i8 = 0;
            i9 = 0;
            while (i8 < arrayList2.size()) {
                Integer num = (Integer) arrayList2.get(i8);
                iIntValue = num.intValue();
                if (iIntValue < i7) {
                    i13 = i7;
                    if (iArr != u.f4203b) {
                        i18 = iIntValue + iIntValue;
                        arrayList4 = arrayList2;
                        if (iArr[i18] != iArr[i18 - 2] && iArr[i18 + 1] == iArr[i18 - 1]) {
                            z7 = true;
                        }
                    } else {
                        arrayList4 = arrayList2;
                        i17 = iIntValue + iIntValue;
                        if (fArrM[i17] != fArrM[i17 - 2] && fArrM[i17 + 1] == fArrM[i17 - 1]) {
                            z7 = true;
                        }
                    }
                    if (z6 || !z7) {
                        iArrCopyOfRange = u.f4203b;
                        fArrCopyOfRange = u.f4204c;
                        zIsEmpty = arrayList3.isEmpty();
                        if (iArr != iArrCopyOfRange) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (zIsEmpty) {
                            if (z8) {
                                iArrCopyOfRange = Arrays.copyOfRange(iArr, i9 + i9, iIntValue + iIntValue);
                            } else {
                                fArrCopyOfRange = Arrays.copyOfRange(fArrM, i9 + i9, iIntValue + iIntValue);
                            }
                            iArr3 = iArr;
                            fArr2 = fArrM;
                            tVar = new t(new int[0], new int[1], iArrCopyOfRange, fArrCopyOfRange);
                            i14 = iIntValue;
                            z9 = z6;
                        } else {
                            iArr3 = iArr;
                            fArr2 = fArrM;
                            if (z8) {
                                int i21 = iIntValue - i9;
                                int size = arrayList3.size();
                                iArrCopyOfRange = new int[(i21 + i21) - (size + size)];
                            } else {
                                int i22 = iIntValue - i9;
                                int size2 = arrayList3.size();
                                fArrCopyOfRange = new float[(i22 + i22) - (size2 + size2)];
                            }
                            if (true != z8) {
                                fArr3 = fArr2;
                            } else {
                                fArr3 = iArr3;
                            }
                            int i23 = i9 + i9;
                            int iIntValue3 = ((Integer) arrayList3.get(0)).intValue() - i9;
                            if (true != z8) {
                                fArr4 = fArrCopyOfRange;
                            } else {
                                fArr4 = iArrCopyOfRange;
                            }
                            i14 = iIntValue;
                            System.arraycopy(fArr3, i23, fArr4, 0, iIntValue3 + iIntValue3);
                            i15 = 0;
                            while (i15 < arrayList3.size()) {
                                int iIntValue4 = ((Integer) arrayList3.get(i15)).intValue();
                                if (i15 == arrayList3.size() - 1) {
                                    iIntValue2 = i14;
                                } else {
                                    iIntValue2 = ((Integer) arrayList3.get(i15 + 1)).intValue();
                                }
                                int i24 = iIntValue4 - i9;
                                int i25 = (iIntValue2 - iIntValue4) - 1;
                                System.arraycopy(fArr3, iIntValue4 + iIntValue4 + 2, fArr4, (i24 + i24) - (i15 + i15), i25 + i25);
                                i15++;
                                z6 = z6;
                            }
                            z9 = z6;
                            iArr4 = new int[arrayList3.size()];
                            for (i16 = 0; i16 < arrayList3.size(); i16++) {
                                iArr4[i16] = ((((Integer) arrayList3.get(i16)).intValue() - i9) - i16) - 1;
                            }
                            tVar = new t(iArr4, new int[arrayList3.size() + 1], iArrCopyOfRange, fArrCopyOfRange);
                        }
                        arrayList.add(tVar);
                        arrayList3.clear();
                        i9 = i14;
                    } else {
                        arrayList3.add(num);
                        iArr3 = iArr;
                        fArr2 = fArrM;
                        z9 = z6;
                    }
                    i8++;
                    i7 = i13;
                    arrayList2 = arrayList4;
                    iArr = iArr3;
                    fArrM = fArr2;
                    z6 = z9;
                } else {
                    i13 = i7;
                    arrayList4 = arrayList2;
                }
                z7 = false;
                if (z6) {
                    iArrCopyOfRange = u.f4203b;
                    fArrCopyOfRange = u.f4204c;
                    zIsEmpty = arrayList3.isEmpty();
                    if (iArr != iArrCopyOfRange) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (zIsEmpty) {
                        if (z8) {
                            iArrCopyOfRange = Arrays.copyOfRange(iArr, i9 + i9, iIntValue + iIntValue);
                        } else {
                            fArrCopyOfRange = Arrays.copyOfRange(fArrM, i9 + i9, iIntValue + iIntValue);
                        }
                        iArr3 = iArr;
                        fArr2 = fArrM;
                        tVar = new t(new int[0], new int[1], iArrCopyOfRange, fArrCopyOfRange);
                        i14 = iIntValue;
                        z9 = z6;
                    } else {
                        iArr3 = iArr;
                        fArr2 = fArrM;
                        if (z8) {
                            int i26 = iIntValue - i9;
                            int size3 = arrayList3.size();
                            iArrCopyOfRange = new int[(i26 + i26) - (size3 + size3)];
                        } else {
                            int i27 = iIntValue - i9;
                            int size4 = arrayList3.size();
                            fArrCopyOfRange = new float[(i27 + i27) - (size4 + size4)];
                        }
                        if (true != z8) {
                            fArr3 = fArr2;
                        } else {
                            fArr3 = iArr3;
                        }
                        int i28 = i9 + i9;
                        int iIntValue5 = ((Integer) arrayList3.get(0)).intValue() - i9;
                        if (true != z8) {
                            fArr4 = fArrCopyOfRange;
                        } else {
                            fArr4 = iArrCopyOfRange;
                        }
                        i14 = iIntValue;
                        System.arraycopy(fArr3, i28, fArr4, 0, iIntValue5 + iIntValue5);
                        i15 = 0;
                        while (i15 < arrayList3.size()) {
                            int iIntValue6 = ((Integer) arrayList3.get(i15)).intValue();
                            if (i15 == arrayList3.size() - 1) {
                                iIntValue2 = i14;
                            } else {
                                iIntValue2 = ((Integer) arrayList3.get(i15 + 1)).intValue();
                            }
                            int i29 = iIntValue6 - i9;
                            int i210 = (iIntValue2 - iIntValue6) - 1;
                            System.arraycopy(fArr3, iIntValue6 + iIntValue6 + 2, fArr4, (i29 + i29) - (i15 + i15), i210 + i210);
                            i15++;
                            z6 = z6;
                        }
                        z9 = z6;
                        iArr4 = new int[arrayList3.size()];
                        while (i16 < arrayList3.size()) {
                            iArr4[i16] = ((((Integer) arrayList3.get(i16)).intValue() - i9) - i16) - 1;
                        }
                        tVar = new t(iArr4, new int[arrayList3.size() + 1], iArrCopyOfRange, fArrCopyOfRange);
                    }
                    arrayList.add(tVar);
                    arrayList3.clear();
                    i9 = i14;
                } else {
                    iArrCopyOfRange = u.f4203b;
                    fArrCopyOfRange = u.f4204c;
                    zIsEmpty = arrayList3.isEmpty();
                    if (iArr != iArrCopyOfRange) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (zIsEmpty) {
                        if (z8) {
                            iArrCopyOfRange = Arrays.copyOfRange(iArr, i9 + i9, iIntValue + iIntValue);
                        } else {
                            fArrCopyOfRange = Arrays.copyOfRange(fArrM, i9 + i9, iIntValue + iIntValue);
                        }
                        iArr3 = iArr;
                        fArr2 = fArrM;
                        tVar = new t(new int[0], new int[1], iArrCopyOfRange, fArrCopyOfRange);
                        i14 = iIntValue;
                        z9 = z6;
                    } else {
                        iArr3 = iArr;
                        fArr2 = fArrM;
                        if (z8) {
                            int i211 = iIntValue - i9;
                            int size5 = arrayList3.size();
                            iArrCopyOfRange = new int[(i211 + i211) - (size5 + size5)];
                        } else {
                            int i212 = iIntValue - i9;
                            int size6 = arrayList3.size();
                            fArrCopyOfRange = new float[(i212 + i212) - (size6 + size6)];
                        }
                        if (true != z8) {
                            fArr3 = fArr2;
                        } else {
                            fArr3 = iArr3;
                        }
                        int i213 = i9 + i9;
                        int iIntValue7 = ((Integer) arrayList3.get(0)).intValue() - i9;
                        if (true != z8) {
                            fArr4 = fArrCopyOfRange;
                        } else {
                            fArr4 = iArrCopyOfRange;
                        }
                        i14 = iIntValue;
                        System.arraycopy(fArr3, i213, fArr4, 0, iIntValue7 + iIntValue7);
                        i15 = 0;
                        while (i15 < arrayList3.size()) {
                            int iIntValue8 = ((Integer) arrayList3.get(i15)).intValue();
                            if (i15 == arrayList3.size() - 1) {
                                iIntValue2 = i14;
                            } else {
                                iIntValue2 = ((Integer) arrayList3.get(i15 + 1)).intValue();
                            }
                            int i214 = iIntValue8 - i9;
                            int i215 = (iIntValue2 - iIntValue8) - 1;
                            System.arraycopy(fArr3, iIntValue8 + iIntValue8 + 2, fArr4, (i214 + i214) - (i15 + i15), i215 + i215);
                            i15++;
                            z6 = z6;
                        }
                        z9 = z6;
                        iArr4 = new int[arrayList3.size()];
                        while (i16 < arrayList3.size()) {
                            iArr4[i16] = ((((Integer) arrayList3.get(i16)).intValue() - i9) - i16) - 1;
                        }
                        tVar = new t(iArr4, new int[arrayList3.size() + 1], iArrCopyOfRange, fArrCopyOfRange);
                    }
                    arrayList.add(tVar);
                    arrayList3.clear();
                    i9 = i14;
                }
                i8++;
                i7 = i13;
                arrayList2 = arrayList4;
                iArr = iArr3;
                fArrM = fArr2;
                z6 = z9;
            }
            this.f4187b = arrayList;
            ((t) arrayList.get(0)).f4195d = iArrO;
            ((t) arrayList.get(0)).f4197f = fArrM3;
            ((t) go.d(arrayList)).f4196e = iArr2;
            ((t) go.d(arrayList)).f4198g = fArrM2;
            iA = fd.a(feVar.f12021g);
            iA = iA == 0 ? fd.f12009b : iA;
            i10 = iA - 1;
            if (iA != 0) {
                throw null;
            }
            this.f4188c = i10;
            iA2 = fd.a(feVar.f12022h);
            iA2 = iA2 == 0 ? fd.f12009b : iA2;
            i11 = iA2 - 1;
            if (iA2 != 0) {
                throw null;
            }
            this.f4189d = i11;
            iA3 = cz.a(feVar.f12023i);
            iA3 = iA3 == 0 ? cz.f11752a : iA3;
            i12 = iA3 - 1;
            if (iA3 != 0) {
                throw null;
            }
            this.f4190e = i12;
        }
        length = fArrM.length;
        i7 = length >> 1;
        arrayList = new ArrayList();
        arrayList2 = new ArrayList(feVar.f12019e);
        if (arrayList2.isEmpty()) {
            arrayList2.add(Integer.valueOf(i7));
        } else {
            arrayList2.add(Integer.valueOf(i7));
        }
        if ((feVar.f12016b & 32) != 0) {
            i19 = feVar.f12024j;
            i20 = fa.f12005c;
            if (i20 != 0) {
                throw null;
            }
            if ((i19 & i20) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        arrayList3 = new ArrayList();
        i8 = 0;
        i9 = 0;
        while (i8 < arrayList2.size()) {
            Integer num2 = (Integer) arrayList2.get(i8);
            iIntValue = num2.intValue();
            if (iIntValue < i7) {
                i13 = i7;
                if (iArr != u.f4203b) {
                    i18 = iIntValue + iIntValue;
                    arrayList4 = arrayList2;
                    if (iArr[i18] != iArr[i18 - 2]) {
                    }
                } else {
                    arrayList4 = arrayList2;
                    i17 = iIntValue + iIntValue;
                    if (fArrM[i17] != fArrM[i17 - 2]) {
                    }
                }
                if (z6) {
                    iArrCopyOfRange = u.f4203b;
                    fArrCopyOfRange = u.f4204c;
                    zIsEmpty = arrayList3.isEmpty();
                    if (iArr != iArrCopyOfRange) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (zIsEmpty) {
                        if (z8) {
                            iArrCopyOfRange = Arrays.copyOfRange(iArr, i9 + i9, iIntValue + iIntValue);
                        } else {
                            fArrCopyOfRange = Arrays.copyOfRange(fArrM, i9 + i9, iIntValue + iIntValue);
                        }
                        iArr3 = iArr;
                        fArr2 = fArrM;
                        tVar = new t(new int[0], new int[1], iArrCopyOfRange, fArrCopyOfRange);
                        i14 = iIntValue;
                        z9 = z6;
                    } else {
                        iArr3 = iArr;
                        fArr2 = fArrM;
                        if (z8) {
                            int i216 = iIntValue - i9;
                            int size7 = arrayList3.size();
                            iArrCopyOfRange = new int[(i216 + i216) - (size7 + size7)];
                        } else {
                            int i217 = iIntValue - i9;
                            int size8 = arrayList3.size();
                            fArrCopyOfRange = new float[(i217 + i217) - (size8 + size8)];
                        }
                        if (true != z8) {
                            fArr3 = fArr2;
                        } else {
                            fArr3 = iArr3;
                        }
                        int i218 = i9 + i9;
                        int iIntValue9 = ((Integer) arrayList3.get(0)).intValue() - i9;
                        if (true != z8) {
                            fArr4 = fArrCopyOfRange;
                        } else {
                            fArr4 = iArrCopyOfRange;
                        }
                        i14 = iIntValue;
                        System.arraycopy(fArr3, i218, fArr4, 0, iIntValue9 + iIntValue9);
                        i15 = 0;
                        while (i15 < arrayList3.size()) {
                            int iIntValue10 = ((Integer) arrayList3.get(i15)).intValue();
                            if (i15 == arrayList3.size() - 1) {
                                iIntValue2 = i14;
                            } else {
                                iIntValue2 = ((Integer) arrayList3.get(i15 + 1)).intValue();
                            }
                            int i219 = iIntValue10 - i9;
                            int i2110 = (iIntValue2 - iIntValue10) - 1;
                            System.arraycopy(fArr3, iIntValue10 + iIntValue10 + 2, fArr4, (i219 + i219) - (i15 + i15), i2110 + i2110);
                            i15++;
                            z6 = z6;
                        }
                        z9 = z6;
                        iArr4 = new int[arrayList3.size()];
                        while (i16 < arrayList3.size()) {
                            iArr4[i16] = ((((Integer) arrayList3.get(i16)).intValue() - i9) - i16) - 1;
                        }
                        tVar = new t(iArr4, new int[arrayList3.size() + 1], iArrCopyOfRange, fArrCopyOfRange);
                    }
                    arrayList.add(tVar);
                    arrayList3.clear();
                    i9 = i14;
                } else {
                    iArrCopyOfRange = u.f4203b;
                    fArrCopyOfRange = u.f4204c;
                    zIsEmpty = arrayList3.isEmpty();
                    if (iArr != iArrCopyOfRange) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (zIsEmpty) {
                        if (z8) {
                            iArrCopyOfRange = Arrays.copyOfRange(iArr, i9 + i9, iIntValue + iIntValue);
                        } else {
                            fArrCopyOfRange = Arrays.copyOfRange(fArrM, i9 + i9, iIntValue + iIntValue);
                        }
                        iArr3 = iArr;
                        fArr2 = fArrM;
                        tVar = new t(new int[0], new int[1], iArrCopyOfRange, fArrCopyOfRange);
                        i14 = iIntValue;
                        z9 = z6;
                    } else {
                        iArr3 = iArr;
                        fArr2 = fArrM;
                        if (z8) {
                            int i2111 = iIntValue - i9;
                            int size9 = arrayList3.size();
                            iArrCopyOfRange = new int[(i2111 + i2111) - (size9 + size9)];
                        } else {
                            int i2112 = iIntValue - i9;
                            int size10 = arrayList3.size();
                            fArrCopyOfRange = new float[(i2112 + i2112) - (size10 + size10)];
                        }
                        if (true != z8) {
                            fArr3 = fArr2;
                        } else {
                            fArr3 = iArr3;
                        }
                        int i2113 = i9 + i9;
                        int iIntValue11 = ((Integer) arrayList3.get(0)).intValue() - i9;
                        if (true != z8) {
                            fArr4 = fArrCopyOfRange;
                        } else {
                            fArr4 = iArrCopyOfRange;
                        }
                        i14 = iIntValue;
                        System.arraycopy(fArr3, i2113, fArr4, 0, iIntValue11 + iIntValue11);
                        i15 = 0;
                        while (i15 < arrayList3.size()) {
                            int iIntValue12 = ((Integer) arrayList3.get(i15)).intValue();
                            if (i15 == arrayList3.size() - 1) {
                                iIntValue2 = i14;
                            } else {
                                iIntValue2 = ((Integer) arrayList3.get(i15 + 1)).intValue();
                            }
                            int i2114 = iIntValue12 - i9;
                            int i2115 = (iIntValue2 - iIntValue12) - 1;
                            System.arraycopy(fArr3, iIntValue12 + iIntValue12 + 2, fArr4, (i2114 + i2114) - (i15 + i15), i2115 + i2115);
                            i15++;
                            z6 = z6;
                        }
                        z9 = z6;
                        iArr4 = new int[arrayList3.size()];
                        while (i16 < arrayList3.size()) {
                            iArr4[i16] = ((((Integer) arrayList3.get(i16)).intValue() - i9) - i16) - 1;
                        }
                        tVar = new t(iArr4, new int[arrayList3.size() + 1], iArrCopyOfRange, fArrCopyOfRange);
                    }
                    arrayList.add(tVar);
                    arrayList3.clear();
                    i9 = i14;
                }
                i8++;
                i7 = i13;
                arrayList2 = arrayList4;
                iArr = iArr3;
                fArrM = fArr2;
                z6 = z9;
            } else {
                i13 = i7;
                arrayList4 = arrayList2;
            }
            z7 = false;
            if (z6) {
                iArrCopyOfRange = u.f4203b;
                fArrCopyOfRange = u.f4204c;
                zIsEmpty = arrayList3.isEmpty();
                if (iArr != iArrCopyOfRange) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (zIsEmpty) {
                    if (z8) {
                        iArrCopyOfRange = Arrays.copyOfRange(iArr, i9 + i9, iIntValue + iIntValue);
                    } else {
                        fArrCopyOfRange = Arrays.copyOfRange(fArrM, i9 + i9, iIntValue + iIntValue);
                    }
                    iArr3 = iArr;
                    fArr2 = fArrM;
                    tVar = new t(new int[0], new int[1], iArrCopyOfRange, fArrCopyOfRange);
                    i14 = iIntValue;
                    z9 = z6;
                } else {
                    iArr3 = iArr;
                    fArr2 = fArrM;
                    if (z8) {
                        int i2116 = iIntValue - i9;
                        int size11 = arrayList3.size();
                        iArrCopyOfRange = new int[(i2116 + i2116) - (size11 + size11)];
                    } else {
                        int i2117 = iIntValue - i9;
                        int size12 = arrayList3.size();
                        fArrCopyOfRange = new float[(i2117 + i2117) - (size12 + size12)];
                    }
                    if (true != z8) {
                        fArr3 = fArr2;
                    } else {
                        fArr3 = iArr3;
                    }
                    int i2118 = i9 + i9;
                    int iIntValue13 = ((Integer) arrayList3.get(0)).intValue() - i9;
                    if (true != z8) {
                        fArr4 = fArrCopyOfRange;
                    } else {
                        fArr4 = iArrCopyOfRange;
                    }
                    i14 = iIntValue;
                    System.arraycopy(fArr3, i2118, fArr4, 0, iIntValue13 + iIntValue13);
                    i15 = 0;
                    while (i15 < arrayList3.size()) {
                        int iIntValue14 = ((Integer) arrayList3.get(i15)).intValue();
                        if (i15 == arrayList3.size() - 1) {
                            iIntValue2 = i14;
                        } else {
                            iIntValue2 = ((Integer) arrayList3.get(i15 + 1)).intValue();
                        }
                        int i2119 = iIntValue14 - i9;
                        int i21110 = (iIntValue2 - iIntValue14) - 1;
                        System.arraycopy(fArr3, iIntValue14 + iIntValue14 + 2, fArr4, (i2119 + i2119) - (i15 + i15), i21110 + i21110);
                        i15++;
                        z6 = z6;
                    }
                    z9 = z6;
                    iArr4 = new int[arrayList3.size()];
                    while (i16 < arrayList3.size()) {
                        iArr4[i16] = ((((Integer) arrayList3.get(i16)).intValue() - i9) - i16) - 1;
                    }
                    tVar = new t(iArr4, new int[arrayList3.size() + 1], iArrCopyOfRange, fArrCopyOfRange);
                }
                arrayList.add(tVar);
                arrayList3.clear();
                i9 = i14;
            } else {
                iArrCopyOfRange = u.f4203b;
                fArrCopyOfRange = u.f4204c;
                zIsEmpty = arrayList3.isEmpty();
                if (iArr != iArrCopyOfRange) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (zIsEmpty) {
                    if (z8) {
                        iArrCopyOfRange = Arrays.copyOfRange(iArr, i9 + i9, iIntValue + iIntValue);
                    } else {
                        fArrCopyOfRange = Arrays.copyOfRange(fArrM, i9 + i9, iIntValue + iIntValue);
                    }
                    iArr3 = iArr;
                    fArr2 = fArrM;
                    tVar = new t(new int[0], new int[1], iArrCopyOfRange, fArrCopyOfRange);
                    i14 = iIntValue;
                    z9 = z6;
                } else {
                    iArr3 = iArr;
                    fArr2 = fArrM;
                    if (z8) {
                        int i21111 = iIntValue - i9;
                        int size13 = arrayList3.size();
                        iArrCopyOfRange = new int[(i21111 + i21111) - (size13 + size13)];
                    } else {
                        int i21112 = iIntValue - i9;
                        int size14 = arrayList3.size();
                        fArrCopyOfRange = new float[(i21112 + i21112) - (size14 + size14)];
                    }
                    if (true != z8) {
                        fArr3 = fArr2;
                    } else {
                        fArr3 = iArr3;
                    }
                    int i21113 = i9 + i9;
                    int iIntValue15 = ((Integer) arrayList3.get(0)).intValue() - i9;
                    if (true != z8) {
                        fArr4 = fArrCopyOfRange;
                    } else {
                        fArr4 = iArrCopyOfRange;
                    }
                    i14 = iIntValue;
                    System.arraycopy(fArr3, i21113, fArr4, 0, iIntValue15 + iIntValue15);
                    i15 = 0;
                    while (i15 < arrayList3.size()) {
                        int iIntValue16 = ((Integer) arrayList3.get(i15)).intValue();
                        if (i15 == arrayList3.size() - 1) {
                            iIntValue2 = i14;
                        } else {
                            iIntValue2 = ((Integer) arrayList3.get(i15 + 1)).intValue();
                        }
                        int i21114 = iIntValue16 - i9;
                        int i21115 = (iIntValue2 - iIntValue16) - 1;
                        System.arraycopy(fArr3, iIntValue16 + iIntValue16 + 2, fArr4, (i21114 + i21114) - (i15 + i15), i21115 + i21115);
                        i15++;
                        z6 = z6;
                    }
                    z9 = z6;
                    iArr4 = new int[arrayList3.size()];
                    while (i16 < arrayList3.size()) {
                        iArr4[i16] = ((((Integer) arrayList3.get(i16)).intValue() - i9) - i16) - 1;
                    }
                    tVar = new t(iArr4, new int[arrayList3.size() + 1], iArrCopyOfRange, fArrCopyOfRange);
                }
                arrayList.add(tVar);
                arrayList3.clear();
                i9 = i14;
            }
            i8++;
            i7 = i13;
            arrayList2 = arrayList4;
            iArr = iArr3;
            fArrM = fArr2;
            z6 = z9;
        }
        this.f4187b = arrayList;
        ((t) arrayList.get(0)).f4195d = iArrO;
        ((t) arrayList.get(0)).f4197f = fArrM3;
        ((t) go.d(arrayList)).f4196e = iArr2;
        ((t) go.d(arrayList)).f4198g = fArrM2;
        iA = fd.a(feVar.f12021g);
        if (iA == 0) {
        }
        i10 = iA - 1;
        if (iA != 0) {
            throw null;
        }
        this.f4188c = i10;
        iA2 = fd.a(feVar.f12022h);
        if (iA2 == 0) {
        }
        i11 = iA2 - 1;
        if (iA2 != 0) {
            throw null;
        }
        this.f4189d = i11;
        iA3 = cz.a(feVar.f12023i);
        if (iA3 == 0) {
        }
        i12 = iA3 - 1;
        if (iA3 != 0) {
            throw null;
        }
        this.f4190e = i12;
    }
}
