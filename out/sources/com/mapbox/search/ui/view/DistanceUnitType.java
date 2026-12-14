package com.mapbox.search.ui.view;

import android.icu.util.LocaleData;
import android.icu.util.ULocale;
import android.os.Build;
import com.mapbox.maps.plugin.scalebar.LocaleUnitResolver;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0006"}, d2 = {"Lcom/mapbox/search/ui/view/DistanceUnitType;", "", "(Ljava/lang/String;I)V", "IMPERIAL", "METRIC", "Companion", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum DistanceUnitType {
    IMPERIAL,
    METRIC;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/ui/view/DistanceUnitType$Companion;", "", "()V", "getFromLocale", "Lcom/mapbox/search/ui/view/DistanceUnitType;", "locale", "Ljava/util/Locale;", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final /* synthetic */ DistanceUnitType getFromLocale(Locale locale) {
            Intrinsics.j(locale, "locale");
            if (Build.VERSION.SDK_INT >= 28) {
                LocaleData.MeasurementSystem measurementSystem = LocaleData.getMeasurementSystem(ULocale.forLocale(locale));
                return (Intrinsics.e(measurementSystem, LocaleData.MeasurementSystem.UK) || Intrinsics.e(measurementSystem, LocaleData.MeasurementSystem.US)) ? DistanceUnitType.IMPERIAL : DistanceUnitType.METRIC;
            }
            String country = locale.getCountry();
            Intrinsics.i(country, "locale.country");
            String upperCase = country.toUpperCase(locale);
            Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            int iHashCode = upperCase.hashCode();
            return (iHashCode == 2267 ? upperCase.equals("GB") : iHashCode == 2438 ? upperCase.equals(LocaleUnitResolver.ImperialCountryCode.LIBERIA) : iHashCode == 2464 ? upperCase.equals(LocaleUnitResolver.ImperialCountryCode.MYANMAR) : iHashCode == 2718 && upperCase.equals(LocaleUnitResolver.ImperialCountryCode.US)) ? DistanceUnitType.IMPERIAL : DistanceUnitType.METRIC;
        }

        private Companion() {
        }
    }
}
