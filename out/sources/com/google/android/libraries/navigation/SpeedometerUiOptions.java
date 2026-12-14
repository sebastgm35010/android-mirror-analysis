package com.google.android.libraries.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes4.dex */
public class SpeedometerUiOptions implements Parcelable {
    public static final Parcelable.Creator<SpeedometerUiOptions> CREATOR = new at();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @ColorInt
    private final int f5664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ColorInt
    private final int f5665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ColorInt
    private final int f5666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @ColorInt
    private final int f5667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @ColorInt
    private final int f5668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @ColorInt
    private final int f5669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @ColorInt
    private final int f5670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @ColorInt
    private final int f5671h;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f5672a = ViewCompat.MEASURED_SIZE_MASK;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5673b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f5674c = 14233637;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f5675d = 14233637;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5676e = 14233637;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f5677f = 14233637;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5678g = ViewCompat.MEASURED_SIZE_MASK;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f5679h = ViewCompat.MEASURED_SIZE_MASK;

        public SpeedometerUiOptions build() {
            try {
                return new SpeedometerUiOptions(this.f5672a, this.f5673b, this.f5674c, this.f5675d, this.f5676e, this.f5677f, this.f5678g, this.f5679h);
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setBackgroundColorDayMode(SpeedAlertSeverity speedAlertSeverity, @ColorInt int i7) throws Throwable {
            try {
                com.google.android.libraries.navigation.internal.aad.t.c(speedAlertSeverity, "speedAlertSeverity cannot be null.");
                if (speedAlertSeverity == SpeedAlertSeverity.MINOR) {
                    this.f5672a = i7;
                } else if (speedAlertSeverity == SpeedAlertSeverity.MAJOR) {
                    this.f5676e = i7;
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

        public Builder setBackgroundColorNightMode(SpeedAlertSeverity speedAlertSeverity, @ColorInt int i7) throws Throwable {
            try {
                com.google.android.libraries.navigation.internal.aad.t.c(speedAlertSeverity, "speedAlertSeverity cannot be null.");
                if (speedAlertSeverity == SpeedAlertSeverity.MINOR) {
                    this.f5673b = i7;
                } else if (speedAlertSeverity == SpeedAlertSeverity.MAJOR) {
                    this.f5677f = i7;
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

        public Builder setTextColorDayMode(SpeedAlertSeverity speedAlertSeverity, @ColorInt int i7) throws Throwable {
            try {
                com.google.android.libraries.navigation.internal.aad.t.c(speedAlertSeverity, "speedAlertSeverity cannot be null.");
                if (speedAlertSeverity == SpeedAlertSeverity.MINOR) {
                    this.f5674c = i7;
                } else if (speedAlertSeverity == SpeedAlertSeverity.MAJOR) {
                    this.f5678g = i7;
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

        public Builder setTextColorNightMode(SpeedAlertSeverity speedAlertSeverity, @ColorInt int i7) throws Throwable {
            try {
                com.google.android.libraries.navigation.internal.aad.t.c(speedAlertSeverity, "speedAlertSeverity cannot be null.");
                if (speedAlertSeverity == SpeedAlertSeverity.MINOR) {
                    this.f5675d = i7;
                } else if (speedAlertSeverity == SpeedAlertSeverity.MAJOR) {
                    this.f5679h = i7;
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

    public SpeedometerUiOptions(int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f5664a = i7;
        this.f5665b = i8;
        this.f5666c = i9;
        this.f5667d = i10;
        this.f5668e = i11;
        this.f5669f = i12;
        this.f5670g = i13;
        this.f5671h = i14;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @ColorInt
    public int getBackgroundColorDayMode(SpeedAlertSeverity speedAlertSeverity) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(speedAlertSeverity, "speedAlertSeverity cannot be null.");
            return speedAlertSeverity == SpeedAlertSeverity.MINOR ? this.f5664a : this.f5668e;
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

    @ColorInt
    public int getBackgroundColorNightMode(SpeedAlertSeverity speedAlertSeverity) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(speedAlertSeverity, "speedAlertSeverity cannot be null.");
            return speedAlertSeverity == SpeedAlertSeverity.MINOR ? this.f5665b : this.f5669f;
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

    @ColorInt
    public int getTextColorDayMode(SpeedAlertSeverity speedAlertSeverity) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(speedAlertSeverity, "speedAlertSeverity cannot be null.");
            return speedAlertSeverity == SpeedAlertSeverity.MINOR ? this.f5666c : this.f5670g;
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

    @ColorInt
    public int getTextColorNightMode(SpeedAlertSeverity speedAlertSeverity) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(speedAlertSeverity, "speedAlertSeverity cannot be null.");
            return speedAlertSeverity == SpeedAlertSeverity.MINOR ? this.f5667d : this.f5671h;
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

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        try {
            parcel.writeInt(this.f5664a);
            parcel.writeInt(this.f5665b);
            parcel.writeInt(this.f5666c);
            parcel.writeInt(this.f5667d);
            parcel.writeInt(this.f5668e);
            parcel.writeInt(this.f5669f);
            parcel.writeInt(this.f5670g);
            parcel.writeInt(this.f5671h);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
