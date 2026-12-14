package com.google.android.libraries.navigation.internal.mw;

import com.google.android.libraries.navigation.internal.yc.fu;
import h6.f;
import j$.util.DesugarTimeZone;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fu f29111a = fu.o(TimeZone.getAvailableIDs());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TimeZone f29112b = DesugarTimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentHashMap f29113c = new ConcurrentHashMap();

    @Override // h6.f
    public final Set getAvailableIDs() {
        return f29111a;
    }

    @Override // h6.f
    public final DateTimeZone getZone(String str) {
        if (str == null) {
            return DateTimeZone.UTC;
        }
        ConcurrentHashMap concurrentHashMap = f29113c;
        DateTimeZone bVar = (DateTimeZone) concurrentHashMap.get(str);
        if (bVar == null) {
            TimeZone timeZone = DesugarTimeZone.getTimeZone(str);
            bVar = (timeZone == null || timeZone.hasSameRules(f29112b)) ? DateTimeZone.UTC : new b(timeZone);
            DateTimeZone dateTimeZone = (DateTimeZone) concurrentHashMap.putIfAbsent(str, bVar);
            if (dateTimeZone != null) {
                return dateTimeZone;
            }
        }
        return bVar;
    }
}
