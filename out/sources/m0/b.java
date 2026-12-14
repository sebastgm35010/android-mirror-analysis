package m0;

import java.net.URI;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f53370a = Logger.getLogger(b.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f53371b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f53372c = 5;

    public static class a extends c.k {
        public boolean B;
        public boolean C = true;

        public static g c() {
            return g.b();
        }
    }

    public static e a(String str, a aVar) {
        return b(new URI(str), aVar);
    }

    public static e b(URI uri, a aVar) {
        c cVar;
        String str;
        if (aVar == null) {
            aVar = new a();
        }
        h.a aVarB = h.b(uri);
        URI uri2 = aVarB.f53469a;
        String str2 = aVarB.f53470b;
        ConcurrentHashMap concurrentHashMap = f53371b;
        boolean z6 = aVar.B || !aVar.C || (concurrentHashMap.containsKey(str2) && ((c) concurrentHashMap.get(str2)).f53394t.containsKey(uri2.getPath()));
        String query = uri2.getQuery();
        if (query != null && ((str = aVar.f59057q) == null || str.isEmpty())) {
            aVar.f59057q = query;
        }
        if (z6) {
            Logger logger = f53370a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(String.format("ignoring socket cache for %s", uri2));
            }
            cVar = new c(uri2, aVar);
        } else {
            if (!concurrentHashMap.containsKey(str2)) {
                Logger logger2 = f53370a;
                if (logger2.isLoggable(Level.FINE)) {
                    logger2.fine(String.format("new io instance for %s", uri2));
                }
                concurrentHashMap.putIfAbsent(str2, new c(uri2, aVar));
            }
            cVar = (c) concurrentHashMap.get(str2);
        }
        return cVar.Y(uri2.getPath(), aVar);
    }
}
