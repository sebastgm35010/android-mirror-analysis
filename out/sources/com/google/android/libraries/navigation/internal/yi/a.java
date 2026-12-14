package com.google.android.libraries.navigation.internal.yi;

import java.util.logging.Filter;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends com.google.android.libraries.navigation.internal.yg.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f40421a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Logger f40422b;

    public a(Logger logger) {
        this.f40422b = logger;
    }

    private static void f(Logger logger, LogRecord logRecord) {
        Logger parent;
        for (Handler handler : logger.getHandlers()) {
            handler.publish(logRecord);
        }
        if (!logger.getUseParentHandlers() || (parent = logger.getParent()) == null) {
            return;
        }
        f(parent, logRecord);
    }

    @Override // com.google.android.libraries.navigation.internal.yg.j
    public final String a() {
        return this.f40422b.getName();
    }

    @Override // com.google.android.libraries.navigation.internal.yg.j
    public final boolean d(Level level) {
        return this.f40422b.isLoggable(level);
    }

    public final void e(LogRecord logRecord, boolean z6) {
        if (!z6 || this.f40422b.isLoggable(logRecord.getLevel())) {
            this.f40422b.log(logRecord);
            return;
        }
        Filter filter = this.f40422b.getFilter();
        if (filter != null) {
            filter.isLoggable(logRecord);
        }
        if (this.f40422b.getClass() == Logger.class || f40421a) {
            f(this.f40422b, logRecord);
            return;
        }
        Logger logger = Logger.getLogger(String.valueOf(this.f40422b.getName()).concat(".__forced__"));
        try {
            logger.setLevel(Level.ALL);
            logger.log(logRecord);
        } catch (SecurityException unused) {
            f40421a = true;
            Logger.getLogger("").logp(Level.SEVERE, "com.google.common.flogger.backend.system.AbstractBackend", "forceLoggingViaChildLogger", "Forcing log statements with Flogger has been partially disabled.\nThe Flogger library cannot modify logger log levels, which is necessary to force log statements. This is likely due to an installed SecurityManager.\nForced log statements will still be published directly to log handlers, but will not be visible to the 'log(LogRecord)' method of Logger subclasses.\n");
            f(this.f40422b, logRecord);
        }
    }
}
