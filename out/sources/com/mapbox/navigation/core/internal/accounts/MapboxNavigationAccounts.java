package com.mapbox.navigation.core.internal.accounts;

import android.net.Uri;
import com.mapbox.common.BillingServiceInterface;
import com.mapbox.common.BillingSessionStatus;
import com.mapbox.common.SessionSKUIdentifier;
import com.mapbox.navigation.base.internal.accounts.UrlSkuTokenProvider;
import com.mapbox.navigation.core.accounts.BillingServiceProvider;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\bJ\b\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/core/internal/accounts/MapboxNavigationAccounts;", "Lcom/mapbox/navigation/base/internal/accounts/UrlSkuTokenProvider;", "()V", "SKU_KEY", "", "billingService", "Lcom/mapbox/common/BillingServiceInterface;", "obtainSkuId", "obtainSkuId$libnavigation_core_release", "obtainSkuToken", "obtainUrlWithSkuToken", "Ljava/net/URL;", "resourceUrl", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxNavigationAccounts implements UrlSkuTokenProvider {

    @NotNull
    private static final String SKU_KEY = "sku";

    @NotNull
    public static final MapboxNavigationAccounts INSTANCE = new MapboxNavigationAccounts();

    @NotNull
    private static final BillingServiceInterface billingService = BillingServiceProvider.INSTANCE.getInstance();

    private MapboxNavigationAccounts() {
    }

    private final String obtainSkuToken() {
        String sessionSKUTokenIfValid;
        String sessionSKUTokenIfValid2;
        BillingServiceInterface billingServiceInterface = billingService;
        SessionSKUIdentifier sessionSKUIdentifier = SessionSKUIdentifier.NAV2_SES_TRIP;
        BillingSessionStatus sessionStatus = billingServiceInterface.getSessionStatus(sessionSKUIdentifier);
        BillingSessionStatus billingSessionStatus = BillingSessionStatus.SESSION_ACTIVE;
        if (sessionStatus != billingSessionStatus || (sessionSKUTokenIfValid = billingServiceInterface.getSessionSKUTokenIfValid(sessionSKUIdentifier)) == null) {
            sessionSKUTokenIfValid = "";
        }
        if (!StringsKt__StringsKt.c0(sessionSKUTokenIfValid)) {
            return sessionSKUTokenIfValid;
        }
        SessionSKUIdentifier sessionSKUIdentifier2 = SessionSKUIdentifier.NAV2_SES_FDTRIP;
        return (billingServiceInterface.getSessionStatus(sessionSKUIdentifier2) != billingSessionStatus || (sessionSKUTokenIfValid2 = billingServiceInterface.getSessionSKUTokenIfValid(sessionSKUIdentifier2)) == null) ? "" : sessionSKUTokenIfValid2;
    }

    @NotNull
    public final String obtainSkuId$libnavigation_core_release() {
        return "09";
    }

    @Override // com.mapbox.navigation.base.internal.accounts.UrlSkuTokenProvider
    @NotNull
    public URL obtainUrlWithSkuToken(@NotNull URL resourceUrl) {
        Intrinsics.j(resourceUrl, "resourceUrl");
        String strObtainSkuToken = obtainSkuToken();
        Uri.Builder builderBuildUpon = Uri.parse(resourceUrl.toString()).buildUpon();
        if (!StringsKt__StringsKt.c0(strObtainSkuToken)) {
            builderBuildUpon.appendQueryParameter(SKU_KEY, strObtainSkuToken);
        }
        Unit unit = Unit.f48771a;
        return new URL(builderBuildUpon.build().toString());
    }
}
