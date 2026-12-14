package com.google.android.libraries.navigation;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RoutingOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private List f5648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @TravelMode
    private int f5649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @RoutingStrategy
    private int f5650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5652e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f5654g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5653f = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AlternateRoutesStrategy f5655h = AlternateRoutesStrategy.SHOW_ALL;

    public @interface RoutingStrategy {
        public static final int DEFAULT_BEST = 0;
        public static final int SHORTER = 1;
        public static final int TARGET_DISTANCE = 2;
    }

    public @interface TravelMode {
        public static final int CYCLING = 1;
        public static final int DRIVING = 0;
        public static final int TAXI = 4;
        public static final int TWO_WHEELER = 3;
        public static final int WALKING = 2;
    }

    public RoutingOptions alternateRoutesStrategy(AlternateRoutesStrategy alternateRoutesStrategy) {
        try {
            this.f5655h = alternateRoutesStrategy;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public RoutingOptions avoidFerries(boolean z6) {
        try {
            this.f5653f = z6;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public RoutingOptions avoidHighways(boolean z6) {
        try {
            this.f5652e = z6;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public RoutingOptions avoidTolls(boolean z6) {
        try {
            this.f5651d = z6;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public AlternateRoutesStrategy getAlternateRoutesStrategy() {
        try {
            return this.f5655h;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean getAvoidFerries() {
        try {
            return this.f5653f;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean getAvoidHighways() {
        try {
            return this.f5652e;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean getAvoidTolls() {
        try {
            return this.f5651d;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public long getLocationTimeoutMs() {
        try {
            return this.f5654g;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public int getRoutingStrategy() {
        try {
            return this.f5650c;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Nullable
    public List<Integer> getTargetDistancesMeters() {
        try {
            return this.f5648a;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @TravelMode
    public int getTravelMode() {
        try {
            return this.f5649b;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public RoutingOptions locationTimeoutMs(long j7) {
        try {
            this.f5654g = j7;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public RoutingOptions routingStrategy(@RoutingStrategy int i7) throws Throwable {
        if (i7 != 2) {
            try {
                this.f5648a = null;
            } catch (Error e7) {
                e = e7;
                com.google.android.libraries.navigation.environment.b.c(e);
                throw e;
            } catch (RuntimeException e8) {
                e = e8;
                com.google.android.libraries.navigation.environment.b.c(e);
                throw e;
            }
        }
        this.f5650c = i7;
        return this;
    }

    public RoutingOptions targetDistancesMeters(List<Integer> list) {
        try {
            this.f5650c = 2;
            this.f5648a = list;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public RoutingOptions travelMode(@TravelMode int i7) {
        try {
            this.f5649b = i7;
            return this;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
