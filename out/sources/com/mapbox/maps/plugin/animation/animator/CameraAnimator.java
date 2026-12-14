package com.mapbox.maps.plugin.animation.animator;

import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.plugin.animation.CameraAnimatorOptions;
import com.mapbox.maps.plugin.animation.CameraAnimatorType;
import com.mapbox.maps.threading.AnimationThreadController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0013\b'\u0018\u0000 N*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0001NB#\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0015\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0011H\u0000¢\u0006\u0002\b5J\u0015\u00106\u001a\u0002032\u0006\u00104\u001a\u00020\u0013H\u0000¢\u0006\u0002\b7J\u0010\u00108\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0011J\u0010\u00109\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0013J\u0006\u0010:\u001a\u000203J\b\u0010;\u001a\u00020<H\u0016J\u0017\u0010=\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000'H\u0000¢\u0006\u0004\b>\u0010)J\b\u0010?\u001a\u00020\tH\u0002J\u0006\u0010@\u001a\u000203J\u0006\u0010A\u001a\u000203J\r\u0010B\u001a\u000203H\u0000¢\u0006\u0002\bCJ\r\u0010D\u001a\u000203H\u0000¢\u0006\u0002\bEJ\u0010\u0010F\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0011J\u0010\u0010G\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0013J\u0014\u0010H\u001a\u0002032\f\u0010I\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004J#\u0010J\u001a\u0002032\u0016\u0010K\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010<0'\"\u0004\u0018\u00010<¢\u0006\u0002\u0010LJ\u0006\u0010M\u001a\u000203R\u001a\u0010\b\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR(\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\rR\u0015\u0010\"\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u001b\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000'¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0012\u0010+\u001a\u00020,X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0016\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001100X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001300X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/mapbox/maps/plugin/animation/animator/CameraAnimator;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/animation/ValueAnimator;", "evaluator", "Landroid/animation/TypeEvaluator;", "cameraAnimatorOptions", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorOptions;", "(Landroid/animation/TypeEvaluator;Lcom/mapbox/maps/plugin/animation/CameraAnimatorOptions;)V", "canceled", "", "getCanceled$plugin_animation_publicRelease", "()Z", "setCanceled$plugin_animation_publicRelease", "(Z)V", "hasUserListeners", "getHasUserListeners$plugin_animation_publicRelease", "internalListener", "Landroid/animation/Animator$AnimatorListener;", "internalUpdateListener", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "isInternal", "isInternal$plugin_animation_publicRelease", "setInternal$plugin_animation_publicRelease", "<set-?>", "", "owner", "getOwner", "()Ljava/lang/String;", "setOwner$plugin_animation_publicRelease", "(Ljava/lang/String;)V", "registered", "skipped", "getSkipped$plugin_animation_publicRelease", "setSkipped$plugin_animation_publicRelease", "startValue", "getStartValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "targets", "", "getTargets", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "type", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorType;", "getType", "()Lcom/mapbox/maps/plugin/animation/CameraAnimatorType;", "userListeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "userUpdateListeners", "addInternalListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addInternalListener$plugin_animation_publicRelease", "addInternalUpdateListener", "addInternalUpdateListener$plugin_animation_publicRelease", "addListener", "addUpdateListener", "cancel", "getAnimatedValue", "", "getTargetValues", "getTargetValues$plugin_animation_publicRelease", "handleImmediateAnimationOnAPI23OrBelow", "removeAllListeners", "removeAllUpdateListeners", "removeInternalListener", "removeInternalListener$plugin_animation_publicRelease", "removeInternalUpdateListener", "removeInternalUpdateListener$plugin_animation_publicRelease", "removeListener", "removeUpdateListener", "setEvaluator", EasyDriveProp.VALUE, "setObjectValues", "values", "([Ljava/lang/Object;)V", TtmlNode.START, "Companion", "plugin-animation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"Recycle"})
public abstract class CameraAnimator<T> extends ValueAnimator {

    @NotNull
    private static final String TAG = "Mbgl-CameraAnimator";
    private boolean canceled;

    @Nullable
    private Animator.AnimatorListener internalListener;

    @Nullable
    private ValueAnimator.AnimatorUpdateListener internalUpdateListener;
    private boolean isInternal;

    @Nullable
    private String owner;
    private boolean registered;
    private boolean skipped;

    @Nullable
    private final T startValue;

    @NotNull
    private final T[] targets;

