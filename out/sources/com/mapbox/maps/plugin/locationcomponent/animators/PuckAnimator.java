package com.mapbox.maps.plugin.locationcomponent.animators;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.animation.LinearInterpolator;
import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer;
import com.mapbox.maps.threading.AnimationThreadController;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\b!\u0018\u0000 ;*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001;B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010!\u001a\u00020\u00142\b\u0010\"\u001a\u0004\u0018\u00010#J<\u0010$\u001a\u00020\u00142\u0012\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000&\"\u00028\u00002\u001b\b\u0002\u0010'\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0002\b(¢\u0006\u0002\u0010)J\u0006\u0010*\u001a\u00020\u0014J\u0006\u0010+\u001a\u00020\u0002J\u0014\u0010,\u001a\u00020\u00142\f\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004J\u000e\u0010.\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\rJ#\u00100\u001a\u00020\u00142\u0016\u00101\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u0001020&\"\u0004\u0018\u000102¢\u0006\u0002\u00103J\u001a\u00104\u001a\u00020\u00142\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00140\u0013J\u001d\u00105\u001a\u00020\u00142\u0006\u00106\u001a\u0002072\u0006\u0010-\u001a\u00028\u0000H&¢\u0006\u0002\u00108J\u001f\u00109\u001a\u00020\u00142\u0017\u0010:\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0002\b(R\u001a\u0010\u0006\u001a\u00020\u0007X\u0090\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R2\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u00020\u00028\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006<"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckAnimator;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/animation/ValueAnimator;", "evaluator", "Landroid/animation/TypeEvaluator;", "(Landroid/animation/TypeEvaluator;)V", "enabled", "", "getEnabled$plugin_locationcomponent_publicRelease", "()Z", "setEnabled$plugin_locationcomponent_publicRelease", "(Z)V", "locationRenderer", "Lcom/mapbox/maps/plugin/locationcomponent/LocationLayerRenderer;", "getLocationRenderer", "()Lcom/mapbox/maps/plugin/locationcomponent/LocationLayerRenderer;", "setLocationRenderer", "(Lcom/mapbox/maps/plugin/locationcomponent/LocationLayerRenderer;)V", "updateListener", "Lkotlin/Function1;", "", "getUpdateListener$plugin_locationcomponent_publicRelease$annotations", "()V", "getUpdateListener$plugin_locationcomponent_publicRelease", "()Lkotlin/jvm/functions/Function1;", "setUpdateListener$plugin_locationcomponent_publicRelease", "(Lkotlin/jvm/functions/Function1;)V", "userConfiguredAnimator", "getUserConfiguredAnimator$plugin_locationcomponent_publicRelease$annotations", "getUserConfiguredAnimator$plugin_locationcomponent_publicRelease", "()Landroid/animation/ValueAnimator;", "setUserConfiguredAnimator$plugin_locationcomponent_publicRelease", "(Landroid/animation/ValueAnimator;)V", "addUpdateListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "animate", "targets", "", "options", "Lkotlin/ExtensionFunctionType;", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "cancelRunning", "clone", "setEvaluator", EasyDriveProp.VALUE, "setLocationLayerRenderer", "renderer", "setObjectValues", "values", "", "([Ljava/lang/Object;)V", "setUpdateListener", "updateLayer", "fraction", "", "(FLjava/lang/Object;)V", "updateOptions", V6FeatureType.BLOCK, "Companion", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"Recycle"})
public abstract class PuckAnimator<T> extends ValueAnimator {

    @NotNull
    private static final LinearInterpolator DEFAULT_INTERPOLATOR = new LinearInterpolator();
    private boolean enabled;

    @Nullable
    private LocationLayerRenderer locationRenderer;

    @Nullable
    private Function1<? super T, Unit> updateListener;

    @NotNull
    private ValueAnimator userConfiguredAnimator;

