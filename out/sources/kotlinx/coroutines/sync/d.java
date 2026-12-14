package kotlinx.coroutines.sync;

import kotlinx.coroutines.internal.z;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z f53219a = new z("LOCK_FAIL");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z f53220b = new z("UNLOCK_FAIL");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z f53221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z f53222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f53223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f53224f;

    static {
        z zVar = new z("LOCKED");
        f53221c = zVar;
        z zVar2 = new z("UNLOCKED");
        f53222d = zVar2;
        f53223e = new a(zVar);
        f53224f = new a(zVar2);
    }

    public static final b a(boolean z6) {
        return new c(z6);
    }

    public static /* synthetic */ b b(boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        return a(z6);
    }
}
