package com.mapbox.maps.renderer.widget;

import android.graphics.Bitmap;
import com.mapbox.maps.MapboxExperimental;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B-\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tB#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\nB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005H\u0016J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0018\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0017J\u000e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u0003R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/mapbox/maps/renderer/widget/BitmapWidget;", "Lcom/mapbox/maps/renderer/widget/Widget;", "bitmap", "Landroid/graphics/Bitmap;", "position", "Lcom/mapbox/maps/renderer/widget/WidgetPosition;", "marginX", "", "marginY", "(Landroid/graphics/Bitmap;Lcom/mapbox/maps/renderer/widget/WidgetPosition;FF)V", "(Landroid/graphics/Bitmap;Lcom/mapbox/maps/renderer/widget/WidgetPosition;F)V", "originalPosition", "(Landroid/graphics/Bitmap;Lcom/mapbox/maps/renderer/widget/WidgetPosition;)V", "renderer", "Lcom/mapbox/maps/renderer/widget/BitmapWidgetRenderer;", "getRenderer$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/widget/BitmapWidgetRenderer;", "getPosition", "getRotation", "setPosition", "", "widgetPosition", "setRotation", "angleDegrees", "setTranslation", "translationX", "translationY", "updateBitmap", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@MapboxExperimental
public class BitmapWidget extends Widget {

    @NotNull
    private final WidgetPosition originalPosition;

    @NotNull
    private final BitmapWidgetRenderer renderer;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public BitmapWidget(@NotNull Bitmap bitmap) {
        this(bitmap, (WidgetPosition) null, 2, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        Intrinsics.j(bitmap, "bitmap");
    }

    @Override // com.mapbox.maps.renderer.widget.Widget
    @NotNull
    public WidgetPosition getPosition() {
        return getRenderer().getPosition();
    }

    @Override // com.mapbox.maps.renderer.widget.Widget
    public float getRotation() {
        return getRenderer().getRotationDegrees();
    }

    @Override // com.mapbox.maps.renderer.widget.Widget
    public void setPosition(@NotNull WidgetPosition widgetPosition) {
        Intrinsics.j(widgetPosition, "widgetPosition");
        getRenderer().setPosition(widgetPosition);
        triggerRepaint$sdk_publicRelease();
    }

    @Override // com.mapbox.maps.renderer.widget.Widget
    public void setRotation(float angleDegrees) {
        getRenderer().setRotation(angleDegrees);
        triggerRepaint$sdk_publicRelease();
    }

    @Override // com.mapbox.maps.renderer.widget.Widget
    @Deprecated(message = "setTranslation is deprecated, please use setPosition instead.", replaceWith = @ReplaceWith(expression = "setPosition", imports = {}))
    public void setTranslation(final float translationX, final float translationY) {
        setPosition(WidgetPositionKt.WidgetPosition(new Function1<WidgetPosition.Builder, Unit>() { // from class: com.mapbox.maps.renderer.widget.BitmapWidget.setTranslation.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((WidgetPosition.Builder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull WidgetPosition.Builder WidgetPosition) {
                Intrinsics.j(WidgetPosition, "$this$WidgetPosition");
                WidgetPosition.m1968setHorizontalAlignment(BitmapWidget.this.originalPosition.getHorizontalAlignment());
                WidgetPosition.m1971setVerticalAlignment(BitmapWidget.this.originalPosition.getVerticalAlignment());
                WidgetPosition.m1969setOffsetX(BitmapWidget.this.originalPosition.getOffsetX() + translationX);
                WidgetPosition.m1970setOffsetY(BitmapWidget.this.originalPosition.getOffsetY() + translationY);
            }
        }));
    }

    public final void updateBitmap(@NotNull Bitmap bitmap) {
        Intrinsics.j(bitmap, "bitmap");
        getRenderer().updateBitmap(bitmap);
        triggerRepaint$sdk_publicRelease();
    }

