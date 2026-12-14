package j$.time.format;

import java.util.Comparator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator f48270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f48271b = 0;

    static {
        new ConcurrentHashMap(16, 0.75f, 2);
        f48270a = new d();
    }

    public abstract String b(j$.time.chrono.m mVar, j$.time.temporal.p pVar, long j7, y yVar, Locale locale);

    public abstract String c(j$.time.temporal.p pVar, long j7, y yVar, Locale locale);
}
