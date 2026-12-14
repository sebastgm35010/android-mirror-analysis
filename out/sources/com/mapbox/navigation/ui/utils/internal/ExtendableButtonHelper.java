package com.mapbox.navigation.ui.utils.internal;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mapbox.navigation.ui.utils.internal.extensions.TextViewEx;
import com.mapbox.navigation.ui.utils.internal.extensions.ViewEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB>\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00050\f¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/ExtendableButtonHelper;", "", "buttonText", "Landroid/widget/TextView;", "shrunkWidth", "", "minExtendedWidth", "", "(Landroid/widget/TextView;IF)V", "measureShrunkWidth", "Lkotlin/Function0;", "measureExtendedWidth", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "text", "(Landroid/widget/TextView;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "<set-?>", "", "isAnimationRunning", "()Z", "mainHandler", "Landroid/os/Handler;", "getAnimator", "Landroid/animation/ValueAnimator;", TypedValues.TransitionType.S_FROM, TypedValues.TransitionType.S_TO, "removeDelayedAnimations", "", "showTextAndExtend", "duration", "", "libnavui-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ExtendableButtonHelper {

    @NotNull
    private final TextView buttonText;
    private boolean isAnimationRunning;

    @NotNull
    private final Handler mainHandler;

    @NotNull
    private final Function1<String, Integer> measureExtendedWidth;

    @NotNull
    private final Function0<Integer> measureShrunkWidth;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.utils.internal.ExtendableButtonHelper$showTextAndExtend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C08271 extends Lambda implements Function0<Unit> {
        final /* synthetic */ long $duration;
        final /* synthetic */ int $extendedWidth;
        final /* synthetic */ int $shrunkWidth;
        final /* synthetic */ String $text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08271(String str, long j7, int i7, int i8) {
            super(0);
            this.$text = str;
            this.$duration = j7;
            this.$extendedWidth = i7;
            this.$shrunkWidth = i8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m2273invoke$lambda0(final ExtendableButtonHelper this$0, int i7, int i8) {
            Intrinsics.j(this$0, "this$0");
            ViewEx.play(this$0.getAnimator(i7, i8), new Function0<Unit>() { // from class: com.mapbox.navigation.ui.utils.internal.ExtendableButtonHelper$showTextAndExtend$1$1$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2275invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2275invoke() {
                    this$0.buttonText.setText((CharSequence) null);
                }
            }, new Function0<Unit>() { // from class: com.mapbox.navigation.ui.utils.internal.ExtendableButtonHelper$showTextAndExtend$1$1$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2276invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2276invoke() {
                    this$0.buttonText.setVisibility(4);
                    this$0.isAnimationRunning = false;
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m2274invoke();
            return Unit.f48771a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m2274invoke() {
            ExtendableButtonHelper.this.buttonText.setText(this.$text);
            ExtendableButtonHelper.this.buttonText.setVisibility(0);
            Handler handler = ExtendableButtonHelper.this.mainHandler;
            final ExtendableButtonHelper extendableButtonHelper = ExtendableButtonHelper.this;
            final int i7 = this.$extendedWidth;
            final int i8 = this.$shrunkWidth;
            handler.postDelayed(new Runnable() { // from class: com.mapbox.navigation.ui.utils.internal.a
                @Override // java.lang.Runnable
                public final void run() {
                    ExtendableButtonHelper.C08271.m2273invoke$lambda0(extendableButtonHelper, i7, i8);
                }
            }, this.$duration);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExtendableButtonHelper(@NotNull TextView buttonText, @NotNull Function0<Integer> measureShrunkWidth, @NotNull Function1<? super String, Integer> measureExtendedWidth) {
        Intrinsics.j(buttonText, "buttonText");
        Intrinsics.j(measureShrunkWidth, "measureShrunkWidth");
        Intrinsics.j(measureExtendedWidth, "measureExtendedWidth");
        this.buttonText = buttonText;
        this.measureShrunkWidth = measureShrunkWidth;
        this.measureExtendedWidth = measureExtendedWidth;
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ValueAnimator getAnimator(int from, int to) {
        return ViewEx.slideWidth(this.buttonText, from, to, 300L);
    }

    /* JADX INFO: renamed from: isAnimationRunning, reason: from getter */
    public final boolean getIsAnimationRunning() {
        return this.isAnimationRunning;
    }

    public final void removeDelayedAnimations() {
        this.mainHandler.removeCallbacksAndMessages(null);
        this.isAnimationRunning = false;
    }

    public final void showTextAndExtend(@NotNull String text, long duration) {
        Intrinsics.j(text, "text");
        this.isAnimationRunning = true;
        int iIntValue = ((Number) this.measureShrunkWidth.invoke()).intValue();
        int iIntValue2 = ((Number) this.measureExtendedWidth.invoke(text)).intValue();
        ViewEx.play$default(getAnimator(iIntValue, iIntValue2), new C08271(text, duration, iIntValue2, iIntValue), null, 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExtendableButtonHelper(@NotNull final TextView buttonText, final int i7, final float f7) {
        this(buttonText, new Function0<Integer>() { // from class: com.mapbox.navigation.ui.utils.internal.ExtendableButtonHelper.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(i7);
            }
        }, new Function1<String, Integer>() { // from class: com.mapbox.navigation.ui.utils.internal.ExtendableButtonHelper.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Integer invoke(@NotNull String text) {
                Intrinsics.j(text, "text");
                return Integer.valueOf((int) d.e(TextViewEx.measureTextWidth(buttonText, text) + i7, f7));
            }
        });
        Intrinsics.j(buttonText, "buttonText");
    }
}
