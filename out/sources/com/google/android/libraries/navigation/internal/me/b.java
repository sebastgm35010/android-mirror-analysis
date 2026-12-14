package com.google.android.libraries.navigation.internal.me;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadFactory f28673b;

    public /* synthetic */ b(int i7, ThreadFactory threadFactory) {
        this.f28672a = i7;
        this.f28673b = threadFactory;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable runnable) {
        final int i7;
        final int i8;
        int i9 = 0;
        while (true) {
            i7 = this.f28672a;
            int[] iArr = c.f28675b;
            int length = iArr.length;
            i8 = 10;
            if (i9 >= 10) {
                break;
            }
            i8 = i9 + 1;
            if (i7 >= iArr[i9]) {
                break;
            }
            i9 = i8;
        }
        Thread threadNewThread = this.f28673b.newThread(new Runnable() { // from class: com.google.android.libraries.navigation.internal.me.a
            @Override // java.lang.Runnable
            public final void run() {
                int i10 = i8;
                if (i10 <= 0 || i10 > 10) {
                    throw new IllegalArgumentException("Invalid java priority: " + i10);
                }
                int i11 = i7;
                if (c.f28675b[i10 - 1] != i11 || c.f28674a) {
                    Process.setThreadPriority(i11);
                }
                runnable.run();
            }
        });
        threadNewThread.setPriority(i8);
        return threadNewThread;
    }
}
