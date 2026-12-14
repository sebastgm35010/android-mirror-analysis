package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class PinConfig extends com.google.android.libraries.navigation.internal.la.a {
    public static final int BITMAP_LENGTH_DP = 37;
    public static final int BITMAP_WIDTH_DP = 26;
    public static final Parcelable.Creator<PinConfig> CREATOR = new q();
    public static final int DEFAULT_PIN_BACKGROUND_COLOR = -1424587;
    public static final int DEFAULT_PIN_BORDER_COLOR = -3857889;
    public static final int DEFAULT_PIN_GLYPH_COLOR = -5041134;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Glyph f3536c;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3537a = PinConfig.DEFAULT_PIN_BACKGROUND_COLOR;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3538b = PinConfig.DEFAULT_PIN_BORDER_COLOR;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Glyph f3539c = new Glyph(PinConfig.DEFAULT_PIN_GLYPH_COLOR);

        public PinConfig build() {
            return new PinConfig(this.f3537a, this.f3538b, this.f3539c);
        }

        public Builder setBackgroundColor(@ColorInt int i7) {
            this.f3537a = i7;
            return this;
        }

        public Builder setBorderColor(@ColorInt int i7) {
            this.f3538b = i7;
            return this;
        }

        public Builder setGlyph(Glyph glyph) {
            this.f3539c = glyph;
            return this;
        }
    }

    public static class Glyph extends com.google.android.libraries.navigation.internal.la.a {
        public static final Parcelable.Creator<Glyph> CREATOR = new i();
        public static final float DEFAULT_CIRCLE_RADIUS_DP = 5.0f;
        public static final float X_COORDINATE_DP = 13.0f;
        public static final float Y_COORDINATE_DP = 13.0f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public BitmapDescriptor f3540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private String f3541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3542c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @ColorInt
        private int f3543d;

        public Glyph(@ColorInt int i7) {
            this.f3543d = ViewCompat.MEASURED_STATE_MASK;
            this.f3542c = i7;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Glyph)) {
                return false;
            }
            Glyph glyph = (Glyph) obj;
            if (this.f3542c != glyph.f3542c || !Objects.equals(this.f3541b, glyph.f3541b) || this.f3543d != glyph.f3543d) {
                return false;
            }
            BitmapDescriptor bitmapDescriptor = this.f3540a;
            if ((bitmapDescriptor == null && glyph.f3540a != null) || (bitmapDescriptor != null && glyph.f3540a == null)) {
                return false;
            }
            BitmapDescriptor bitmapDescriptor2 = glyph.f3540a;
            if (bitmapDescriptor == null || bitmapDescriptor2 == null) {
                return true;
            }
            return Objects.equals(com.google.android.libraries.navigation.internal.lg.n.a(bitmapDescriptor.f3454a), com.google.android.libraries.navigation.internal.lg.n.a(bitmapDescriptor2.f3454a));
        }

        @Nullable
        public BitmapDescriptor getBitmapDescriptor() {
            return this.f3540a;
        }

        public int getGlyphColor() {
            return this.f3542c;
        }

        @Nullable
        public String getText() {
            return this.f3541b;
        }

        public int getTextColor() {
            return this.f3543d;
        }

        public int hashCode() {
            return Objects.hash(this.f3541b, this.f3540a, Integer.valueOf(this.f3542c));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
            com.google.android.libraries.navigation.internal.la.d.r(parcel, 2, getText());
            BitmapDescriptor bitmapDescriptor = this.f3540a;
            com.google.android.libraries.navigation.internal.la.d.n(parcel, 3, bitmapDescriptor == null ? null : bitmapDescriptor.f3454a.asBinder());
            com.google.android.libraries.navigation.internal.la.d.h(parcel, 4, getGlyphColor());
            com.google.android.libraries.navigation.internal.la.d.h(parcel, 5, getTextColor());
            com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
        }

        public Glyph(@Nullable BitmapDescriptor bitmapDescriptor) {
            this.f3542c = PinConfig.DEFAULT_PIN_GLYPH_COLOR;
            this.f3543d = ViewCompat.MEASURED_STATE_MASK;
            this.f3540a = bitmapDescriptor;
        }

        public Glyph(String str, @ColorInt int i7) {
            this.f3542c = PinConfig.DEFAULT_PIN_GLYPH_COLOR;
            this.f3541b = str;
            this.f3543d = i7;
        }

        public Glyph(String str) {
            this(str, ViewCompat.MEASURED_STATE_MASK);
        }

        public Glyph(String str, IBinder iBinder, int i7, int i8) {
            BitmapDescriptor bitmapDescriptor;
            com.google.android.libraries.navigation.internal.lg.l jVar;
            this.f3542c = PinConfig.DEFAULT_PIN_GLYPH_COLOR;
            this.f3543d = ViewCompat.MEASURED_STATE_MASK;
            this.f3541b = str;
            if (iBinder == null) {
                bitmapDescriptor = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
                if (iInterfaceQueryLocalInterface instanceof com.google.android.libraries.navigation.internal.lg.l) {
                    jVar = (com.google.android.libraries.navigation.internal.lg.l) iInterfaceQueryLocalInterface;
                } else {
                    jVar = new com.google.android.libraries.navigation.internal.lg.j(iBinder);
                }
                bitmapDescriptor = new BitmapDescriptor(jVar);
            }
            this.f3540a = bitmapDescriptor;
            this.f3542c = i7;
            this.f3543d = i8;
        }
    }

    public PinConfig(@ColorInt int i7, @ColorInt int i8, Glyph glyph) {
        this.f3534a = i7;
        this.f3535b = i8;
        this.f3536c = glyph;
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getBackgroundColor() {
        return this.f3534a;
    }

    public int getBorderColor() {
        return this.f3535b;
    }

    public Glyph getGlyph() {
        return this.f3536c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, getBackgroundColor());
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 3, getBorderColor());
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 4, getGlyph(), i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
