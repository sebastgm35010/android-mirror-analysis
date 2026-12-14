package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.NameResolver;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class ServiceConfigState {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    @Nullable
    private NameResolver.ConfigOrError currentServiceConfigOrError;

    @Nullable
    private final NameResolver.ConfigOrError defaultServiceConfig;
    private final boolean lookUpServiceConfig;
    private boolean updated;

    ServiceConfigState(@Nullable ManagedChannelServiceConfig managedChannelServiceConfig, boolean z6) {
        if (managedChannelServiceConfig == null) {
            this.defaultServiceConfig = null;
        } else {
            this.defaultServiceConfig = NameResolver.ConfigOrError.fromConfig(managedChannelServiceConfig);
        }
        this.lookUpServiceConfig = z6;
        if (z6) {
            return;
        }
        this.currentServiceConfigOrError = this.defaultServiceConfig;
    }

    boolean expectUpdates() {
        return this.lookUpServiceConfig;
    }

    @Nullable
    NameResolver.ConfigOrError getCurrent() {
        Preconditions.checkState(!shouldWaitOnServiceConfig(), "still waiting on service config");
        return this.currentServiceConfigOrError;
    }

    boolean shouldWaitOnServiceConfig() {
        return !this.updated && expectUpdates();
    }

    void update(@Nullable NameResolver.ConfigOrError configOrError) {
        Preconditions.checkState(expectUpdates(), "unexpected service config update");
        boolean z6 = !this.updated;
        this.updated = true;
        if (z6) {
            if (configOrError == null) {
                this.currentServiceConfigOrError = this.defaultServiceConfig;
                return;
            }
            if (configOrError.getError() == null) {
                this.currentServiceConfigOrError = configOrError;
                return;
            }
            NameResolver.ConfigOrError configOrError2 = this.defaultServiceConfig;
            if (configOrError2 != null) {
                this.currentServiceConfigOrError = configOrError2;
                return;
            } else {
                this.currentServiceConfigOrError = configOrError;
                return;
            }
        }
        if (configOrError == null) {
            NameResolver.ConfigOrError configOrError3 = this.defaultServiceConfig;
            if (configOrError3 != null) {
                this.currentServiceConfigOrError = configOrError3;
                return;
            } else {
                this.currentServiceConfigOrError = null;
                return;
            }
        }
        if (configOrError.getError() == null) {
            this.currentServiceConfigOrError = configOrError;
            return;
        }
        NameResolver.ConfigOrError configOrError4 = this.currentServiceConfigOrError;
        if (configOrError4 == null || configOrError4.getError() == null) {
            return;
        }
        this.currentServiceConfigOrError = configOrError;
    }
}
