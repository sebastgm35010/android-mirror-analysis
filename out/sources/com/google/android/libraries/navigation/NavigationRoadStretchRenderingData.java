package com.google.android.libraries.navigation;

import com.google.android.libraries.navigation.internal.aco.ik;
import com.google.android.libraries.navigation.internal.aco.il;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationRoadStretchRenderingData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Style f5592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5594c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Style f5595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f5597c;

        public Builder() {
            this.f5595a = Style.UNKNOWN;
            this.f5596b = 0;
            this.f5597c = 0;
        }

        public NavigationRoadStretchRenderingData build() {
            try {
                return new NavigationRoadStretchRenderingData(this.f5595a, this.f5596b, this.f5597c);
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setLengthMeters(int i7) {
            try {
                com.google.android.libraries.navigation.internal.ya.ar.b(i7 >= 0, "Length must be non-negative.");
                this.f5597c = i7;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setOffsetMeters(int i7) {
            try {
                com.google.android.libraries.navigation.internal.ya.ar.b(i7 >= 0, "Offset must be non-negative.");
                this.f5596b = i7;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setStyle(Style style) {
            try {
                com.google.android.libraries.navigation.internal.ya.ar.b(style != null, "Rendering style must be non-null.");
                this.f5595a = style;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder(il ilVar) throws Throwable {
            Style style = Style.UNKNOWN;
            this.f5595a = style;
            this.f5596b = 0;
            this.f5597c = 0;
            try {
                ik ikVarB = ik.b(ilVar.f14178c);
                int iOrdinal = (ikVarB == null ? ik.UNKNOWN_STYLE : ikVarB).ordinal();
                if (iOrdinal == 1) {
                    style = Style.SLOWER_TRAFFIC;
                } else if (iOrdinal == 2) {
                    style = Style.TRAFFIC_JAM;
                }
                this.f5595a = style;
                this.f5596b = ilVar.f14179d;
                this.f5597c = ilVar.f14180e;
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

        public Builder setStyle(ik ikVar) throws Throwable {
            try {
                com.google.android.libraries.navigation.internal.ya.ar.b(ikVar != null, "Rendering style must be non-null.");
                int iOrdinal = ikVar.ordinal();
                if (iOrdinal == 1) {
                    this.f5595a = Style.SLOWER_TRAFFIC;
                } else if (iOrdinal != 2) {
                    this.f5595a = Style.UNKNOWN;
                } else {
                    this.f5595a = Style.TRAFFIC_JAM;
                }
                return this;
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
    }

    public enum Style {
        UNKNOWN,
        SLOWER_TRAFFIC,
        TRAFFIC_JAM
    }

    public NavigationRoadStretchRenderingData(Style style, int i7, int i8) {
        Style style2 = Style.UNKNOWN;
        try {
            this.f5592a = style;
            this.f5593b = i7;
            this.f5594c = i8;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean equals(Object obj) {
        try {
            if (!(obj instanceof NavigationRoadStretchRenderingData)) {
                return false;
            }
            NavigationRoadStretchRenderingData navigationRoadStretchRenderingData = (NavigationRoadStretchRenderingData) obj;
            return com.google.android.libraries.navigation.internal.ya.am.a(getStyle(), navigationRoadStretchRenderingData.getStyle()) && getOffsetMeters() == navigationRoadStretchRenderingData.getOffsetMeters() && getLengthMeters() == navigationRoadStretchRenderingData.getLengthMeters();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public int getLengthMeters() {
        try {
            return this.f5594c;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public int getOffsetMeters() {
        try {
            return this.f5593b;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Style getStyle() {
        try {
            return this.f5592a;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public int hashCode() {
        try {
            return Arrays.hashCode(new Object[]{getStyle(), Integer.valueOf(getOffsetMeters()), Integer.valueOf(getLengthMeters())});
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public String toString() {
        try {
            return String.format("Style: %s; Offset meters: %d ; Length meters: %d", getStyle(), Integer.valueOf(getOffsetMeters()), Integer.valueOf(getLengthMeters()));
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
