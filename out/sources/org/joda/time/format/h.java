package org.joda.time.format;

import java.io.Writer;
import java.util.Locale;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
class h implements m {
    private h(g gVar) {
    }

    static m a(g gVar) {
        if (gVar == null) {
            return null;
        }
        return new h(gVar);
    }

    @Override // org.joda.time.format.m
    public int g() {
        throw null;
    }

    @Override // org.joda.time.format.m
    public void i(Appendable appendable, long j7, org.joda.time.a aVar, int i7, DateTimeZone dateTimeZone, Locale locale) {
        if (appendable instanceof StringBuffer) {
            throw null;
        }
        if (appendable instanceof Writer) {
            throw null;
        }
        new StringBuffer(g());
        throw null;
    }
}
