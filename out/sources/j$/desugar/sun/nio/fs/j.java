package j$.desugar.sun.nio.fs;

import j$.nio.file.EnumC0861a;

/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f48023a;

    static {
        int[] iArr = new int[EnumC0861a.values().length];
        f48023a = iArr;
        try {
            iArr[EnumC0861a.READ.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f48023a[EnumC0861a.WRITE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f48023a[EnumC0861a.EXECUTE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
