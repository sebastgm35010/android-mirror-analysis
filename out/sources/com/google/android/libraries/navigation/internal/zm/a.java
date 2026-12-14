package com.google.android.libraries.navigation.internal.zm;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static List a(String str) {
        int i7;
        int i8;
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        int length = strArrSplit.length;
        if (length != 0) {
            int iMax = 20;
            if (length != 1) {
                Class cls = Integer.TYPE;
                int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, length, length);
                int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, length, length);
                int[] iArr3 = new int[length];
                int[] iArr4 = new int[length];
                for (String str2 : strArrSplit) {
                    iMax = Math.max(iMax, str2.length());
                }
                int i9 = 0;
                while (i9 < length) {
                    iArr[i9][i9] = iMax - strArrSplit[i9].length();
                    int i10 = i9 + 1;
                    for (int i11 = i10; i11 < length; i11++) {
                        int[] iArr5 = iArr[i9];
                        iArr5[i11] = (iArr5[i11 - 1] - strArrSplit[i11].length()) - 1;
                    }
                    i9 = i10;
                }
                for (int i12 = 0; i12 < length; i12++) {
                    for (int i13 = 0; i13 < length; i13++) {
                        int i14 = iArr[i12][i13];
                        if (i14 < 0) {
                            iArr2[i12][i13] = Integer.MAX_VALUE;
                        } else {
                            iArr2[i12][i13] = i14 < 46341 ? i14 * i14 : Integer.MAX_VALUE;
                        }
                    }
                }
                iArr3[0] = iArr2[0][0];
                for (int i15 = 1; i15 < length; i15++) {
                    iArr3[i15] = Integer.MAX_VALUE;
                    int i16 = iArr2[0][i15];
                    if (i16 != Integer.MAX_VALUE) {
                        iArr3[i15] = i16;
                        iArr4[i15] = 0;
                    }
                    int i17 = 0;
                    while (i17 < i15) {
                        int i18 = i17 + 1;
                        int i19 = iArr3[i17];
                        if (i19 != Integer.MAX_VALUE && (i7 = iArr2[i18][i15]) != Integer.MAX_VALUE && (i8 = i7 + i19) < iArr3[i15]) {
                            iArr3[i15] = i8;
                            iArr4[i15] = i18;
                        }
                        i17 = i18;
                    }
                }
                b(iArr4, length, strArrSplit, arrayList);
                return arrayList;
            }
            if (str.length() <= 20) {
                arrayList.add(str);
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) str, 0, 20);
                sb.append((char) 8230);
                arrayList.add(sb.toString());
            }
        }
        return arrayList;
    }

    private static void b(int[] iArr, int i7, String[] strArr, List list) {
        int i8 = i7 - 1;
        int i9 = iArr[i8];
        if (i9 > 0) {
            b(iArr, i9, strArr, list);
        }
        StringBuilder sb = new StringBuilder();
        for (int i10 = iArr[i8]; i10 < i8; i10++) {
            sb.append(strArr[i10]);
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        sb.append(strArr[i8]);
        list.add(sb.toString());
    }
}
