package com.mapbox.maps.plugin.attribution;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/mapbox/maps/plugin/attribution/AttributionParserConfig;", "", "withImproveMap", "", "withCopyrightSign", "withTelemetryAttribution", "withMapboxAttribution", "withMapboxPrivacyPolicy", "(ZZZZZ)V", "getWithCopyrightSign", "()Z", "setWithCopyrightSign", "(Z)V", "getWithImproveMap", "setWithImproveMap", "getWithMapboxAttribution", "setWithMapboxAttribution", "getWithMapboxPrivacyPolicy", "setWithMapboxPrivacyPolicy", "getWithTelemetryAttribution", "setWithTelemetryAttribution", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AttributionParserConfig {
    private boolean withCopyrightSign;
    private boolean withImproveMap;
    private boolean withMapboxAttribution;
    private boolean withMapboxPrivacyPolicy;
    private boolean withTelemetryAttribution;

    @JvmOverloads
    public AttributionParserConfig() {
        this(false, false, false, false, false, 31, null);
    }

    public final boolean getWithCopyrightSign() {
        return this.withCopyrightSign;
    }

    public final boolean getWithImproveMap() {
        return this.withImproveMap;
    }

    public final boolean getWithMapboxAttribution() {
        return this.withMapboxAttribution;
    }

    public final boolean getWithMapboxPrivacyPolicy() {
        return this.withMapboxPrivacyPolicy;
    }

    public final boolean getWithTelemetryAttribution() {
        return this.withTelemetryAttribution;
    }

    public final void setWithCopyrightSign(boolean z6) {
        this.withCopyrightSign = z6;
    }

    public final void setWithImproveMap(boolean z6) {
        this.withImproveMap = z6;
    }

    public final void setWithMapboxAttribution(boolean z6) {
        this.withMapboxAttribution = z6;
    }

    public final void setWithMapboxPrivacyPolicy(boolean z6) {
        this.withMapboxPrivacyPolicy = z6;
    }

    public final void setWithTelemetryAttribution(boolean z6) {
        this.withTelemetryAttribution = z6;
    }

    @JvmOverloads
    public AttributionParserConfig(boolean z6) {
        this(z6, false, false, false, false, 30, null);
    }

    @JvmOverloads
    public AttributionParserConfig(boolean z6, boolean z7) {
        this(z6, z7, false, false, false, 28, null);
    }

    @JvmOverloads
    public AttributionParserConfig(boolean z6, boolean z7, boolean z8) {
        this(z6, z7, z8, false, false, 24, null);
    }

    @JvmOverloads
    public AttributionParserConfig(boolean z6, boolean z7, boolean z8, boolean z9) {
        this(z6, z7, z8, z9, false, 16, null);
    }

    @JvmOverloads
    public AttributionParserConfig(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.withImproveMap = z6;
        this.withCopyrightSign = z7;
        this.withTelemetryAttribution = z8;
        this.withMapboxAttribution = z9;
        this.withMapboxPrivacyPolicy = z10;
    }

    public /* synthetic */ AttributionParserConfig(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? true : z6, (i7 & 2) != 0 ? true : z7, (i7 & 4) != 0 ? true : z8, (i7 & 8) != 0 ? true : z9, (i7 & 16) != 0 ? true : z10);
    }
}
