package com.mapbox.search.ui.utils;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\f\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u00018B\u0007\b\u0016¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013J\u0018\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000bH\u0002J%\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020 H\u0016¢\u0006\u0002\u0010!J5\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0002\u0010(JE\u0010)\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0019H\u0016¢\u0006\u0002\u0010/J=\u00100\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u00101\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\u0019H\u0016¢\u0006\u0002\u00103J-\u00104\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0019H\u0016¢\u0006\u0002\u00105J%\u00106\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020 H\u0016¢\u0006\u0002\u0010!J\u000e\u00107\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/mapbox/search/ui/utils/SearchBottomSheetBehavior;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Landroid/view/View;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "()V", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "currentStateChangedFromUser", "", "draggingAllowed", "getDraggingAllowed", "()Z", "setDraggingAllowed", "(Z)V", "onStateChangedListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/mapbox/search/ui/utils/SearchBottomSheetBehavior$OnStateChangedListener;", "addOnStateChangedListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "notifyListeners", "state", "", "fromUser", "onInterceptTouchEvent", "parent", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "child", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z", "onNestedPreFling", "coordinatorLayout", "target", "velocityX", "", "velocityY", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;FF)Z", "onNestedPreScroll", "dx", "dy", "consumed", "", "type", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;II[II)V", "onStartNestedScroll", "directTargetChild", "axes", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;II)Z", "onStopNestedScroll", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;I)V", "onTouchEvent", "removeOnStateChangedListener", "OnStateChangedListener", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchBottomSheetBehavior<V extends View> extends BottomSheetBehavior<V> {
    private boolean currentStateChangedFromUser;
    private boolean draggingAllowed;

    @NotNull
    private final CopyOnWriteArrayList<OnStateChangedListener> onStateChangedListeners;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/mapbox/search/ui/utils/SearchBottomSheetBehavior$OnStateChangedListener;", "", "onStateChanged", "", "newState", "", "fromUser", "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnStateChangedListener {
        void onStateChanged(int newState, boolean fromUser);
    }

    public SearchBottomSheetBehavior() {
        this.draggingAllowed = true;
        this.onStateChangedListeners = new CopyOnWriteArrayList<>();
        addBottomSheetCallback(new BottomSheetBehaviorCallbackAdapter(this) { // from class: com.mapbox.search.ui.utils.SearchBottomSheetBehavior.1
            final /* synthetic */ SearchBottomSheetBehavior<V> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.mapbox.search.ui.utils.BottomSheetBehaviorCallbackAdapter, com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onStateChanged(@NotNull View bottomSheet, int newState) {
                boolean z6;
                Intrinsics.j(bottomSheet, "bottomSheet");
                SearchBottomSheetBehavior<V> searchBottomSheetBehavior = this.this$0;
                switch (newState) {
                    case 1:
                        z6 = true;
                        break;
                    case 2:
                        z6 = ((SearchBottomSheetBehavior) searchBottomSheetBehavior).currentStateChangedFromUser;
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        z6 = false;
                        break;
                    default:
                        z6 = ((SearchBottomSheetBehavior) searchBottomSheetBehavior).currentStateChangedFromUser;
                        break;
                }
                ((SearchBottomSheetBehavior) searchBottomSheetBehavior).currentStateChangedFromUser = z6;
                SearchBottomSheetBehavior<V> searchBottomSheetBehavior2 = this.this$0;
                searchBottomSheetBehavior2.notifyListeners(newState, ((SearchBottomSheetBehavior) searchBottomSheetBehavior2).currentStateChangedFromUser);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyListeners(int state, boolean fromUser) {
        Iterator<T> it = this.onStateChangedListeners.iterator();
        while (it.hasNext()) {
            ((OnStateChangedListener) it.next()).onStateChanged(state, fromUser);
        }
    }

    public final void addOnStateChangedListener(@NotNull OnStateChangedListener listener) {
        Intrinsics.j(listener, "listener");
        this.onStateChangedListeners.add(listener);
    }

    public final boolean getDraggingAllowed() {
        return this.draggingAllowed;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(@NotNull CoordinatorLayout parent, @NotNull V child, @NotNull MotionEvent event) {
        Intrinsics.j(parent, "parent");
        Intrinsics.j(child, "child");
        Intrinsics.j(event, "event");
        return this.draggingAllowed && super.onInterceptTouchEvent(parent, child, event);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedPreFling(@NotNull CoordinatorLayout coordinatorLayout, @NotNull V child, @NotNull View target, float velocityX, float velocityY) {
        Intrinsics.j(coordinatorLayout, "coordinatorLayout");
        Intrinsics.j(child, "child");
        Intrinsics.j(target, "target");
        if (this.draggingAllowed) {
            return super.onNestedPreFling(coordinatorLayout, child, target, velocityX, velocityY);
        }
        return false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(@NotNull CoordinatorLayout coordinatorLayout, @NotNull V child, @NotNull View target, int dx, int dy, @NotNull int[] consumed, int type) {
        Intrinsics.j(coordinatorLayout, "coordinatorLayout");
        Intrinsics.j(child, "child");
        Intrinsics.j(target, "target");
        Intrinsics.j(consumed, "consumed");
        if (this.draggingAllowed) {
            super.onNestedPreScroll(coordinatorLayout, child, target, dx, dy, consumed, type);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(@NotNull CoordinatorLayout coordinatorLayout, @NotNull V child, @NotNull View directTargetChild, @NotNull View target, int axes, int type) {
        Intrinsics.j(coordinatorLayout, "coordinatorLayout");
        Intrinsics.j(child, "child");
        Intrinsics.j(directTargetChild, "directTargetChild");
        Intrinsics.j(target, "target");
        return this.draggingAllowed && super.onStartNestedScroll(coordinatorLayout, child, directTargetChild, target, axes, type);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onStopNestedScroll(@NotNull CoordinatorLayout coordinatorLayout, @NotNull V child, @NotNull View target, int type) {
        Intrinsics.j(coordinatorLayout, "coordinatorLayout");
        Intrinsics.j(child, "child");
        Intrinsics.j(target, "target");
        if (this.draggingAllowed) {
            super.onStopNestedScroll(coordinatorLayout, child, target, type);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(@NotNull CoordinatorLayout parent, @NotNull V child, @NotNull MotionEvent event) {
        Intrinsics.j(parent, "parent");
        Intrinsics.j(child, "child");
        Intrinsics.j(event, "event");
        return this.draggingAllowed && super.onTouchEvent(parent, child, event);
    }

    public final void removeOnStateChangedListener(@NotNull OnStateChangedListener listener) {
        Intrinsics.j(listener, "listener");
        this.onStateChangedListeners.remove(listener);
    }

    public final void setDraggingAllowed(boolean z6) {
        this.draggingAllowed = z6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBottomSheetBehavior(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        this.draggingAllowed = true;
        this.onStateChangedListeners = new CopyOnWriteArrayList<>();
        addBottomSheetCallback(new BottomSheetBehaviorCallbackAdapter(this) { // from class: com.mapbox.search.ui.utils.SearchBottomSheetBehavior.1
            final /* synthetic */ SearchBottomSheetBehavior<V> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.mapbox.search.ui.utils.BottomSheetBehaviorCallbackAdapter, com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onStateChanged(@NotNull View bottomSheet, int newState) {
                boolean z6;
                Intrinsics.j(bottomSheet, "bottomSheet");
                SearchBottomSheetBehavior<V> searchBottomSheetBehavior = this.this$0;
                switch (newState) {
                    case 1:
                        z6 = true;
                        break;
                    case 2:
                        z6 = ((SearchBottomSheetBehavior) searchBottomSheetBehavior).currentStateChangedFromUser;
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        z6 = false;
                        break;
                    default:
                        z6 = ((SearchBottomSheetBehavior) searchBottomSheetBehavior).currentStateChangedFromUser;
                        break;
                }
                ((SearchBottomSheetBehavior) searchBottomSheetBehavior).currentStateChangedFromUser = z6;
                SearchBottomSheetBehavior<V> searchBottomSheetBehavior2 = this.this$0;
                searchBottomSheetBehavior2.notifyListeners(newState, ((SearchBottomSheetBehavior) searchBottomSheetBehavior2).currentStateChangedFromUser);
            }
        });
    }
}
