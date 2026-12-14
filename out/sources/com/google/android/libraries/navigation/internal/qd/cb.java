package com.google.android.libraries.navigation.internal.qd;

/* JADX INFO: loaded from: classes4.dex */
final class cb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cd f33475a;

    public cb(cd cdVar) {
        this.f33475a = cdVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0033 A[Catch: all -> 0x0037, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0037, blocks: (B:14:0x0019, B:22:0x0033, B:67:0x0083, B:66:0x0080, B:15:0x0021, B:16:0x0023, B:44:0x0054, B:46:0x0058, B:49:0x0065, B:59:0x0076, B:58:0x0073, B:61:0x0078, B:63:0x007b), top: B:91:0x0019, inners: #5, #7 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0049 A[Catch: all -> 0x0047, TryCatch #3 {all -> 0x0047, blocks: (B:28:0x003c, B:30:0x0042, B:36:0x004b, B:35:0x0049), top: B:89:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0096 A[Catch: all -> 0x0094, TryCatch #2 {all -> 0x0094, blocks: (B:70:0x0087, B:72:0x008f, B:78:0x009a, B:77:0x0096), top: B:87:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0054, code lost:
    
        r1 = r2.f33485c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0056, code lost:
    
        if (r1 == null) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0058, code lost:
    
        r2 = com.google.android.libraries.navigation.internal.nk.e.c("Cache commit pass ", r2.f33483a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0060, code lost:
    
        r1.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0063, code lost:
    
        if (r2 == null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0065, code lost:
    
        androidx.tracing.Trace.endSection();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x006b, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x006c, code lost:
    
        if (r2 != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x006e, code lost:
    
        androidx.tracing.Trace.endSection();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0072, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0073, code lost:
    
        r1.addSuppressed(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0076, code lost:
    
        throw r1;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r5 = this;
            com.google.android.libraries.navigation.internal.qd.cd r0 = r5.f33475a
            monitor-enter(r0)
            com.google.android.libraries.navigation.internal.qd.cd r1 = r5.f33475a     // Catch: java.lang.Throwable -> L11
            int r2 = r1.f33487e     // Catch: java.lang.Throwable -> L11
            int r3 = com.google.android.libraries.navigation.internal.qd.cc.f33477b     // Catch: java.lang.Throwable -> L11
            if (r2 == r3) goto L14
            int r3 = com.google.android.libraries.navigation.internal.qd.cc.f33478c     // Catch: java.lang.Throwable -> L11
            if (r2 == r3) goto L14
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return
        L11:
            r1 = move-exception
            goto L9e
        L14:
            int r2 = com.google.android.libraries.navigation.internal.qd.cc.f33480e     // Catch: java.lang.Throwable -> L11
            r1.f33487e = r2     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            java.lang.String r0 = "Cache commit run "
            com.google.android.libraries.navigation.internal.acg.an r1 = r1.f33483a     // Catch: java.lang.Throwable -> L37
            com.google.android.libraries.navigation.internal.nk.d r0 = com.google.android.libraries.navigation.internal.nk.e.c(r0, r1)     // Catch: java.lang.Throwable -> L37
        L21:
            com.google.android.libraries.navigation.internal.qd.cd r1 = r5.f33475a     // Catch: java.lang.Throwable -> L69
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L69
            com.google.android.libraries.navigation.internal.qd.cd r2 = r5.f33475a     // Catch: java.lang.Throwable -> L4f
            int r3 = r2.f33487e     // Catch: java.lang.Throwable -> L4f
            int r4 = com.google.android.libraries.navigation.internal.qd.cc.f33479d     // Catch: java.lang.Throwable -> L4f
            if (r3 != r4) goto L51
            int r3 = com.google.android.libraries.navigation.internal.qd.cc.f33476a     // Catch: java.lang.Throwable -> L4f
            r2.f33487e = r3     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L39
            androidx.tracing.Trace.endSection()     // Catch: java.lang.Throwable -> L37
            goto L39
        L37:
            r0 = move-exception
            goto L84
        L39:
            com.google.android.libraries.navigation.internal.qd.cd r2 = r5.f33475a
            monitor-enter(r2)
            com.google.android.libraries.navigation.internal.qd.cd r0 = r5.f33475a     // Catch: java.lang.Throwable -> L47
            int r1 = r0.f33487e     // Catch: java.lang.Throwable -> L47
            if (r1 == r4) goto L49
            int r4 = com.google.android.libraries.navigation.internal.qd.cc.f33480e     // Catch: java.lang.Throwable -> L47
            if (r1 != r4) goto L4b
            goto L49
        L47:
            r0 = move-exception
            goto L4d
        L49:
            r0.f33487e = r3     // Catch: java.lang.Throwable -> L47
        L4b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L47
            return
        L4d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L47
            throw r0
        L4f:
            r2 = move-exception
            goto L77
        L51:
            r2.f33487e = r4     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4f
            com.google.android.libraries.navigation.internal.qe.d r1 = r2.f33485c     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto L21
            java.lang.String r3 = "Cache commit pass "
            com.google.android.libraries.navigation.internal.acg.an r2 = r2.f33483a     // Catch: java.lang.Throwable -> L69
            com.google.android.libraries.navigation.internal.nk.d r2 = com.google.android.libraries.navigation.internal.nk.e.c(r3, r2)     // Catch: java.lang.Throwable -> L69
            r1.d()     // Catch: java.lang.Throwable -> L6b
            if (r2 == 0) goto L21
            androidx.tracing.Trace.endSection()     // Catch: java.lang.Throwable -> L69
            goto L21
        L69:
            r1 = move-exception
            goto L79
        L6b:
            r1 = move-exception
            if (r2 == 0) goto L76
            androidx.tracing.Trace.endSection()     // Catch: java.lang.Throwable -> L72
            goto L76
        L72:
            r2 = move-exception
            r1.addSuppressed(r2)     // Catch: java.lang.Throwable -> L69
        L76:
            throw r1     // Catch: java.lang.Throwable -> L69
        L77:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4f
            throw r2     // Catch: java.lang.Throwable -> L69
        L79:
            if (r0 == 0) goto L83
            androidx.tracing.Trace.endSection()     // Catch: java.lang.Throwable -> L7f
            goto L83
        L7f:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.lang.Throwable -> L37
        L83:
            throw r1     // Catch: java.lang.Throwable -> L37
        L84:
            com.google.android.libraries.navigation.internal.qd.cd r1 = r5.f33475a
            monitor-enter(r1)
            com.google.android.libraries.navigation.internal.qd.cd r2 = r5.f33475a     // Catch: java.lang.Throwable -> L94
            int r3 = r2.f33487e     // Catch: java.lang.Throwable -> L94
            int r4 = com.google.android.libraries.navigation.internal.qd.cc.f33479d     // Catch: java.lang.Throwable -> L94
            if (r3 == r4) goto L96
            int r4 = com.google.android.libraries.navigation.internal.qd.cc.f33480e     // Catch: java.lang.Throwable -> L94
            if (r3 != r4) goto L9a
            goto L96
        L94:
            r0 = move-exception
            goto L9c
        L96:
            int r3 = com.google.android.libraries.navigation.internal.qd.cc.f33476a     // Catch: java.lang.Throwable -> L94
            r2.f33487e = r3     // Catch: java.lang.Throwable -> L94
        L9a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L94
            throw r0
        L9c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L94
            throw r0
        L9e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.qd.cb.run():void");
    }
}
