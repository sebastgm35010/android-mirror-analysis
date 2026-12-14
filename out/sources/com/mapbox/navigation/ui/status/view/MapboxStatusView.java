package com.mapbox.navigation.ui.status.view;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.annotation.AnimatorRes;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mapbox.navigation.ui.status.R;
import com.mapbox.navigation.ui.status.databinding.MapboxStatusViewLayoutBinding;
import com.mapbox.navigation.ui.status.model.Status;
import com.mapbox.navigation.utils.internal.android.ViewExKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\u0017\u00101\u001a\u0002022\n\b\u0002\u00103\u001a\u0004\u0018\u00010\"¢\u0006\u0002\u00104J\b\u00105\u001a\u000202H\u0002J\u0010\u00106\u001a\u0002022\u0006\u00103\u001a\u00020\"H\u0002J\u0012\u00107\u001a\u00020)2\b\b\u0002\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u000202H\u0014J\u0010\u0010;\u001a\u0002022\b\u0010<\u001a\u0004\u0018\u00010\u0014J\u0012\u0010=\u001a\u0004\u0018\u00010\u00142\u0006\u00103\u001a\u00020\"H\u0002J\u0010\u0010>\u001a\u00020)2\u0006\u0010<\u001a\u00020\u0014H\u0002J\u0010\u0010?\u001a\u0002022\u0006\u0010<\u001a\u00020\u0014H\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b!\u0010#R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010*\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001cR\u0011\u0010-\u001a\u00020.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100¨\u0006@"}, d2 = {"Lcom/mapbox/navigation/ui/status/view/MapboxStatusView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "binding", "Lcom/mapbox/navigation/ui/status/databinding/MapboxStatusViewLayoutBinding;", "containerView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getContainerView", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "<set-?>", "Lcom/mapbox/navigation/ui/status/model/Status;", "currentStatus", "getCurrentStatus", "()Lcom/mapbox/navigation/ui/status/model/Status;", "hideAnimRes", "getHideAnimRes", "()I", "setHideAnimRes", "(I)V", "iconImage", "Landroidx/appcompat/widget/AppCompatImageView;", "getIconImage", "()Landroidx/appcompat/widget/AppCompatImageView;", "isRendered", "", "()Z", "messageTextView", "Landroidx/appcompat/widget/AppCompatTextView;", "getMessageTextView", "()Landroidx/appcompat/widget/AppCompatTextView;", "pendingHideAnimation", "Landroid/animation/Animator;", "showAnimRes", "getShowAnimRes", "setShowAnimRes", "spinnerProgressBar", "Landroid/widget/ProgressBar;", "getSpinnerProgressBar", "()Landroid/widget/ProgressBar;", "cancel", "", "animated", "(Ljava/lang/Boolean;)V", "cancelPendingAnimations", "hide", "hideAnimator", "delay", "", "onDetachedFromWindow", "render", "status", "show", "showAnimator", "updateView", "libnavui-status_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxStatusView extends FrameLayout {

    @NotNull
    private final MapboxStatusViewLayoutBinding binding;

    @NotNull
    private final ConstraintLayout containerView;

    @Nullable
    private Status currentStatus;

    @AnimatorRes
    private int hideAnimRes;

    @NotNull
    private final AppCompatImageView iconImage;

    @NotNull
    private final AppCompatTextView messageTextView;

    @Nullable
    private Animator pendingHideAnimation;

    @AnimatorRes
    private int showAnimRes;

    @NotNull
    private final ProgressBar spinnerProgressBar;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxStatusView(@NotNull Context context) {
        this(context, null);
        Intrinsics.j(context, "context");
    }

    public static /* synthetic */ void cancel$default(MapboxStatusView mapboxStatusView, Boolean bool, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            bool = null;
        }
        mapboxStatusView.cancel(bool);
    }

    private final void cancelPendingAnimations() {
        Animator animator = this.pendingHideAnimation;
        if (animator == null) {
            return;
        }
        animator.cancel();
    }

    private final void hide(boolean animated) {
        cancelPendingAnimations();
        Animator animatorHideAnimator$default = hideAnimator$default(this, 0L, 1, null);
        if (!animated) {
            animatorHideAnimator$default.setDuration(0L);
        }
        animatorHideAnimator$default.start();
    }

    private final Animator hideAnimator(long delay) {
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), this.hideAnimRes);
        animatorLoadAnimator.setTarget(this);
        animatorLoadAnimator.setStartDelay(delay);
        Intrinsics.i(animatorLoadAnimator, "");
        animatorLoadAnimator.addListener(new Animator.AnimatorListener() { // from class: com.mapbox.navigation.ui.status.view.MapboxStatusView$hideAnimator$lambda-11$$inlined$doOnFinish$1
            private boolean cancelled;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator) {
                Intrinsics.j(animator, "animator");
                this.cancelled = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator) {
                Intrinsics.j(animator, "animator");
                if (this.cancelled) {
                    return;
                }
                ViewExKt.setInvisible(this.this$0, true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator) {
                Intrinsics.j(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator) {
                Intrinsics.j(animator, "animator");
            }
        });
        Intrinsics.i(animatorLoadAnimator, "loadAnimator(context, hi…e\n            }\n        }");
        return animatorLoadAnimator;
    }

    static /* synthetic */ Animator hideAnimator$default(MapboxStatusView mapboxStatusView, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 0;
        }
        return mapboxStatusView.hideAnimator(j7);
    }

    private final Status show(boolean animated) {
        Status status = this.currentStatus;
        if (status == null) {
            return null;
        }
        cancelPendingAnimations();
        ArrayList arrayList = new ArrayList();
        if (isRendered()) {
            arrayList.add(hideAnimator$default(this, 0L, 1, null));
        }
        arrayList.add(showAnimator(status));
        if (status.getDuration() > 0 && status.getDuration() < Long.MAX_VALUE) {
            Animator animatorHideAnimator = hideAnimator(status.getDuration());
            this.pendingHideAnimation = animatorHideAnimator;
            arrayList.add(animatorHideAnimator);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(arrayList);
        if (!animated) {
            animatorSet.setDuration(0L);
        }
        animatorSet.start();
        return status;
    }

    private final Animator showAnimator(final Status status) {
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), this.showAnimRes);
        animatorLoadAnimator.setTarget(this);
        animatorLoadAnimator.addListener(new Animator.AnimatorListener() { // from class: com.mapbox.navigation.ui.status.view.MapboxStatusView$showAnimator$1$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator p6) {
                Intrinsics.j(p6, "p0");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator p6) {
                Intrinsics.j(p6, "p0");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator p6) {
                Intrinsics.j(p6, "p0");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator p6) {
                Intrinsics.j(p6, "p0");
                ViewExKt.setInvisible(this.this$0, false);
                this.this$0.updateView(status);
            }
        });
        Intrinsics.i(animatorLoadAnimator, "loadAnimator(context, sh…}\n            )\n        }");
        return animatorLoadAnimator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateView(Status status) {
        this.messageTextView.setText(status.getMessage());
        ViewExKt.setVisible(this.spinnerProgressBar, status.getSpinner());
        ViewExKt.setVisible(this.iconImage, status.getIcon() > 0);
        this.iconImage.setImageResource(status.getIcon());
    }

    public final void cancel(@Nullable Boolean animated) {
        boolean zBooleanValue;
        if (isRendered()) {
            if (animated == null) {
                Status status = this.currentStatus;
                zBooleanValue = status == null ? true : status.getAnimated();
            } else {
                zBooleanValue = animated.booleanValue();
            }
            hide(zBooleanValue);
        }
    }

    @NotNull
    public final ConstraintLayout getContainerView() {
        return this.containerView;
    }

    @Nullable
    public final Status getCurrentStatus() {
        return this.currentStatus;
    }

    public final int getHideAnimRes() {
        return this.hideAnimRes;
    }

    @NotNull
    public final AppCompatImageView getIconImage() {
        return this.iconImage;
    }

    @NotNull
    public final AppCompatTextView getMessageTextView() {
        return this.messageTextView;
    }

    public final int getShowAnimRes() {
        return this.showAnimRes;
    }

    @NotNull
    public final ProgressBar getSpinnerProgressBar() {
        return this.spinnerProgressBar;
    }

    public final boolean isRendered() {
        return ViewExKt.isVisible(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.currentStatus = null;
        cancelPendingAnimations();
    }

    public final void render(@Nullable Status status) {
        if (status == null) {
            return;
        }
        this.currentStatus = status;
        show(status.getAnimated());
    }

    public final void setHideAnimRes(int i7) {
        this.hideAnimRes = i7;
    }

    public final void setShowAnimRes(int i7) {
        this.showAnimRes = i7;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxStatusView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxStatusView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, R.style.MapboxStyleStatusView);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxStatusView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        Intrinsics.j(context, "context");
        MapboxStatusViewLayoutBinding mapboxStatusViewLayoutBindingInflate = MapboxStatusViewLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(mapboxStatusViewLayoutBindingInflate, "inflate(LayoutInflater.from(context), this)");
        this.binding = mapboxStatusViewLayoutBindingInflate;
        ConstraintLayout constraintLayout = mapboxStatusViewLayoutBindingInflate.container;
        Intrinsics.i(constraintLayout, "binding.container");
        this.containerView = constraintLayout;
        ProgressBar progressBar = mapboxStatusViewLayoutBindingInflate.progressBar;
        Intrinsics.i(progressBar, "binding.progressBar");
        this.spinnerProgressBar = progressBar;
        AppCompatImageView appCompatImageView = mapboxStatusViewLayoutBindingInflate.iconImage;
        Intrinsics.i(appCompatImageView, "binding.iconImage");
        this.iconImage = appCompatImageView;
        AppCompatTextView appCompatTextView = mapboxStatusViewLayoutBindingInflate.messageText;
        Intrinsics.i(appCompatTextView, "binding.messageText");
        this.messageTextView = appCompatTextView;
        if (!isInEditMode()) {
            ViewExKt.setInvisible(this, true);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MapboxStatusView, 0, R.style.MapboxStyleStatusView);
        try {
            setShowAnimRes(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MapboxStatusView_statusViewShowAnimator, android.R.animator.fade_in));
            setHideAnimRes(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MapboxStatusView_statusViewHideAnimator, android.R.animator.fade_out));
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MapboxStatusView_statusViewProgressBarDrawable);
            if (drawable != null) {
                getSpinnerProgressBar().setIndeterminateDrawable(drawable);
            }
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.MapboxStatusView_statusViewProgressBarTint);
            if (colorStateList != null) {
                getSpinnerProgressBar().setIndeterminateTintList(colorStateList);
            }
            ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.MapboxStatusView_statusViewIconTint);
            if (colorStateList2 != null) {
                getIconImage().setImageTintList(colorStateList2);
            }
            getMessageTextView().setTextAppearance(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.MapboxStatusView_statusViewTextAppearance, R.style.MapboxStyleStatusView_TextAppearance));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
