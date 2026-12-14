package com.mapbox.navigation.core.adas;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasisDataSendingConfig, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001!B?\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\u0013\u0010\u0017\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\u0006\u0010\u001a\u001a\u00020\u001bJ\r\u0010\u001c\u001a\u00020\u001dH\u0000¢\u0006\u0002\b\u001eJ\b\u0010\u001f\u001a\u00020 H\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012¨\u0006\""}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisDataSendingConfig;", "", "messageBinaryFormat", "Lcom/mapbox/navigation/core/adas/AdasisMessageBinaryFormat;", "messageIntervalMs", "", "messagesInPackage", "metadataCycleSeconds", "enableRetransmission", "", "retransmissionMeters", "treeTrailingLength", "(Lcom/mapbox/navigation/core/adas/AdasisMessageBinaryFormat;IIIZII)V", "getEnableRetransmission", "()Z", "getMessageBinaryFormat", "()Lcom/mapbox/navigation/core/adas/AdasisMessageBinaryFormat;", "getMessageIntervalMs", "()I", "getMessagesInPackage", "getMetadataCycleSeconds", "getRetransmissionMeters", "getTreeTrailingLength", "equals", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/core/adas/AdasisDataSendingConfig$Builder;", "toNativeAdasisConfigDataSending", "Lcom/mapbox/navigator/AdasisConfigDataSending;", "toNativeAdasisConfigDataSending$libnavigation_core_release", "toString", "", "Builder", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class AdasisConfigDataSending {
    private final boolean enableRetransmission;

    @NotNull
    private final AdasisMessageBinaryFormat messageBinaryFormat;
    private final int messageIntervalMs;
    private final int messagesInPackage;
    private final int metadataCycleSeconds;
    private final int retransmissionMeters;
    private final int treeTrailingLength;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasisDataSendingConfig$Builder */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisDataSendingConfig$Builder;", "", "messageBinaryFormat", "Lcom/mapbox/navigation/core/adas/AdasisMessageBinaryFormat;", "(Lcom/mapbox/navigation/core/adas/AdasisMessageBinaryFormat;)V", "enableRetransmission", "", "messageIntervalMs", "", "messagesInPackage", "metadataCycleSeconds", "retransmissionMeters", "treeTrailingLength", "build", "Lcom/mapbox/navigation/core/adas/AdasisDataSendingConfig;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private boolean enableRetransmission;

        @NotNull
        private final AdasisMessageBinaryFormat messageBinaryFormat;
        private int messageIntervalMs;
        private int messagesInPackage;
        private int metadataCycleSeconds;
        private int retransmissionMeters;
        private int treeTrailingLength;

        public Builder(@NotNull AdasisMessageBinaryFormat messageBinaryFormat) {
            Intrinsics.j(messageBinaryFormat, "messageBinaryFormat");
            this.messageBinaryFormat = messageBinaryFormat;
            this.messageIntervalMs = 80;
            this.messagesInPackage = 20;
            this.metadataCycleSeconds = 5;
            this.enableRetransmission = true;
            this.retransmissionMeters = 300;
            this.treeTrailingLength = 100;
        }

        @NotNull
        public final AdasisConfigDataSending build() {
            return new AdasisConfigDataSending(this.messageBinaryFormat, this.messageIntervalMs, this.messagesInPackage, this.metadataCycleSeconds, this.enableRetransmission, this.retransmissionMeters, this.treeTrailingLength, null);
        }

        @NotNull
        public final Builder enableRetransmission(boolean enableRetransmission) {
            this.enableRetransmission = enableRetransmission;
            return this;
        }

        @NotNull
        public final Builder messageIntervalMs(int messageIntervalMs) {
            this.messageIntervalMs = messageIntervalMs;
            return this;
        }

        @NotNull
        public final Builder messagesInPackage(int messagesInPackage) {
            this.messagesInPackage = messagesInPackage;
            return this;
        }

        @NotNull
        public final Builder metadataCycleSeconds(int metadataCycleSeconds) {
            this.metadataCycleSeconds = metadataCycleSeconds;
            return this;
        }

        @NotNull
        public final Builder retransmissionMeters(int retransmissionMeters) {
            this.retransmissionMeters = retransmissionMeters;
            return this;
        }

        @NotNull
        public final Builder treeTrailingLength(int treeTrailingLength) {
            this.treeTrailingLength = treeTrailingLength;
            return this;
        }
    }

    public /* synthetic */ AdasisConfigDataSending(AdasisMessageBinaryFormat adasisMessageBinaryFormat, int i7, int i8, int i9, boolean z6, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(adasisMessageBinaryFormat, i7, i8, i9, z6, i10, i11);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(AdasisConfigDataSending.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.adas.AdasisDataSendingConfig");
        }
        AdasisConfigDataSending adasisConfigDataSending = (AdasisConfigDataSending) other;
        return Intrinsics.e(this.messageBinaryFormat, adasisConfigDataSending.messageBinaryFormat) && this.messageIntervalMs == adasisConfigDataSending.messageIntervalMs && this.messagesInPackage == adasisConfigDataSending.messagesInPackage && this.metadataCycleSeconds == adasisConfigDataSending.metadataCycleSeconds && this.enableRetransmission == adasisConfigDataSending.enableRetransmission && this.retransmissionMeters == adasisConfigDataSending.retransmissionMeters && this.treeTrailingLength == adasisConfigDataSending.treeTrailingLength;
    }

    public final boolean getEnableRetransmission() {
        return this.enableRetransmission;
    }

    @NotNull
    public final AdasisMessageBinaryFormat getMessageBinaryFormat() {
        return this.messageBinaryFormat;
    }

    public final int getMessageIntervalMs() {
        return this.messageIntervalMs;
    }

    public final int getMessagesInPackage() {
        return this.messagesInPackage;
    }

    public final int getMetadataCycleSeconds() {
        return this.metadataCycleSeconds;
    }

    public final int getRetransmissionMeters() {
        return this.retransmissionMeters;
    }

    public final int getTreeTrailingLength() {
        return this.treeTrailingLength;
    }

    public int hashCode() {
        return (((((((((((this.messageIntervalMs * 31) + this.messageBinaryFormat.hashCode()) * 31) + this.messagesInPackage) * 31) + Integer.hashCode(this.metadataCycleSeconds)) * 31) + Boolean.hashCode(this.enableRetransmission)) * 31) + Integer.hashCode(this.retransmissionMeters)) * 31) + Integer.hashCode(this.treeTrailingLength);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder(this.messageBinaryFormat).messageIntervalMs(this.messageIntervalMs).messagesInPackage(this.messagesInPackage).metadataCycleSeconds(this.metadataCycleSeconds).enableRetransmission(this.enableRetransmission).retransmissionMeters(this.retransmissionMeters).treeTrailingLength(this.treeTrailingLength);
    }

    public final /* synthetic */ com.mapbox.navigator.AdasisConfigDataSending toNativeAdasisConfigDataSending$libnavigation_core_release() {
        return new com.mapbox.navigator.AdasisConfigDataSending(this.messageBinaryFormat.toNativeMessageBinaryFormat$libnavigation_core_release(), this.messageIntervalMs, this.messagesInPackage, this.metadataCycleSeconds, this.enableRetransmission, this.retransmissionMeters, this.treeTrailingLength);
    }

    @NotNull
    public String toString() {
        return "AdasisConfigDataSending(messageBinaryFormat=" + this.messageBinaryFormat + ", messageIntervalMs=" + this.messageIntervalMs + ", messagesInPackage=" + this.messagesInPackage + ", messagesInPackage=" + this.messagesInPackage + ", metadataCycleSeconds=" + this.metadataCycleSeconds + ", enableRetransmission=" + this.enableRetransmission + ", retransmissionMeters=" + this.retransmissionMeters + ", treeTrailingLength=" + this.treeTrailingLength + ')';
    }

    private AdasisConfigDataSending(AdasisMessageBinaryFormat adasisMessageBinaryFormat, int i7, int i8, int i9, boolean z6, int i10, int i11) {
        this.messageBinaryFormat = adasisMessageBinaryFormat;
        this.messageIntervalMs = i7;
        this.messagesInPackage = i8;
        this.metadataCycleSeconds = i9;
        this.enableRetransmission = z6;
        this.retransmissionMeters = i10;
        this.treeTrailingLength = i11;
    }
}
