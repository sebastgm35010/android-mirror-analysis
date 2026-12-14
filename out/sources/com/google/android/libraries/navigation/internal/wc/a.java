package com.google.android.libraries.navigation.internal.wc;

import android.os.Debug;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.android.libraries.navigation.internal.wb.b {
    public a() {
        super((ThreadFactory) null, 3000);
    }

    @Override // com.google.android.libraries.navigation.internal.wb.b
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final synchronized com.google.android.libraries.navigation.internal.wa.a a() {
        Debug.MemoryInfo memoryInfo;
        long j7;
        long j8;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        long nativeHeapAllocatedSize;
        long totalPss;
        memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        com.google.android.libraries.navigation.internal.wa.b bVarC = com.google.android.libraries.navigation.internal.wa.b.c();
        j7 = memoryInfo.otherPrivateDirty;
        j8 = memoryInfo.otherPss;
        j9 = memoryInfo.dalvikPrivateDirty;
        j10 = memoryInfo.dalvikPss;
        j11 = bVarC.f38191n;
        j12 = bVarC.f38192o;
        j13 = bVarC.f38193p;
        nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
        totalPss = memoryInfo.getTotalPss();
        return new com.google.android.libraries.navigation.internal.wa.a(com.google.android.libraries.navigation.internal.wa.a.b(j7), com.google.android.libraries.navigation.internal.wa.a.b(j8), com.google.android.libraries.navigation.internal.wa.a.b(j9), com.google.android.libraries.navigation.internal.wa.a.b(j10), j11, j12, j13, nativeHeapAllocatedSize, com.google.android.libraries.navigation.internal.wa.a.b(totalPss), com.google.android.libraries.navigation.internal.wa.a.a(memoryInfo, "summary.java-heap"), com.google.android.libraries.navigation.internal.wa.a.a(memoryInfo, "summary.native-heap"), com.google.android.libraries.navigation.internal.wa.a.a(memoryInfo, "summary.private-other"), com.google.android.libraries.navigation.internal.wa.a.a(memoryInfo, "summary.code"), com.google.android.libraries.navigation.internal.wa.a.a(memoryInfo, "summary.graphics"), com.google.android.libraries.navigation.internal.wa.a.a(memoryInfo, "summary.stack"), com.google.android.libraries.navigation.internal.wa.a.a(memoryInfo, "summary.system"));
    }

    public a(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService, 3000);
    }
}
