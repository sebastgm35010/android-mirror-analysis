package com.mapbox.navigation.ui.shield.model;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.TypedValue;
import com.mapbox.api.directions.v5.models.MapboxShield;
import com.mapbox.api.directions.v5.models.ShieldSprite;
import com.mapbox.navigation.ui.utils.internal.SvgUtil;
import java.io.ByteArrayInputStream;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0017\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J#\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0002\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "", "url", "", "byteArray", "", "(Ljava/lang/String;[B)V", "getByteArray", "()[B", "getUrl", "()Ljava/lang/String;", "toBitmap", "Landroid/graphics/Bitmap;", "resources", "Landroid/content/res/Resources;", "desiredHeight", "", "(Landroid/content/res/Resources;Ljava/lang/Integer;)Landroid/graphics/Bitmap;", "MapboxDesignedShield", "MapboxLegacyShield", "Lcom/mapbox/navigation/ui/shield/model/RouteShield$MapboxLegacyShield;", "Lcom/mapbox/navigation/ui/shield/model/RouteShield$MapboxDesignedShield;", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class RouteShield {

    @NotNull
    private final byte[] byteArray;

    @NotNull
    private final String url;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007J\u0013\u0010\u0012\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J!\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u0003H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/mapbox/navigation/ui/shield/model/RouteShield$MapboxDesignedShield;", "Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "url", "", "byteArray", "", "mapboxShield", "Lcom/mapbox/api/directions/v5/models/MapboxShield;", "shieldSprite", "Lcom/mapbox/api/directions/v5/models/ShieldSprite;", "(Ljava/lang/String;[BLcom/mapbox/api/directions/v5/models/MapboxShield;Lcom/mapbox/api/directions/v5/models/ShieldSprite;)V", "getMapboxShield", "()Lcom/mapbox/api/directions/v5/models/MapboxShield;", "getShieldSprite", "()Lcom/mapbox/api/directions/v5/models/ShieldSprite;", "compareWith", "", "other", "equals", "", "hashCode", "", "toBitmap", "Landroid/graphics/Bitmap;", "resources", "Landroid/content/res/Resources;", "desiredHeight", "(Landroid/content/res/Resources;Ljava/lang/Integer;)Landroid/graphics/Bitmap;", "toString", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class MapboxDesignedShield extends RouteShield {

        @NotNull
        private final MapboxShield mapboxShield;

        @NotNull
        private final ShieldSprite shieldSprite;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapboxDesignedShield(@NotNull String url, @NotNull byte[] byteArray, @NotNull MapboxShield mapboxShield, @NotNull ShieldSprite shieldSprite) {
            super(url, byteArray, null);
            Intrinsics.j(url, "url");
            Intrinsics.j(byteArray, "byteArray");
            Intrinsics.j(mapboxShield, "mapboxShield");
            Intrinsics.j(shieldSprite, "shieldSprite");
            this.mapboxShield = mapboxShield;
            this.shieldSprite = shieldSprite;
        }

        public final boolean compareWith(@Nullable MapboxShield other) {
            return Intrinsics.e(this.mapboxShield, other);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(MapboxDesignedShield.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.shield.model.RouteShield.MapboxDesignedShield");
            }
            MapboxDesignedShield mapboxDesignedShield = (MapboxDesignedShield) other;
            return Intrinsics.e(getUrl(), mapboxDesignedShield.getUrl()) && Arrays.equals(getByteArray(), mapboxDesignedShield.getByteArray()) && Intrinsics.e(this.mapboxShield, mapboxDesignedShield.mapboxShield) && Intrinsics.e(this.shieldSprite, mapboxDesignedShield.shieldSprite);
        }

        @NotNull
        public final MapboxShield getMapboxShield() {
            return this.mapboxShield;
        }

        @NotNull
        public final ShieldSprite getShieldSprite() {
            return this.shieldSprite;
        }

        public int hashCode() {
            return (((((getUrl().hashCode() * 31) + Arrays.hashCode(getByteArray())) * 31) + this.mapboxShield.hashCode()) * 31) + this.shieldSprite.hashCode();
        }

        @Override // com.mapbox.navigation.ui.shield.model.RouteShield
        @Nullable
        public Bitmap toBitmap(@NotNull Resources resources, @Nullable Integer desiredHeight) {
            Intrinsics.j(resources, "resources");
            if (desiredHeight != null) {
                return SvgUtil.renderAsBitmapWithHeight$default(SvgUtil.INSTANCE, new ByteArrayInputStream(getByteArray()), desiredHeight.intValue(), null, 4, null);
            }
            float fIntValue = this.shieldSprite.spriteAttributes().width().intValue();
            float fIntValue2 = this.shieldSprite.spriteAttributes().height().intValue();
            return SvgUtil.renderAsBitmapWith$default(SvgUtil.INSTANCE, new ByteArrayInputStream(getByteArray()), (int) TypedValue.applyDimension(1, fIntValue, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, fIntValue2, resources.getDisplayMetrics()), null, 8, null);
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("MapboxDesignedShield(url='");
            sb.append(getUrl());
            sb.append("', byteArray=");
            String string = Arrays.toString(getByteArray());
            Intrinsics.i(string, "java.util.Arrays.toString(this)");
            sb.append(string);
            sb.append(", mapboxShield=");
            sb.append(this.mapboxShield);
            sb.append(", shieldSprite=");
            sb.append(this.shieldSprite);
            sb.append(')');
            return sb.toString();
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0003J\u0013\u0010\r\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J!\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/mapbox/navigation/ui/shield/model/RouteShield$MapboxLegacyShield;", "Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "url", "", "byteArray", "", "initialUrl", "(Ljava/lang/String;[BLjava/lang/String;)V", "getInitialUrl", "()Ljava/lang/String;", "compareWith", "", "other", "equals", "", "hashCode", "", "toBitmap", "Landroid/graphics/Bitmap;", "resources", "Landroid/content/res/Resources;", "desiredHeight", "(Landroid/content/res/Resources;Ljava/lang/Integer;)Landroid/graphics/Bitmap;", "toString", "Companion", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class MapboxLegacyShield extends RouteShield {

        @NotNull
        private static final Companion Companion = new Companion(null);

        @Deprecated
        private static final float DEFAULT_HEIGHT_FOR_LEGACY_DIP = 36.0f;

        @NotNull
        private final String initialUrl;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/ui/shield/model/RouteShield$MapboxLegacyShield$Companion;", "", "()V", "DEFAULT_HEIGHT_FOR_LEGACY_DIP", "", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        private static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapboxLegacyShield(@NotNull String url, @NotNull byte[] byteArray, @NotNull String initialUrl) {
            super(url, byteArray, null);
            Intrinsics.j(url, "url");
            Intrinsics.j(byteArray, "byteArray");
            Intrinsics.j(initialUrl, "initialUrl");
            this.initialUrl = initialUrl;
        }

        public final boolean compareWith(@Nullable String other) {
            return Intrinsics.e(this.initialUrl, other);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(MapboxLegacyShield.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.shield.model.RouteShield.MapboxLegacyShield");
            }
            MapboxLegacyShield mapboxLegacyShield = (MapboxLegacyShield) other;
            return Intrinsics.e(getUrl(), mapboxLegacyShield.getUrl()) && Arrays.equals(getByteArray(), mapboxLegacyShield.getByteArray()) && Intrinsics.e(this.initialUrl, mapboxLegacyShield.initialUrl);
        }

        @NotNull
        public final String getInitialUrl() {
            return this.initialUrl;
        }

        public int hashCode() {
            return (((getUrl().hashCode() * 31) + Arrays.hashCode(getByteArray())) * 31) + this.initialUrl.hashCode();
        }

        @Override // com.mapbox.navigation.ui.shield.model.RouteShield
        @Nullable
        public Bitmap toBitmap(@NotNull Resources resources, @Nullable Integer desiredHeight) {
            Intrinsics.j(resources, "resources");
            return SvgUtil.renderAsBitmapWithHeight$default(SvgUtil.INSTANCE, new ByteArrayInputStream(getByteArray()), desiredHeight == null ? (int) TypedValue.applyDimension(1, DEFAULT_HEIGHT_FOR_LEGACY_DIP, resources.getDisplayMetrics()) : desiredHeight.intValue(), null, 4, null);
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("MapboxLegacyShield(url='");
            sb.append(getUrl());
            sb.append("', byteArray=");
            String string = Arrays.toString(getByteArray());
            Intrinsics.i(string, "java.util.Arrays.toString(this)");
            sb.append(string);
            sb.append(", initialUrl=");
            sb.append(this.initialUrl);
            sb.append(')');
            return sb.toString();
        }
    }

    public /* synthetic */ RouteShield(String str, byte[] bArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bArr);
    }

    public static /* synthetic */ Bitmap toBitmap$default(RouteShield routeShield, Resources resources, Integer num, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toBitmap");
        }
        if ((i7 & 2) != 0) {
            num = null;
        }
        return routeShield.toBitmap(resources, num);
    }

    @NotNull
    public final byte[] getByteArray() {
        return this.byteArray;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public abstract Bitmap toBitmap(@NotNull Resources resources, @Nullable Integer desiredHeight);

    private RouteShield(String str, byte[] bArr) {
        this.url = str;
        this.byteArray = bArr;
    }
}
