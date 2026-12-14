package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.c0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f53194a = c0.e("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f53195b = c0.d("kotlinx.coroutines.scheduler.core.pool.size", kotlin.ranges.d.f(a0.a(), 2), 1, 0, 8, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f53196c = c0.d("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f53197d = TimeUnit.SECONDS.toNanos(c0.e("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static g f53198e = e.f53184a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f53199f = new j(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f53200g = new j(1);
}
