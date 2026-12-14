package com.google.android.libraries.navigation.internal.aeu;

import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Logger f18853a = Logger.getLogger(com.google.android.libraries.navigation.internal.aer.g.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18854b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.aj f18855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Collection f18856d;

    public p(com.google.android.libraries.navigation.internal.aer.aj ajVar, long j7, String str) {
        com.google.android.libraries.navigation.internal.ya.ar.r(str, "description");
        com.google.android.libraries.navigation.internal.ya.ar.r(ajVar, "logId");
        this.f18855c = ajVar;
        this.f18856d = null;
        com.google.android.libraries.navigation.internal.aer.ad adVar = new com.google.android.libraries.navigation.internal.aer.ad();
        adVar.f18313a = String.valueOf(str).concat(" created");
        adVar.f18314b = com.google.android.libraries.navigation.internal.aer.ae.CT_INFO;
        adVar.b(j7);
        b(adVar.a());
    }

    static void a(com.google.android.libraries.navigation.internal.aer.aj ajVar, Level level, String str) {
        Logger logger = f18853a;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, "[" + String.valueOf(ajVar) + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    final void b(com.google.android.libraries.navigation.internal.aer.af afVar) {
        Level level;
        int iOrdinal = afVar.f18323b.ordinal();
        if (iOrdinal != 2) {
            level = iOrdinal != 3 ? Level.FINEST : Level.FINE;
        } else {
            level = Level.FINER;
        }
        c(afVar);
        a(this.f18855c, level, afVar.f18322a);
    }

    final void c(com.google.android.libraries.navigation.internal.aer.af afVar) {
        synchronized (this.f18854b) {
        }
    }
}
