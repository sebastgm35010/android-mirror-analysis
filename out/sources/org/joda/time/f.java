package org.joda.time;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends f6.f implements o, Serializable {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final f f59606f0 = new f(0);
    private static final long serialVersionUID = 2471658376918L;

    public f(long j7) {
        super(j7);
    }

    public static f b(long j7) {
        return j7 == 0 ? f59606f0 : new f(g6.g.e(j7, 1000));
    }
}
