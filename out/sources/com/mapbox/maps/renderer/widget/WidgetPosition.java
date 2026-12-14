package com.mapbox.maps.renderer.widget;

import com.mapbox.maps.MapboxExperimental;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003\"#$B\u0017\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B'\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020!H\u0016R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006%"}, d2 = {"Lcom/mapbox/maps/renderer/widget/WidgetPosition;", "", "horizontal", "Lcom/mapbox/maps/renderer/widget/WidgetPosition$Horizontal;", "vertical", "Lcom/mapbox/maps/renderer/widget/WidgetPosition$Vertical;", "(Lcom/mapbox/maps/renderer/widget/WidgetPosition$Horizontal;Lcom/mapbox/maps/renderer/widget/WidgetPosition$Vertical;)V", "horizontalAlignment", "verticalAlignment", "offsetX", "", "offsetY", "(Lcom/mapbox/maps/renderer/widget/WidgetPosition$Horizontal;Lcom/mapbox/maps/renderer/widget/WidgetPosition$Vertical;FF)V", "getHorizontal$annotations", "()V", "getHorizontal", "()Lcom/mapbox/maps/renderer/widget/WidgetPosition$Horizontal;", "getHorizontalAlignment", "getOffsetX", "()F", "getOffsetY", "getVertical$annotations", "getVertical", "()Lcom/mapbox/maps/renderer/widget/WidgetPosition$Vertical;", "getVerticalAlignment", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/maps/renderer/widget/WidgetPosition$Builder;", "toString", "", "Builder", "Horizontal", "Vertical", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@MapboxExperimental
public final class WidgetPosition {

    @NotNull
    private final Horizontal horizontal;

    @NotNull
    private final Horizontal horizontalAlignment;
    private final float offsetX;
    private final float offsetY;

    @NotNull
    private final Vertical vertical;

    @NotNull
    private final Vertical verticalAlignment;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\nJ\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/mapbox/maps/renderer/widget/WidgetPosition$Builder;", "", "()V", "<set-?>", "Lcom/mapbox/maps/renderer/widget/WidgetPosition$Horizontal;", "horizontalAlignment", "getHorizontalAlignment", "()Lcom/mapbox/maps/renderer/widget/WidgetPosition$Horizontal;", "setHorizontalAlignment", "(Lcom/mapbox/maps/renderer/widget/WidgetPosition$Horizontal;)V", "", "offsetX", "getOffsetX", "()F", "setOffsetX", "(F)V", "offsetY", "getOffsetY", "setOffsetY", "Lcom/mapbox/maps/renderer/widget/WidgetPosition$Vertical;", "verticalAlignment", "getVerticalAlignment", "()Lcom/mapbox/maps/renderer/widget/WidgetPosition$Vertical;", "setVerticalAlignment", "(Lcom/mapbox/maps/renderer/widget/WidgetPosition$Vertical;)V", "build", "Lcom/mapbox/maps/renderer/widget/WidgetPosition;", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private float offsetX;
        private float offsetY;

        @NotNull
        private Horizontal horizontalAlignment = Horizontal.LEFT;

        @NotNull
        private Vertical verticalAlignment = Vertical.TOP;

        @NotNull
        public final WidgetPosition build() {
            return new WidgetPosition(this.horizontalAlignment, this.verticalAlignment, this.offsetX, this.offsetY, null);
        }

        @NotNull
        public final Horizontal getHorizontalAlignment() {
            return this.horizontalAlignment;
        }

        public final float getOffsetX() {
            return this.offsetX;
        }

        public final float getOffsetY() {
            return this.offsetY;
        }

        @NotNull
        public final Vertical getVerticalAlignment() {
            return this.verticalAlignment;
        }

        /* JADX INFO: renamed from: setHorizontalAlignment, reason: collision with other method in class */
        public final /* synthetic */ void m1968setHorizontalAlignment(Horizontal horizontal) {
            Intrinsics.j(horizontal, "<set-?>");
            this.horizontalAlignment = horizontal;
        }

        /* JADX INFO: renamed from: setOffsetX, reason: collision with other method in class */
        public final /* synthetic */ void m1969setOffsetX(float f7) {
            this.offsetX = f7;
        }

        /* JADX INFO: renamed from: setOffsetY, reason: collision with other method in class */
        public final /* synthetic */ void m1970setOffsetY(float f7) {
            this.offsetY = f7;
        }

        /* JADX INFO: renamed from: setVerticalAlignment, reason: collision with other method in class */
        public final /* synthetic */ void m1971setVerticalAlignment(Vertical vertical) {
            Intrinsics.j(vertical, "<set-?>");
            this.verticalAlignment = vertical;
        }

        @NotNull
        public final Builder setHorizontalAlignment(@NotNull Horizontal horizontalAlignment) {
            Intrinsics.j(horizontalAlignment, "horizontalAlignment");
            m1968setHorizontalAlignment(horizontalAlignment);
            return this;
        }

        @NotNull
        public final Builder setOffsetX(float offsetX) {
            m1969setOffsetX(offsetX);
            return this;
        }

        @NotNull
        public final Builder setOffsetY(float offsetY) {
            m1970setOffsetY(offsetY);
            return this;
        }

        @NotNull
        public final Builder setVerticalAlignment(@NotNull Vertical verticalAlignment) {
            Intrinsics.j(verticalAlignment, "verticalAlignment");
            m1971setVerticalAlignment(verticalAlignment);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/renderer/widget/WidgetPosition$Horizontal;", "", "(Ljava/lang/String;I)V", "LEFT", "CENTER", "RIGHT", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum Horizontal {
        LEFT,
        CENTER,
        RIGHT
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/renderer/widget/WidgetPosition$Vertical;", "", "(Ljava/lang/String;I)V", "TOP", "CENTER", "BOTTOM", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum Vertical {
        TOP,
        CENTER,
        BOTTOM
    }

    public /* synthetic */ WidgetPosition(Horizontal horizontal, Vertical vertical, float f7, float f8, DefaultConstructorMarker defaultConstructorMarker) {
        this(horizontal, vertical, f7, f8);
    }

    @Deprecated(message = "horizontal has been renamed to horizontalAlignment, and might be removed in future releases.", replaceWith = @ReplaceWith(expression = "horizontalAlignment", imports = {}))
    public static /* synthetic */ void getHorizontal$annotations() {
    }

    @Deprecated(message = "vertical has been renamed to verticalAlignment, and might be removed in future releases.", replaceWith = @ReplaceWith(expression = "verticalAlignment", imports = {}))
    public static /* synthetic */ void getVertical$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (other instanceof WidgetPosition) {
            WidgetPosition widgetPosition = (WidgetPosition) other;
            if (this.horizontalAlignment == widgetPosition.horizontalAlignment && this.verticalAlignment == widgetPosition.verticalAlignment && Float.compare(this.offsetX, widgetPosition.offsetX) == 0 && Float.compare(this.offsetY, widgetPosition.offsetY) == 0) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final Horizontal getHorizontal() {
        return this.horizontal;
    }

    @NotNull
    public final Horizontal getHorizontalAlignment() {
        return this.horizontalAlignment;
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    @NotNull
    public final Vertical getVertical() {
        return this.vertical;
    }

    @NotNull
    public final Vertical getVerticalAlignment() {
        return this.verticalAlignment;
    }

    public int hashCode() {
        return Objects.hash(this.horizontalAlignment, this.verticalAlignment, Float.valueOf(this.offsetX), Float.valueOf(this.offsetY));
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().setHorizontalAlignment(this.horizontalAlignment).setVerticalAlignment(this.verticalAlignment).setOffsetX(this.offsetX).setOffsetY(this.offsetY);
    }

    @NotNull
    public String toString() {
        return "WidgetPosition(horizontalAlignment=" + this.horizontalAlignment + ",verticalAlignment=" + this.verticalAlignment + ",offsetX=" + this.offsetX + ",offsetY=" + this.offsetY + ')';
    }

    private WidgetPosition(Horizontal horizontal, Vertical vertical, float f7, float f8) {
        this.horizontalAlignment = horizontal;
        this.verticalAlignment = vertical;
        this.offsetX = f7;
        this.offsetY = f8;
        this.horizontal = horizontal;
        this.vertical = vertical;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Direct constructor of WidgetPosition is deprecated, and might be removed in future releases.", replaceWith = @ReplaceWith(expression = "WidgetPosition.Builder()", imports = {}))
    public WidgetPosition(@NotNull Horizontal horizontal, @NotNull Vertical vertical) {
        this(horizontal, vertical, 0.0f, 0.0f);
        Intrinsics.j(horizontal, "horizontal");
        Intrinsics.j(vertical, "vertical");
    }
}
