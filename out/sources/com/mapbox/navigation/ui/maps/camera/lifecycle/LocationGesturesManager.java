package com.mapbox.navigation.ui.maps.camera.lifecycle;

import android.content.Context;
import android.view.MotionEvent;
import com.mapbox.android.gestures.AndroidGesturesManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/lifecycle/LocationGesturesManager;", "Lcom/mapbox/android/gestures/AndroidGesturesManager;", "context", "Landroid/content/Context;", "onUpEventCallback", "Lkotlin/Function1;", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "onTouchEvent", "", "motionEvent", "Landroid/view/MotionEvent;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationGesturesManager extends AndroidGesturesManager {

    @NotNull
    private final Function1<AndroidGesturesManager, Unit> onUpEventCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LocationGesturesManager(@NotNull Context context, @NotNull Function1<? super AndroidGesturesManager, Unit> onUpEventCallback) {
        super(context);
        Intrinsics.j(context, "context");
        Intrinsics.j(onUpEventCallback, "onUpEventCallback");
        this.onUpEventCallback = onUpEventCallback;
    }

    @Override // com.mapbox.android.gestures.AndroidGesturesManager
    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getActionMasked() == 1) {
            this.onUpEventCallback.invoke(this);
        }
        return super.onTouchEvent(motionEvent);
    }
}
