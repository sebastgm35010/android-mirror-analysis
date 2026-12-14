package com.google.android.libraries.navigation.internal.aeu;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class cw extends an {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ReferenceQueue f18723b = new ReferenceQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentMap f18724c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f18722a = Logger.getLogger(cw.class.getName());

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw(com.google.android.libraries.navigation.internal.aer.bd bdVar) {
        super(bdVar);
        ReferenceQueue referenceQueue = f18723b;
        ConcurrentMap concurrentMap = f18724c;
        new cv(this, bdVar, referenceQueue, concurrentMap);
    }
}
