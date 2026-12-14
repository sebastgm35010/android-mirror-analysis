package com.mapbox.maps.viewannotation;

import android.view.View;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b!\b\u0080\b\u0018\u0000 92\u00020\u0001:\u00019BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0002\u0010\u000fJ\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\rHÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003JQ\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u00105\u001a\u00020\u00072\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\rHÖ\u0001J\t\u00108\u001a\u00020\u0019HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006:"}, d2 = {"Lcom/mapbox/maps/viewannotation/ViewAnnotation;", "", "view", "Landroid/view/View;", "attachStateListener", "Landroid/view/View$OnAttachStateChangeListener;", "handleVisibilityAutomatically", "", "visibility", "Lcom/mapbox/maps/viewannotation/ViewAnnotationVisibility;", "viewLayoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "measuredWidth", "", "measuredHeight", "(Landroid/view/View;Landroid/view/View$OnAttachStateChangeListener;ZLcom/mapbox/maps/viewannotation/ViewAnnotationVisibility;Landroid/widget/FrameLayout$LayoutParams;II)V", "getAttachStateListener", "()Landroid/view/View$OnAttachStateChangeListener;", "setAttachStateListener", "(Landroid/view/View$OnAttachStateChangeListener;)V", "getHandleVisibilityAutomatically", "()Z", "setHandleVisibilityAutomatically", "(Z)V", "id", "", "getId", "()Ljava/lang/String;", "isVisible", "getMeasuredHeight", "()I", "setMeasuredHeight", "(I)V", "getMeasuredWidth", "setMeasuredWidth", "getView", "()Landroid/view/View;", "getViewLayoutParams", "()Landroid/widget/FrameLayout$LayoutParams;", "setViewLayoutParams", "(Landroid/widget/FrameLayout$LayoutParams;)V", "getVisibility", "()Lcom/mapbox/maps/viewannotation/ViewAnnotationVisibility;", "setVisibility", "(Lcom/mapbox/maps/viewannotation/ViewAnnotationVisibility;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ViewAnnotation {

    @Nullable
    private View.OnAttachStateChangeListener attachStateListener;
    private boolean handleVisibilityAutomatically;

    @NotNull
    private final String id;
    private int measuredHeight;
    private int measuredWidth;

    @NotNull
    private final View view;

    @NotNull
    private FrameLayout.LayoutParams viewLayoutParams;

    @NotNull
    private ViewAnnotationVisibility visibility;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static int VIEW_ANNOTATION_CURRENT_ID = 42;
    private static final int USER_FIXED_DIMENSION = -1;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/maps/viewannotation/ViewAnnotation$Companion;", "", "()V", "USER_FIXED_DIMENSION", "", "getUSER_FIXED_DIMENSION$sdk_publicRelease", "()I", "VIEW_ANNOTATION_CURRENT_ID", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getUSER_FIXED_DIMENSION$sdk_publicRelease() {
            return ViewAnnotation.USER_FIXED_DIMENSION;
        }

        private Companion() {
        }
    }

    public ViewAnnotation(@NotNull View view, @Nullable View.OnAttachStateChangeListener onAttachStateChangeListener, boolean z6, @NotNull ViewAnnotationVisibility visibility, @NotNull FrameLayout.LayoutParams viewLayoutParams, int i7, int i8) {
        Intrinsics.j(view, "view");
        Intrinsics.j(visibility, "visibility");
        Intrinsics.j(viewLayoutParams, "viewLayoutParams");
        this.view = view;
        this.attachStateListener = onAttachStateChangeListener;
        this.handleVisibilityAutomatically = z6;
        this.visibility = visibility;
        this.viewLayoutParams = viewLayoutParams;
        this.measuredWidth = i7;
        this.measuredHeight = i8;
        int i9 = VIEW_ANNOTATION_CURRENT_ID;
        VIEW_ANNOTATION_CURRENT_ID = i9 + 1;
        this.id = String.valueOf(i9);
    }

    public static /* synthetic */ ViewAnnotation copy$default(ViewAnnotation viewAnnotation, View view, View.OnAttachStateChangeListener onAttachStateChangeListener, boolean z6, ViewAnnotationVisibility viewAnnotationVisibility, FrameLayout.LayoutParams layoutParams, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            view = viewAnnotation.view;
        }
        if ((i9 & 2) != 0) {
            onAttachStateChangeListener = viewAnnotation.attachStateListener;
        }
        View.OnAttachStateChangeListener onAttachStateChangeListener2 = onAttachStateChangeListener;
        if ((i9 & 4) != 0) {
            z6 = viewAnnotation.handleVisibilityAutomatically;
        }
        boolean z7 = z6;
        if ((i9 & 8) != 0) {
            viewAnnotationVisibility = viewAnnotation.visibility;
        }
        ViewAnnotationVisibility viewAnnotationVisibility2 = viewAnnotationVisibility;
        if ((i9 & 16) != 0) {
            layoutParams = viewAnnotation.viewLayoutParams;
        }
        FrameLayout.LayoutParams layoutParams2 = layoutParams;
        if ((i9 & 32) != 0) {
            i7 = viewAnnotation.measuredWidth;
        }
        int i10 = i7;
        if ((i9 & 64) != 0) {
            i8 = viewAnnotation.measuredHeight;
        }
        return viewAnnotation.copy(view, onAttachStateChangeListener2, z7, viewAnnotationVisibility2, layoutParams2, i10, i8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final View getView() {
        return this.view;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final View.OnAttachStateChangeListener getAttachStateListener() {
        return this.attachStateListener;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHandleVisibilityAutomatically() {
        return this.handleVisibilityAutomatically;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ViewAnnotationVisibility getVisibility() {
        return this.visibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FrameLayout.LayoutParams getViewLayoutParams() {
        return this.viewLayoutParams;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMeasuredWidth() {
        return this.measuredWidth;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMeasuredHeight() {
        return this.measuredHeight;
    }

    @NotNull
    public final ViewAnnotation copy(@NotNull View view, @Nullable View.OnAttachStateChangeListener attachStateListener, boolean handleVisibilityAutomatically, @NotNull ViewAnnotationVisibility visibility, @NotNull FrameLayout.LayoutParams viewLayoutParams, int measuredWidth, int measuredHeight) {
        Intrinsics.j(view, "view");
        Intrinsics.j(visibility, "visibility");
        Intrinsics.j(viewLayoutParams, "viewLayoutParams");
        return new ViewAnnotation(view, attachStateListener, handleVisibilityAutomatically, visibility, viewLayoutParams, measuredWidth, measuredHeight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewAnnotation)) {
            return false;
        }
        ViewAnnotation viewAnnotation = (ViewAnnotation) other;
        return Intrinsics.e(this.view, viewAnnotation.view) && Intrinsics.e(this.attachStateListener, viewAnnotation.attachStateListener) && this.handleVisibilityAutomatically == viewAnnotation.handleVisibilityAutomatically && this.visibility == viewAnnotation.visibility && Intrinsics.e(this.viewLayoutParams, viewAnnotation.viewLayoutParams) && this.measuredWidth == viewAnnotation.measuredWidth && this.measuredHeight == viewAnnotation.measuredHeight;
    }

    @Nullable
    public final View.OnAttachStateChangeListener getAttachStateListener() {
        return this.attachStateListener;
    }

    public final boolean getHandleVisibilityAutomatically() {
        return this.handleVisibilityAutomatically;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getMeasuredHeight() {
        return this.measuredHeight;
    }

    public final int getMeasuredWidth() {
        return this.measuredWidth;
    }

    @NotNull
    public final View getView() {
        return this.view;
    }

    @NotNull
    public final FrameLayout.LayoutParams getViewLayoutParams() {
        return this.viewLayoutParams;
    }

    @NotNull
    public final ViewAnnotationVisibility getVisibility() {
        return this.visibility;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public int hashCode() {
        int iHashCode = this.view.hashCode() * 31;
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.attachStateListener;
        int iHashCode2 = (iHashCode + (onAttachStateChangeListener == null ? 0 : onAttachStateChangeListener.hashCode())) * 31;
        boolean z6 = this.handleVisibilityAutomatically;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        return ((((((((iHashCode2 + r6) * 31) + this.visibility.hashCode()) * 31) + this.viewLayoutParams.hashCode()) * 31) + Integer.hashCode(this.measuredWidth)) * 31) + Integer.hashCode(this.measuredHeight);
    }

    public final boolean isVisible() {
        ViewAnnotationVisibility viewAnnotationVisibility = this.visibility;
        return viewAnnotationVisibility == ViewAnnotationVisibility.VISIBLE_AND_POSITIONED || viewAnnotationVisibility == ViewAnnotationVisibility.VISIBLE_AND_NOT_POSITIONED;
    }

    public final void setAttachStateListener(@Nullable View.OnAttachStateChangeListener onAttachStateChangeListener) {
        this.attachStateListener = onAttachStateChangeListener;
    }

    public final void setHandleVisibilityAutomatically(boolean z6) {
        this.handleVisibilityAutomatically = z6;
    }

    public final void setMeasuredHeight(int i7) {
        this.measuredHeight = i7;
    }

    public final void setMeasuredWidth(int i7) {
        this.measuredWidth = i7;
    }

    public final void setViewLayoutParams(@NotNull FrameLayout.LayoutParams layoutParams) {
        Intrinsics.j(layoutParams, "<set-?>");
        this.viewLayoutParams = layoutParams;
    }

    public final void setVisibility(@NotNull ViewAnnotationVisibility viewAnnotationVisibility) {
        Intrinsics.j(viewAnnotationVisibility, "<set-?>");
        this.visibility = viewAnnotationVisibility;
    }

    @NotNull
    public String toString() {
        return "ViewAnnotation(view=" + this.view + ", attachStateListener=" + this.attachStateListener + ", handleVisibilityAutomatically=" + this.handleVisibilityAutomatically + ", visibility=" + this.visibility + ", viewLayoutParams=" + this.viewLayoutParams + ", measuredWidth=" + this.measuredWidth + ", measuredHeight=" + this.measuredHeight + ')';
    }

    public /* synthetic */ ViewAnnotation(View view, View.OnAttachStateChangeListener onAttachStateChangeListener, boolean z6, ViewAnnotationVisibility viewAnnotationVisibility, FrameLayout.LayoutParams layoutParams, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, (i9 & 2) != 0 ? null : onAttachStateChangeListener, z6, viewAnnotationVisibility, layoutParams, i7, i8);
    }
}
