package j$.nio.file;

/* JADX INFO: renamed from: j$.nio.file.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC0879m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f48108a;

    static {
        int[] iArr = new int[FileVisitOption.values().length];
        f48108a = iArr;
        try {
            iArr[FileVisitOption.FOLLOW_LINKS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
    }
}
