package j3;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public enum e {
    AES,
    Base64;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static e[] valuesCustom() {
        e[] eVarArrValuesCustom = values();
        return (e[]) Arrays.copyOf(eVarArrValuesCustom, eVarArrValuesCustom.length);
    }
}
