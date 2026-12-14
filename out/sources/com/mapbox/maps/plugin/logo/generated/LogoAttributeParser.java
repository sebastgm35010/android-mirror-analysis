package com.mapbox.maps.plugin.logo.generated;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.badge.BadgeDrawable;
import com.mapbox.maps.plugin.logo.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/maps/plugin/logo/generated/LogoAttributeParser;", "", "()V", "parseLogoSettings", "Lcom/mapbox/maps/plugin/logo/generated/LogoSettings;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "pixelRatio", "", "plugin-logo_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LogoAttributeParser {

    @NotNull
    public static final LogoAttributeParser INSTANCE = new LogoAttributeParser();

    private LogoAttributeParser() {
    }

    public static /* synthetic */ LogoSettings parseLogoSettings$default(LogoAttributeParser logoAttributeParser, Context context, AttributeSet attributeSet, float f7, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            f7 = 1.0f;
        }
        return logoAttributeParser.parseLogoSettings(context, attributeSet, f7);
    }

    @NotNull
    public final LogoSettings parseLogoSettings(@NotNull Context context, @Nullable AttributeSet attrs, float pixelRatio) {
        Intrinsics.j(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.mapbox_MapView, 0, 0);
        Intrinsics.i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        try {
            float f7 = pixelRatio * 4.0f;
            return new LogoSettings(typedArrayObtainStyledAttributes.getBoolean(R.styleable.mapbox_MapView_mapbox_logoEnabled, true), typedArrayObtainStyledAttributes.getInt(R.styleable.mapbox_MapView_mapbox_logoGravity, BadgeDrawable.BOTTOM_START), typedArrayObtainStyledAttributes.getDimension(R.styleable.mapbox_MapView_mapbox_logoMarginLeft, f7), typedArrayObtainStyledAttributes.getDimension(R.styleable.mapbox_MapView_mapbox_logoMarginTop, f7), typedArrayObtainStyledAttributes.getDimension(R.styleable.mapbox_MapView_mapbox_logoMarginRight, f7), typedArrayObtainStyledAttributes.getDimension(R.styleable.mapbox_MapView_mapbox_logoMarginBottom, f7));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
