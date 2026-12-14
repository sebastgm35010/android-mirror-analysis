package com.google.android.libraries.navigation.internal.ze;

import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
final class bw implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Runnable f42338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bx f42339b;

    public bw(bx bxVar) {
        this.f42339b = bxVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        if (r1 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0046, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
    
        r11.f42338a.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0053, code lost:
    
        r11.f42338a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0059, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005b, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005d, code lost:
    
        com.google.android.libraries.navigation.internal.ze.bx.f42340a.a().logp(java.util.logging.Level.SEVERE, "com.google.common.util.concurrent.SequentialExecutor$QueueWorker", "workOnQueue", "Exception while executing runnable " + java.lang.String.valueOf(r11.f42338a), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
    
        r11.f42338a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0086, code lost:
    
        r11.f42338a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0088, code lost:
    
        throw r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r11 = this;
            r0 = 0
            r1 = r0
        L2:
            r2 = 1
            com.google.android.libraries.navigation.internal.ze.bx r3 = r11.f42339b     // Catch: java.lang.Throwable -> L57
            java.util.Deque r3 = r3.f42341b     // Catch: java.lang.Throwable -> L57
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L57
            if (r0 != 0) goto L2a
            com.google.android.libraries.navigation.internal.ze.bx r0 = r11.f42339b     // Catch: java.lang.Throwable -> L1f
            int r4 = r0.f42343d     // Catch: java.lang.Throwable -> L1f
            r5 = 4
            if (r4 != r5) goto L21
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L46
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Error -> L1c
            r0.interrupt()     // Catch: java.lang.Error -> L1c
            return
        L1c:
            r0 = move-exception
            goto L95
        L1f:
            r0 = move-exception
            goto L89
        L21:
            long r6 = r0.f42342c     // Catch: java.lang.Throwable -> L1f
            r8 = 1
            long r6 = r6 + r8
            r0.f42342c = r6     // Catch: java.lang.Throwable -> L1f
            r0.f42343d = r5     // Catch: java.lang.Throwable -> L1f
        L2a:
            com.google.android.libraries.navigation.internal.ze.bx r0 = r11.f42339b     // Catch: java.lang.Throwable -> L1f
            java.util.Deque r0 = r0.f42341b     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L1f
            java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch: java.lang.Throwable -> L1f
            r11.f42338a = r0     // Catch: java.lang.Throwable -> L1f
            if (r0 != 0) goto L47
            com.google.android.libraries.navigation.internal.ze.bx r0 = r11.f42339b     // Catch: java.lang.Throwable -> L1f
            r0.f42343d = r2     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L46
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Error -> L1c
            r0.interrupt()     // Catch: java.lang.Error -> L1c
        L46:
            return
        L47:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1f
            boolean r0 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L57
            r1 = r1 | r0
            r0 = 0
            java.lang.Runnable r3 = r11.f42338a     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r3.run()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r11.f42338a = r0     // Catch: java.lang.Throwable -> L57
        L55:
            r0 = r2
            goto L2
        L57:
            r0 = move-exception
            goto L8b
        L59:
            r3 = move-exception
            goto L86
        L5b:
            r3 = move-exception
            r9 = r3
            com.google.android.libraries.navigation.internal.ze.bg r3 = com.google.android.libraries.navigation.internal.ze.bx.f42340a     // Catch: java.lang.Throwable -> L59
            java.util.logging.Logger r4 = r3.a()     // Catch: java.lang.Throwable -> L59
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L59
            java.lang.String r6 = "com.google.common.util.concurrent.SequentialExecutor$QueueWorker"
            java.lang.String r7 = "workOnQueue"
            java.lang.Runnable r3 = r11.f42338a     // Catch: java.lang.Throwable -> L59
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L59
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L59
            r8.<init>()     // Catch: java.lang.Throwable -> L59
            java.lang.String r10 = "Exception while executing runnable "
            r8.append(r10)     // Catch: java.lang.Throwable -> L59
            r8.append(r3)     // Catch: java.lang.Throwable -> L59
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L59
            r4.logp(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L59
            r11.f42338a = r0     // Catch: java.lang.Throwable -> L57
            goto L55
        L86:
            r11.f42338a = r0     // Catch: java.lang.Throwable -> L57
            throw r3     // Catch: java.lang.Throwable -> L57
        L89:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1f
            throw r0     // Catch: java.lang.Throwable -> L57
        L8b:
            if (r1 == 0) goto L94
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Error -> L1c
            r1.interrupt()     // Catch: java.lang.Error -> L1c
        L94:
            throw r0     // Catch: java.lang.Error -> L1c
        L95:
            com.google.android.libraries.navigation.internal.ze.bx r1 = r11.f42339b
            java.util.Deque r1 = r1.f42341b
            monitor-enter(r1)
            com.google.android.libraries.navigation.internal.ze.bx r3 = r11.f42339b     // Catch: java.lang.Throwable -> La0
            r3.f42343d = r2     // Catch: java.lang.Throwable -> La0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La0
            throw r0
        La0:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.ze.bw.run():void");
    }

    public final String toString() {
        String str;
        Runnable runnable = this.f42338a;
        if (runnable != null) {
            return com.google.android.libraries.navigation.internal.b.b.n(runnable, "SequentialExecutorWorker{running=", "}");
        }
        int i7 = this.f42339b.f42343d;
        if (i7 == 1) {
            str = "IDLE";
        } else if (i7 == 2) {
            str = "QUEUING";
        } else if (i7 != 3) {
            str = i7 != 4 ? BuildConfig.TRAVIS : "RUNNING";
        } else {
            str = "QUEUED";
        }
        return com.google.android.libraries.navigation.internal.b.b.g(str, "SequentialExecutorWorker{state=", "}");
    }
}
