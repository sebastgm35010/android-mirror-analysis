package com.mapbox.navigation.ui.maps;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/ui/maps/NavigationStyles;", "", "()V", "NAVIGATION_DAY_STYLE", "", "NAVIGATION_DAY_STYLE_ID", "NAVIGATION_DAY_STYLE_USER_ID", "NAVIGATION_NIGHT_STYLE", "NAVIGATION_NIGHT_STYLE_ID", "NAVIGATION_NIGHT_STYLE_USER_ID", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationStyles {

    @NotNull
    public static final NavigationStyles INSTANCE = new NavigationStyles();

    @NotNull
    public static final String NAVIGATION_DAY_STYLE = "mapbox://styles/mapbox/navigation-day-v1";

    @NotNull
    public static final String NAVIGATION_DAY_STYLE_ID = "navigation-day-v1";

    @NotNull
    public static final String NAVIGATION_DAY_STYLE_USER_ID = "mapbox";

    @NotNull
    public static final String NAVIGATION_NIGHT_STYLE = "mapbox://styles/mapbox/navigation-night-v1";

    @NotNull
    public static final String NAVIGATION_NIGHT_STYLE_ID = "navigation-night-v1";

    @NotNull
    public static final String NAVIGATION_NIGHT_STYLE_USER_ID = "mapbox";

    private NavigationStyles() {
    }
}