    public PuckAnimator(@NotNull TypeEvaluator<T> evaluator) {
        Intrinsics.j(evaluator, "evaluator");
        setObjectValues(new Object[0]);
        setEvaluator(evaluator);
        addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mapbox.maps.plugin.locationcomponent.animators.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PuckAnimator.m1928_init_$lambda0(this.f45121b, valueAnimator);
            }
        });
        setDuration(1000L);
        setInterpolator(DEFAULT_INTERPOLATOR);
        this.userConfiguredAnimator = clone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m1928_init_$lambda0(final PuckAnimator this$0, final ValueAnimator valueAnimator) {
        Intrinsics.j(this$0, "this$0");
        AnimationThreadController.INSTANCE.postOnMainThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.locationcomponent.animators.PuckAnimator$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1929invoke();
                return Unit.f48771a;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1929invoke() {
                Object animatedValue = valueAnimator.getAnimatedValue();
                this$0.updateLayer(valueAnimator.getAnimatedFraction(), animatedValue);
                Function1 updateListener$plugin_locationcomponent_publicRelease = this$0.getUpdateListener$plugin_locationcomponent_publicRelease();
                if (updateListener$plugin_locationcomponent_publicRelease == null) {
                    return;
                }
                updateListener$plugin_locationcomponent_publicRelease.invoke(animatedValue);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void animate$default(PuckAnimator puckAnimator, Object[] objArr, Function1 function1, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animate");
        }
        if ((i7 & 2) != 0) {
            function1 = null;
        }
        puckAnimator.animate(objArr, function1);
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getUpdateListener$plugin_locationcomponent_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getUserConfiguredAnimator$plugin_locationcomponent_publicRelease$annotations() {
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(@Nullable ValueAnimator.AnimatorUpdateListener listener) {
        super.addUpdateListener(listener);
    }

    public final void animate(@NotNull T[] targets, @Nullable Function1<? super ValueAnimator, Unit> options) {
        Intrinsics.j(targets, "targets");
        cancelRunning();
        if (options == null) {
            setObjectValues(Arrays.copyOf(targets, targets.length));
            AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>(this) { // from class: com.mapbox.maps.plugin.locationcomponent.animators.PuckAnimator.animate.1
                final /* synthetic */ PuckAnimator<T> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1930invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1930invoke() {
                    this.this$0.start();
                }
            });
        } else {
            options.invoke(this.userConfiguredAnimator);
            this.userConfiguredAnimator.setObjectValues(Arrays.copyOf(targets, targets.length));
            AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>(this) { // from class: com.mapbox.maps.plugin.locationcomponent.animators.PuckAnimator.animate.2
                final /* synthetic */ PuckAnimator<T> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1931invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1931invoke() {
                    this.this$0.getUserConfiguredAnimator().start();
                }
            });
        }
    }

    public final void cancelRunning() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>(this) { // from class: com.mapbox.maps.plugin.locationcomponent.animators.PuckAnimator.cancelRunning.1
            final /* synthetic */ PuckAnimator<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1932invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1932invoke() {
                if (this.this$0.isRunning()) {
                    this.this$0.cancel();
                }
                if (this.this$0.getUserConfiguredAnimator().isRunning()) {
                    this.this$0.getUserConfiguredAnimator().cancel();
                }
            }
        });
    }

    /* JADX INFO: renamed from: getEnabled$plugin_locationcomponent_publicRelease, reason: from getter */
    public boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    protected final LocationLayerRenderer getLocationRenderer() {
        return this.locationRenderer;
    }

    @Nullable
    public final Function1<T, Unit> getUpdateListener$plugin_locationcomponent_publicRelease() {
        return this.updateListener;
    }

    @NotNull
    /* JADX INFO: renamed from: getUserConfiguredAnimator$plugin_locationcomponent_publicRelease, reason: from getter */
    public final ValueAnimator getUserConfiguredAnimator() {
        return this.userConfiguredAnimator;
    }

    public void setEnabled$plugin_locationcomponent_publicRelease(boolean z6) {
        this.enabled = z6;
    }

    @Override // android.animation.ValueAnimator
    public final void setEvaluator(@Nullable TypeEvaluator<?> value) {
        super.setEvaluator(value);
    }

    public final void setLocationLayerRenderer(@NotNull LocationLayerRenderer renderer) {
        Intrinsics.j(renderer, "renderer");
        this.locationRenderer = renderer;
    }

    protected final void setLocationRenderer(@Nullable LocationLayerRenderer locationLayerRenderer) {
        this.locationRenderer = locationLayerRenderer;
    }

    @Override // android.animation.ValueAnimator
    public final void setObjectValues(@NotNull Object... values) {
        Intrinsics.j(values, "values");
        super.setObjectValues(Arrays.copyOf(values, values.length));
    }

    public final void setUpdateListener(@NotNull Function1<? super T, Unit> updateListener) {
        Intrinsics.j(updateListener, "updateListener");
        if (Intrinsics.e(this.updateListener, updateListener)) {
            return;
        }
        this.updateListener = updateListener;
    }

    public final void setUpdateListener$plugin_locationcomponent_publicRelease(@Nullable Function1<? super T, Unit> function1) {
        this.updateListener = function1;
    }

    public final void setUserConfiguredAnimator$plugin_locationcomponent_publicRelease(@NotNull ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "<set-?>");
        this.userConfiguredAnimator = valueAnimator;
    }

    public abstract void updateLayer(float fraction, T value);

    public final void updateOptions(@NotNull final Function1<? super ValueAnimator, Unit> block) {
        Intrinsics.j(block, "block");
        if (isRunning()) {
            addListener(new AnimatorListenerAdapter() { // from class: com.mapbox.maps.plugin.locationcomponent.animators.PuckAnimator.updateOptions.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(@NotNull Animator animation, boolean isReverse) {
                    Intrinsics.j(animation, "animation");
                    super.onAnimationEnd(animation, isReverse);
                    block.invoke(this);
                    this.removeListener(this);
                }
            });
        } else {
            block.invoke(this);
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @NotNull
    public final ValueAnimator clone() {
        ValueAnimator valueAnimatorClone = super.clone();
        Intrinsics.i(valueAnimatorClone, "super.clone()");
        return valueAnimatorClone;
    }
}