    @NotNull
    private final CopyOnWriteArraySet<Animator.AnimatorListener> userListeners;

    @NotNull
    private final CopyOnWriteArraySet<ValueAnimator.AnimatorUpdateListener> userUpdateListeners;

    public CameraAnimator(@NotNull TypeEvaluator<T> evaluator, @NotNull CameraAnimatorOptions<? extends T> cameraAnimatorOptions) {
        Intrinsics.j(evaluator, "evaluator");
        Intrinsics.j(cameraAnimatorOptions, "cameraAnimatorOptions");
        this.owner = cameraAnimatorOptions.getOwner();
        this.startValue = cameraAnimatorOptions.getStartValue();
        Object[] targets = cameraAnimatorOptions.getTargets();
        this.targets = targets;
        this.userUpdateListeners = new CopyOnWriteArraySet<>();
        this.userListeners = new CopyOnWriteArraySet<>();
        T t6 = targets[0];
        setObjectValues(t6, t6);
        setEvaluator(evaluator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean handleImmediateAnimationOnAPI23OrBelow() {
        return false;
    }

    public final void addInternalListener$plugin_animation_publicRelease(@NotNull Animator.AnimatorListener listener) {
        Intrinsics.j(listener, "listener");
        super.removeAllListeners();
        this.registered = true;
        this.internalListener = listener;
        super.addListener(listener);
        Iterator<T> it = this.userListeners.iterator();
        while (it.hasNext()) {
            super.addListener((Animator.AnimatorListener) it.next());
        }
    }

    public final void addInternalUpdateListener$plugin_animation_publicRelease(@NotNull ValueAnimator.AnimatorUpdateListener listener) {
        Intrinsics.j(listener, "listener");
        super.removeAllUpdateListeners();
        this.internalUpdateListener = listener;
        super.addUpdateListener(listener);
        Iterator<T> it = this.userUpdateListeners.iterator();
        while (it.hasNext()) {
            super.addUpdateListener((ValueAnimator.AnimatorUpdateListener) it.next());
        }
    }

    @Override // android.animation.Animator
    public final void addListener(@Nullable final Animator.AnimatorListener listener) {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>(this) { // from class: com.mapbox.maps.plugin.animation.animator.CameraAnimator.addListener.1
            final /* synthetic */ CameraAnimator<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1889invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1889invoke() {
                if (((CameraAnimator) this.this$0).internalListener != null) {
                    CameraAnimator.super.addListener(listener);
                }
                ((CameraAnimator) this.this$0).userListeners.add(listener);
            }
        });
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(@Nullable final ValueAnimator.AnimatorUpdateListener listener) {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>(this) { // from class: com.mapbox.maps.plugin.animation.animator.CameraAnimator.addUpdateListener.1
            final /* synthetic */ CameraAnimator<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1890invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1890invoke() {
                if (((CameraAnimator) this.this$0).internalUpdateListener != null) {
                    CameraAnimator.super.addUpdateListener(listener);
                }
                ((CameraAnimator) this.this$0).userUpdateListeners.add(listener);
            }
        });
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>(this) { // from class: com.mapbox.maps.plugin.animation.animator.CameraAnimator.cancel.1
            final /* synthetic */ CameraAnimator<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1891invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1891invoke() {
                this.this$0.setCanceled$plugin_animation_publicRelease(true);
                CameraAnimator.super.cancel();
            }
        });
    }

    @Override // android.animation.ValueAnimator
    @NotNull
    public Object getAnimatedValue() {
        Object animatedValue = super.getAnimatedValue();
        Intrinsics.i(animatedValue, "super.getAnimatedValue()");
        return animatedValue;
    }

    /* JADX INFO: renamed from: getCanceled$plugin_animation_publicRelease, reason: from getter */
    public final boolean getCanceled() {
        return this.canceled;
    }

    public final boolean getHasUserListeners$plugin_animation_publicRelease() {
        return !this.userUpdateListeners.isEmpty();
    }

    @Nullable
    public final String getOwner() {
        return this.owner;
    }

    /* JADX INFO: renamed from: getSkipped$plugin_animation_publicRelease, reason: from getter */
    public final boolean getSkipped() {
        return this.skipped;
    }

    @Nullable
    public final T getStartValue() {
        return this.startValue;
    }

    @NotNull
    public final T[] getTargetValues$plugin_animation_publicRelease() {
        return this.targets;
    }

    @NotNull
    public final T[] getTargets() {
        return this.targets;
    }

