package o5;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public enum a {
    S1_1,
    S2_1,
    S3_1,
    S3_2,
    S3_3,
    S3_6;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static a[] valuesCustom() {
        a[] aVarArrValuesCustom = values();
        return (a[]) Arrays.copyOf(aVarArrValuesCustom, aVarArrValuesCustom.length);
    }
}
