package com.google.android.libraries.navigation.internal.ym;

/* JADX INFO: loaded from: classes4.dex */
final class g implements e {
    private static final int c(StackTraceElement[] stackTraceElementArr, Class cls, int i7) {
        String name = cls.getName();
        boolean z6 = false;
        while (i7 < stackTraceElementArr.length) {
            if (stackTraceElementArr[i7].getClassName().equals(name)) {
                z6 = true;
            } else if (z6) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.ym.e
    public final StackTraceElement a(Class cls, int i7) {
        b.a(i7 >= 0, "skipFrames must be >= 0");
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iC = c(stackTrace, cls, i7 + 1);
        if (iC != -1) {
            return stackTrace[iC];
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.ym.e
    public final StackTraceElement[] b(Class cls, int i7) {
        b.a(i7 == -1 || i7 > 0, "maxDepth must be > 0 or -1");
        b.a(true, "skipFrames must be >= 0");
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iC = c(stackTrace, cls, 3);
        if (iC == -1) {
            return new StackTraceElement[0];
        }
        int length = stackTrace.length - iC;
        if (i7 <= 0 || i7 >= length) {
            i7 = length;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i7];
        System.arraycopy(stackTrace, iC, stackTraceElementArr, 0, i7);
        return stackTraceElementArr;
    }
}