    public /* synthetic */ BitmapWidget(Bitmap bitmap, WidgetPosition widgetPosition, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(bitmap, (i7 & 2) != 0 ? WidgetPositionKt.WidgetPosition(new Function1<WidgetPosition.Builder, Unit>() { // from class: com.mapbox.maps.renderer.widget.BitmapWidget.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((WidgetPosition.Builder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull WidgetPosition.Builder WidgetPosition) {
                Intrinsics.j(WidgetPosition, "$this$WidgetPosition");
                WidgetPosition.m1971setVerticalAlignment(WidgetPosition.Vertical.TOP);
                WidgetPosition.m1968setHorizontalAlignment(WidgetPosition.Horizontal.LEFT);
                WidgetPosition.m1969setOffsetX(0.0f);
                WidgetPosition.m1970setOffsetY(0.0f);
            }
        }) : widgetPosition);
    }

    @Override // com.mapbox.maps.renderer.widget.Widget
    @NotNull
    /* JADX INFO: renamed from: getRenderer$sdk_publicRelease, reason: from getter */
    public BitmapWidgetRenderer getRenderer() {
        return this.renderer;
    }

    @JvmOverloads
    public BitmapWidget(@NotNull Bitmap bitmap, @NotNull WidgetPosition originalPosition) {
        Intrinsics.j(bitmap, "bitmap");
        Intrinsics.j(originalPosition, "originalPosition");
        this.originalPosition = originalPosition;
        this.renderer = new BitmapWidgetRenderer(bitmap, originalPosition);
    }

    public /* synthetic */ BitmapWidget(Bitmap bitmap, WidgetPosition widgetPosition, float f7, float f8, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i7 & 2) != 0) {
            widgetPosition = new WidgetPosition(WidgetPosition.Horizontal.LEFT, WidgetPosition.Vertical.TOP);
        }
        this(bitmap, widgetPosition, (i7 & 4) != 0 ? 0.0f : f7, (i7 & 8) != 0 ? 0.0f : f8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Constructor with margins is deprecated, the offset parameters has been merged into the WidgetPosition class, and the legacy constructor might be removed in future releases.", replaceWith = @ReplaceWith(expression = "BitmapWidget(context, position)", imports = {}))
    public BitmapWidget(@NotNull Bitmap bitmap, @NotNull final WidgetPosition position, final float f7, final float f8) {
        this(bitmap, WidgetPositionKt.WidgetPosition(new Function1<WidgetPosition.Builder, Unit>() { // from class: com.mapbox.maps.renderer.widget.BitmapWidget.2

            /* JADX INFO: renamed from: com.mapbox.maps.renderer.widget.BitmapWidget$2$WhenMappings */
            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;
                public static final /* synthetic */ int[] $EnumSwitchMapping$1;

                static {
                    int[] iArr = new int[WidgetPosition.Horizontal.values().length];
                    iArr[WidgetPosition.Horizontal.LEFT.ordinal()] = 1;
                    iArr[WidgetPosition.Horizontal.CENTER.ordinal()] = 2;
                    iArr[WidgetPosition.Horizontal.RIGHT.ordinal()] = 3;
                    $EnumSwitchMapping$0 = iArr;
                    int[] iArr2 = new int[WidgetPosition.Vertical.values().length];
                    iArr2[WidgetPosition.Vertical.TOP.ordinal()] = 1;
                    iArr2[WidgetPosition.Vertical.CENTER.ordinal()] = 2;
                    iArr2[WidgetPosition.Vertical.BOTTOM.ordinal()] = 3;
                    $EnumSwitchMapping$1 = iArr2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((WidgetPosition.Builder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull WidgetPosition.Builder WidgetPosition) {
                float f9;
                float f10;
                Intrinsics.j(WidgetPosition, "$this$WidgetPosition");
                WidgetPosition.m1968setHorizontalAlignment(position.getHorizontalAlignment());
                WidgetPosition.m1971setVerticalAlignment(position.getVerticalAlignment());
                int i7 = WhenMappings.$EnumSwitchMapping$0[position.getHorizontalAlignment().ordinal()];
                if (i7 == 1 || i7 == 2) {
                    f9 = f7;
                } else {
                    if (i7 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f9 = -f7;
                }
                WidgetPosition.m1969setOffsetX(f9);
                int i8 = WhenMappings.$EnumSwitchMapping$1[position.getVerticalAlignment().ordinal()];
                if (i8 == 1 || i8 == 2) {
                    f10 = f8;
                } else {
                    if (i8 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f10 = -f8;
                }
                WidgetPosition.m1970setOffsetY(f10);
            }
        }));
        Intrinsics.j(bitmap, "bitmap");
        Intrinsics.j(position, "position");
    }

    public /* synthetic */ BitmapWidget(Bitmap bitmap, WidgetPosition widgetPosition, float f7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i7 & 2) != 0) {
            widgetPosition = new WidgetPosition(WidgetPosition.Horizontal.LEFT, WidgetPosition.Vertical.TOP);
        }
        this(bitmap, widgetPosition, (i7 & 4) != 0 ? 0.0f : f7);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Constructor with margins is deprecated, the offset parameters has been merged into the WidgetPosition class, and the legacy constructor might be removed in future releases.", replaceWith = @ReplaceWith(expression = "BitmapWidget(context, position)", imports = {}))
    public BitmapWidget(@NotNull Bitmap bitmap, @NotNull WidgetPosition position, float f7) {
        this(bitmap, position, f7, 0.0f);
        Intrinsics.j(bitmap, "bitmap");
        Intrinsics.j(position, "position");
    }
}