    @NotNull
    public abstract CameraAnimatorType getType();

    /* JADX INFO: renamed from: isInternal$plugin_animation_publicRelease, reason: from getter */
    public final boolean getIsInternal() {
        return this.isInternal;
    }

    @Override // android.animation.Animator
    public final void removeAllListeners() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>(this) { // from class: com.mapbox.maps.plugin.animation.animator.CameraAnimator.removeAllListeners.1
            final /* synthetic */ CameraAnimator<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1892invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1892invoke() {
                CameraAnimator.super.removeAllListeners();
                if (((CameraAnimator) this.this$0).internalListener != null) {
                    CameraAnimator<T> cameraAnimator = this.this$0;
                    CameraAnimator.super.addListener(((CameraAnimator) cameraAnimator).internalListener);
                }
                ((CameraAnimator) this.this$0).userListeners.clear();
            }
        });
    }

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>(this) { // from class: com.mapbox.maps.plugin.animation.animator.CameraAnimator.removeAllUpdateListeners.1
            final /* synthetic */ CameraAnimator<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1893invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1893invoke() {
                CameraAnimator.super.removeAllUpdateListeners();
                if (((CameraAnimator) this.this$0).internalUpdateListener != null) {
                    CameraAnimator<T> cameraAnimator = this.this$0;
                    CameraAnimator.super.addUpdateListener(((CameraAnimator) cameraAnimator).internalUpdateListener);
                }
                ((CameraAnimator) this.this$0).userUpdateListeners.clear();
            }
        });
    }

    public final void removeInternalListener$plugin_animation_publicRelease() {
        super.removeListener(this.internalListener);
        this.internalListener = null;
        this.registered = false;
    }

    public final void removeInternalUpdateListener$plugin_animation_publicRelease() {
        super.removeUpdateListener(this.internalUpdateListener);
        this.internalUpdateListener = null;
    }

    @Override // android.animation.Animator
    public final void removeListener(@Nullable final Animator.AnimatorListener listener) {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.animator.CameraAnimator.removeListener.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1894invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1894invoke() {
                if (!Intrinsics.e(listener, ((CameraAnimator) this).internalListener)) {
                    CameraAnimator.super.removeListener(listener);
                }
                if (((CameraAnimator) this).userListeners.contains(listener)) {
                    ((CameraAnimator) this).userListeners.remove(listener);
                }
            }
        });
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(@Nullable final ValueAnimator.AnimatorUpdateListener listener) {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.animator.CameraAnimator.removeUpdateListener.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1895invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1895invoke() {
                if (!Intrinsics.e(listener, ((CameraAnimator) this).internalUpdateListener)) {
                    CameraAnimator.super.removeUpdateListener(listener);
                }
                if (((CameraAnimator) this).userUpdateListeners.contains(listener)) {
                    ((CameraAnimator) this).userUpdateListeners.remove(listener);
                }
            }
        });
    }

    public final void setCanceled$plugin_animation_publicRelease(boolean z6) {
        this.canceled = z6;
    }

    @Override // android.animation.ValueAnimator
    public final void setEvaluator(@Nullable TypeEvaluator<?> value) {
        super.setEvaluator(value);
    }

    public final void setInternal$plugin_animation_publicRelease(boolean z6) {
        this.isInternal = z6;
    }

    @Override // android.animation.ValueAnimator
    public final void setObjectValues(@NotNull Object... values) {
        Intrinsics.j(values, "values");
        super.setObjectValues(Arrays.copyOf(values, values.length));
    }

    public final void setOwner$plugin_animation_publicRelease(@Nullable String str) {
        this.owner = str;
    }

    public final void setSkipped$plugin_animation_publicRelease(boolean z6) {
        this.skipped = z6;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void start() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>(this) { // from class: com.mapbox.maps.plugin.animation.animator.CameraAnimator.start.1
            final /* synthetic */ CameraAnimator<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1896invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1896invoke() {
                if (((CameraAnimator) this.this$0).registered) {
                    this.this$0.setCanceled$plugin_animation_publicRelease(false);
                    if (this.this$0.handleImmediateAnimationOnAPI23OrBelow()) {
                        return;
                    }
                    CameraAnimator.super.start();
                    return;
                }
                MapboxLogger.logW(CameraAnimator.TAG, "Animation " + this.this$0.getType() + " was not registered and will not run. Register it with registerAnimation() method.");
            }
        });
    }
}
