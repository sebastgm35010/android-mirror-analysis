package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
@zzn
public final class PendingPurchasesParams {
    private final boolean enableOneTimeProducts;
    private final boolean enablePrepaidPlans;

    @zzn
    public static final class Builder {
        private boolean enableOneTimeProducts;
        private boolean enablePrepaidPlans;

        private Builder() {
        }

        @NonNull
        public PendingPurchasesParams build() {
            if (!this.enableOneTimeProducts) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            return new PendingPurchasesParams(true, this.enablePrepaidPlans);
        }

        @NonNull
        public Builder enableOneTimeProducts() {
            this.enableOneTimeProducts = true;
            return this;
        }

        @NonNull
        public Builder enablePrepaidPlans() {
            this.enablePrepaidPlans = true;
            return this;
        }
    }

    private PendingPurchasesParams(boolean z6, boolean z7) {
        this.enableOneTimeProducts = z6;
        this.enablePrepaidPlans = z7;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    boolean isEnabledForOneTimeProducts() {
        return this.enableOneTimeProducts;
    }

    boolean isEnabledForPrepaidPlans() {
        return this.enablePrepaidPlans;
    }
}
