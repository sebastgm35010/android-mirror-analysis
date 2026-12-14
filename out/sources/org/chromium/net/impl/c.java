package org.chromium.net.impl;

import j$.time.Duration;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f59316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f59317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f59318c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f59319d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f59320e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f59321f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f59322g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f59323h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f59324i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f59325j;

        public a(CronetEngineBuilderImpl cronetEngineBuilderImpl) {
            this.f59316a = cronetEngineBuilderImpl.B();
            this.f59317b = cronetEngineBuilderImpl.x();
            this.f59318c = cronetEngineBuilderImpl.H();
            this.f59319d = cronetEngineBuilderImpl.C();
            this.f59320e = cronetEngineBuilderImpl.y();
            this.f59321f = cronetEngineBuilderImpl.n();
            this.f59322g = cronetEngineBuilderImpl.A();
            this.f59323h = cronetEngineBuilderImpl.u();
            this.f59324i = cronetEngineBuilderImpl.z();
            this.f59325j = cronetEngineBuilderImpl.I(10);
        }
    }

    public enum b {
        CRONET_SOURCE_UNSPECIFIED,
        CRONET_SOURCE_STATICALLY_LINKED,
        CRONET_SOURCE_PLAY_SERVICES,
        CRONET_SOURCE_FALLBACK,
        CRONET_SOURCE_PLATFORM
    }

    /* JADX INFO: renamed from: org.chromium.net.impl.c$c, reason: collision with other inner class name */
    public static class C0319c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f59326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f59327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f59328c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f59329d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f59330e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Duration f59331f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Duration f59332g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f59333h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f59334i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f59335j;

        public C0319c(long j7, long j8, long j9, long j10, int i7, Duration duration, Duration duration2, String str, boolean z6, boolean z7) {
            this.f59326a = j7;
            this.f59327b = j8;
            this.f59328c = j9;
            this.f59329d = j10;
            this.f59330e = i7;
            this.f59331f = duration;
            this.f59332g = duration2;
            this.f59333h = str;
            this.f59334i = z6;
            this.f59335j = z7;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f59336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f59337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f59338c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f59339d;

        public d(String str) {
            String[] strArrSplit = str.split("\\.");
            this.f59336a = Integer.parseInt(strArrSplit[0]);
            this.f59337b = Integer.parseInt(strArrSplit[1]);
            this.f59338c = Integer.parseInt(strArrSplit[2]);
            this.f59339d = Integer.parseInt(strArrSplit[3]);
        }

        public String toString() {
            return this.f59336a + FileUtils.FILE_EXTENSION_SEPARATOR + this.f59337b + FileUtils.FILE_EXTENSION_SEPARATOR + this.f59338c + FileUtils.FILE_EXTENSION_SEPARATOR + this.f59339d;
        }
    }

    public abstract void a(int i7, a aVar, d dVar, b bVar);

    public abstract void b(int i7, C0319c c0319c);
}
