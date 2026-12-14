package com.google.android.libraries.navigation.internal.aer;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ag f18327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentNavigableMap f18328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentMap f18329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentMap f18330d;

    static {
        Logger.getLogger(ag.class.getName());
        f18327a = new ag();
    }

    public ag() {
        new ConcurrentSkipListMap();
        this.f18328b = new ConcurrentSkipListMap();
        this.f18329c = new ConcurrentHashMap();
        this.f18330d = new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public static void a(Map map, ai aiVar) {
    }

    public static void b(Map map, ai aiVar) {
    }
}
