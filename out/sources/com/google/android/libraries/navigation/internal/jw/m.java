package com.google.android.libraries.navigation.internal.jw;

import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f27145a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.jw.m");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f27146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f27147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile ScheduledFuture f27148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentLinkedQueue f27149e = new ConcurrentLinkedQueue();

    public m(bl blVar, com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f27147c = blVar;
        this.f27146b = aVar;
    }
}
