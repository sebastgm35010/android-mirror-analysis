package com.google.android.libraries.navigation;

import android.graphics.Typeface;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes4.dex */
public class TermsAndConditionsUIParams {
    public final int acceptButtonTextColor;
    public final int backgroundColor;
    public final int buttonsTextSize;
    public final Typeface buttonsTypeface;
    public final int cancelButtonTextColor;
    public final int mainTextColor;
    public final int mainTextTextSize;
    public final Typeface mainTextTypeface;
    public final int titleColor;
    public final int titleTextSize;
    public final Typeface titleTypeface;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5696a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5697b = ViewCompat.MEASURED_STATE_MASK;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Typeface f5698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5699d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5700e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Typeface f5701f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5702g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Typeface f5703h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f5704i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f5705j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f5706k;

        public Builder() {
            Typeface typeface = Typeface.DEFAULT;
            this.f5698c = typeface;
            this.f5699d = 20;
            this.f5700e = ViewCompat.MEASURED_STATE_MASK;
            this.f5701f = typeface;
            this.f5702g = 20;
            this.f5703h = typeface;
            this.f5704i = 20;
            this.f5705j = ViewCompat.MEASURED_STATE_MASK;
            this.f5706k = ViewCompat.MEASURED_STATE_MASK;
        }

        public TermsAndConditionsUIParams build() {
            try {
                return new TermsAndConditionsUIParams(this);
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setAcceptButtonTextColor(int i7) {
            try {
                this.f5705j = i7;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setBackgroundColor(int i7) {
            try {
                this.f5696a = i7;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setButtonsTextSize(int i7) {
            try {
                this.f5704i = i7;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setButtonsTypeface(Typeface typeface) {
            try {
                this.f5703h = typeface;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setCancelButtonTextColor(int i7) {
            try {
                this.f5706k = i7;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setMainTextColor(int i7) {
            try {
                this.f5700e = i7;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setMainTextTextSize(int i7) {
            try {
                this.f5702g = i7;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setMainTextTypeface(Typeface typeface) {
            try {
                this.f5701f = typeface;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setTitleColor(int i7) {
            try {
                this.f5697b = i7;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setTitleTextSize(int i7) {
            try {
                this.f5699d = i7;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }

        public Builder setTitleTypeface(Typeface typeface) {
            try {
                this.f5698c = typeface;
                return this;
            } catch (Error | RuntimeException e7) {
                com.google.android.libraries.navigation.environment.b.c(e7);
                throw e7;
            }
        }
    }

    public TermsAndConditionsUIParams(Builder builder) {
        this.backgroundColor = builder.f5696a;
        this.titleColor = builder.f5697b;
        this.titleTypeface = builder.f5698c;
        this.titleTextSize = builder.f5699d;
        this.mainTextColor = builder.f5700e;
        this.mainTextTypeface = builder.f5701f;
        this.mainTextTextSize = builder.f5702g;
        this.buttonsTypeface = builder.f5703h;
        this.buttonsTextSize = builder.f5704i;
        this.acceptButtonTextColor = builder.f5705j;
        this.cancelButtonTextColor = builder.f5706k;
    }

    public static Builder builder() {
        try {
            return new Builder();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
