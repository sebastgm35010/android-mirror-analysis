package com.google.android.libraries.navigation.internal.qh;

import com.google.android.libraries.navigation.internal.ya.bj;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.za.k;
import com.huawei.hms.framework.common.ContainerUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final bj f33716i = bj.e(",");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final bj f33717j = bj.e(ContainerUtils.FIELD_DELIMITER);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f33718k = new int[0];

    public static URL i(String str) {
        int iLastIndexOf;
        int iIndexOf = str.indexOf(61);
        try {
            if (str.contains("?") || iIndexOf == -1 || (iLastIndexOf = str.lastIndexOf(47, iIndexOf)) == -1) {
                return new URL(str);
            }
            return new URL(str.substring(0, iLastIndexOf) + "?" + str.substring(iLastIndexOf + 1));
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    public static int[] j(String str) {
        List listI = f33716i.i(str);
        int size = listI.size();
        int[] iArr = new int[size];
        for (int i7 = 0; i7 < size; i7++) {
            try {
                long j7 = Long.parseLong((String) listI.get(i7), 16);
                if (j7 > 2147483647L) {
                    j7 -= 4294967296L;
                }
                iArr[i7] = (int) k.b(j7, -2147483648L, 2147483647L);
            } catch (NumberFormatException unused) {
                iArr[i7] = 0;
            }
        }
        return iArr;
    }

    public abstract float a();

    public abstract int b();

    public abstract int c();

    public abstract int d();

    public abstract int e();

    public abstract er f();

    public abstract String g();

    public abstract boolean h();
}
