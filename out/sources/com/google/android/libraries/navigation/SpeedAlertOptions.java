package com.google.android.libraries.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalArgumentException;

/* JADX INFO: loaded from: classes4.dex */
public class SpeedAlertOptions implements Parcelable {
    public static final Parcelable.Creator<SpeedAlertOptions> CREATOR = new as();
    public static final float UNKNOWN_PERCENTAGE = -1.0f;
    public static final double UNKNOWN_TIME = -1.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f5657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f5658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f5659c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f5660a = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f5661b = -1.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private double f5662c = -1.0d;

        public SpeedAlertOptions build() throws Throwable {
            try {
                float f7 = this.f5660a;
                if (f7 >= 0.0f) {
                    float f8 = this.f5661b;
                    if (f8 >= 0.0f && f8 >= f7) {
                        double d7 = this.f5662c;
                        if (d7 > 0.0d) {
                            return new SpeedAlertOptions(f7, f8, d7);
                        }
                    }
                }
                throw new ApiIllegalArgumentException("Not all speed alert triggering thresholds are properly configured!");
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

        public Builder setSeverityUpgradeDurationSeconds(double d7) {
            try {
                this.f5662c = d7;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setSpeedAlertThresholdPercentage(SpeedAlertSeverity speedAlertSeverity, float f7) throws Throwable {
            try {
                com.google.android.libraries.navigation.internal.aad.t.c(speedAlertSeverity, "speedAlertSeverity cannot be null.");
                if (speedAlertSeverity == SpeedAlertSeverity.MINOR) {
                    this.f5660a = f7;
                } else if (speedAlertSeverity == SpeedAlertSeverity.MAJOR) {
                    this.f5661b = f7;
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

    public SpeedAlertOptions(float f7, float f8, double d7) {
        this.f5657a = f7;
        this.f5658b = f8;
        this.f5659c = d7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public double getSeverityUpgradeDurationSeconds() {
        try {
            return this.f5659c;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public float getSpeedAlertThresholdPercentage(SpeedAlertSeverity speedAlertSeverity) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(speedAlertSeverity, "speedAlertSeverity cannot be null.");
            return speedAlertSeverity == SpeedAlertSeverity.MINOR ? this.f5657a : this.f5658b;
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
            parcel.writeFloat(this.f5657a);
            parcel.writeFloat(this.f5658b);
            parcel.writeDouble(this.f5659c);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
