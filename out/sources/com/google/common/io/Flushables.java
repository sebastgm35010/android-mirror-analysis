package com.google.common.io;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import java.io.Flushable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
public final class Flushables {
    private static final Logger logger = Logger.getLogger(Flushables.class.getName());

    private Flushables() {
    }

    public static void flush(Flushable flushable, boolean z6) throws IOException {
        try {
            flushable.flush();
        } catch (IOException e7) {
            if (!z6) {
                throw e7;
            }
            logger.log(Level.WARNING, "IOException thrown while flushing Flushable.", (Throwable) e7);
        }
    }

    public static void flushQuietly(Flushable flushable) {
        try {
            flush(flushable, true);
        } catch (IOException e7) {
            logger.log(Level.SEVERE, "IOException should not have been thrown.", (Throwable) e7);
        }
    }
}
