package com.google.android.libraries.navigation;

import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalStateException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CustomRoutesOptions {

    public static abstract class Builder {
        public abstract CustomRoutesOptions a();

        public abstract String b();

        public final CustomRoutesOptions build() throws Throwable {
            try {
                try {
                    com.google.android.libraries.navigation.internal.yq.g.f40602e.j(b());
                    return a();
                } catch (IllegalArgumentException e7) {
                    throw new ApiIllegalStateException(String.format("%s: %s", "The route token passed in the builder is malformed", b()), e7);
                }
            } catch (Error e8) {
                e = e8;
                com.google.android.libraries.navigation.environment.b.c(e);
                throw e;
            } catch (RuntimeException e9) {
                e = e9;
                com.google.android.libraries.navigation.environment.b.c(e);
                throw e;
            }
        }

        public abstract Builder setRouteToken(String str);

        public abstract Builder setTravelMode(@TravelMode int i7);
    }

    public @interface TravelMode {
        public static final int DRIVING = 0;
        public static final int TWO_WHEELER = 1;
    }

    public static Builder builder() {
        try {
            return new a();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public abstract String routeToken();

    @TravelMode
    public abstract int travelMode();
}
