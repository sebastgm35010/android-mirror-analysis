package com.mapbox.maps.renderer.widget;

import com.mapbox.maps.MapboxExperimental;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\b'\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000bH&J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\rH&J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH'J\u001d\u0010\u0015\u001a\u00020\t2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0000¢\u0006\u0002\b\u0017J\r\u0010\u0018\u001a\u00020\tH\u0000¢\u0006\u0002\b\u0019R\u0012\u0010\u0003\u001a\u00020\u0004X \u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mapbox/maps/renderer/widget/Widget;", "", "()V", "renderer", "Lcom/mapbox/maps/renderer/widget/WidgetRenderer;", "getRenderer$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/widget/WidgetRenderer;", "triggerRepaintAction", "Lkotlin/Function0;", "", "getPosition", "Lcom/mapbox/maps/renderer/widget/WidgetPosition;", "getRotation", "", "setPosition", "widgetPosition", "setRotation", "angleDegrees", "setTranslation", "translateX", "translateY", "setTriggerRepaintAction", "action", "setTriggerRepaintAction$sdk_publicRelease", "triggerRepaint", "triggerRepaint$sdk_publicRelease", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@MapboxExperimental
public abstract class Widget {

    @Nullable
    private Function0<Unit> triggerRepaintAction;

    @NotNull
    public abstract WidgetPosition getPosition();

    @NotNull
    public abstract WidgetRenderer getRenderer$sdk_publicRelease();

    public abstract float getRotation();

    public abstract void setPosition(@NotNull WidgetPosition widgetPosition);

    public abstract void setRotation(float angleDegrees);

    @Deprecated(message = "setTranslation is deprecated, please use setPosition instead.", replaceWith = @ReplaceWith(expression = "setPosition", imports = {}))
    public abstract void setTranslation(float translateX, float translateY);

    public final /* synthetic */ void setTriggerRepaintAction$sdk_publicRelease(Function0 action) {
        this.triggerRepaintAction = action;
    }

    public final /* synthetic */ void triggerRepaint$sdk_publicRelease() {
        Function0<Unit> function0 = this.triggerRepaintAction;
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }
}
