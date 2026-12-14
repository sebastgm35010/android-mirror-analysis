package com.mapbox.navigation.ui.base.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.navigation.ui.base.R;
import com.mapbox.navigation.ui.base.databinding.MapboxExtendableButtonLayoutBinding;
import com.mapbox.navigation.ui.utils.internal.ExtendableButtonHelper;
import com.mapbox.navigation.ui.utils.internal.extensions.TextViewEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u000e\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006%"}, d2 = {"Lcom/mapbox/navigation/ui/base/view/MapboxExtendableButton;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "binding", "Lcom/mapbox/navigation/ui/base/databinding/MapboxExtendableButtonLayoutBinding;", "containerView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getContainerView", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "helper", "Lcom/mapbox/navigation/ui/utils/internal/ExtendableButtonHelper;", "iconImage", "Landroidx/appcompat/widget/AppCompatImageView;", "getIconImage", "()Landroidx/appcompat/widget/AppCompatImageView;", "textView", "Landroidx/appcompat/widget/AppCompatTextView;", "getTextView", "()Landroidx/appcompat/widget/AppCompatTextView;", "applyAttributes", "", "typedArray", "Landroid/content/res/TypedArray;", "setState", "state", "Lcom/mapbox/navigation/ui/base/view/MapboxExtendableButton$State;", "State", "libnavui-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxExtendableButton extends FrameLayout {

    @NotNull
    private final MapboxExtendableButtonLayoutBinding binding;

    @NotNull
    private final ConstraintLayout containerView;

    @NotNull
    private final ExtendableButtonHelper helper;

    @NotNull
    private final AppCompatImageView iconImage;

    @NotNull
    private final AppCompatTextView textView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxExtendableButton(@NotNull Context context) {
        this(context, null);
        Intrinsics.j(context, "context");
    }

    private final void applyAttributes(TypedArray typedArray) {
        getIconImage().setImageResource(typedArray.getResourceId(R.styleable.MapboxExtendableButton_extendableButtonIcon, 0));
        ColorStateList colorStateList = typedArray.getColorStateList(R.styleable.MapboxExtendableButton_extendableButtonIconTint);
        if (colorStateList != null) {
            getIconImage().setImageTintList(colorStateList);
        }
        setBackground(ContextCompat.getDrawable(getContext(), typedArray.getResourceId(R.styleable.MapboxExtendableButton_extendableButtonBackground, R.drawable.mapbox_bg_button)));
        getTextView().setTextAppearance(getContext(), typedArray.getResourceId(R.styleable.MapboxExtendableButton_extendableButtonTextAppearance, R.style.MapboxExtendableButtonTextAppearance));
    }

    @NotNull
    public final ConstraintLayout getContainerView() {
        return this.containerView;
    }

    @NotNull
    public final AppCompatImageView getIconImage() {
        return this.iconImage;
    }

    @NotNull
    public final AppCompatTextView getTextView() {
        return this.textView;
    }

    public final void setState(@NotNull State state) {
        String text;
        Intrinsics.j(state, "state");
        this.iconImage.setImageResource(state.getIcon());
        if (0 >= state.getDuration() || (text = state.getText()) == null || text.length() == 0 || this.helper.getIsAnimationRunning()) {
            return;
        }
        this.helper.showTextAndExtend(state.getText(), state.getDuration());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxExtendableButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxExtendableButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, R.style.MapboxStyleExtendableButton);
        Intrinsics.j(context, "context");
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/ui/base/view/MapboxExtendableButton$State;", "", BannerComponents.ICON, "", "text", "", "duration", "", "(ILjava/lang/String;J)V", "getDuration", "()J", "getIcon", "()I", "getText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libnavui-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class State {
        private final long duration;
        private final int icon;

        @Nullable
        private final String text;

        public State(@DrawableRes int i7, @Nullable String str, long j7) {
            this.icon = i7;
            this.text = str;
            this.duration = j7;
        }

        public static /* synthetic */ State copy$default(State state, int i7, String str, long j7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i7 = state.icon;
            }
            if ((i8 & 2) != 0) {
                str = state.text;
            }
            if ((i8 & 4) != 0) {
                j7 = state.duration;
            }
            return state.copy(i7, str, j7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @NotNull
        public final State copy(@DrawableRes int icon, @Nullable String text, long duration) {
            return new State(icon, text, duration);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.icon == state.icon && Intrinsics.e(this.text, state.text) && this.duration == state.duration;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final int getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.icon) * 31;
            String str = this.text;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.duration);
        }

        @NotNull
        public String toString() {
            return "State(icon=" + this.icon + ", text=" + ((Object) this.text) + ", duration=" + this.duration + ')';
        }

        public /* synthetic */ State(int i7, String str, long j7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
            this(i7, (i8 & 2) != 0 ? null : str, (i8 & 4) != 0 ? 0L : j7);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxExtendableButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        Intrinsics.j(context, "context");
        MapboxExtendableButtonLayoutBinding mapboxExtendableButtonLayoutBindingInflate = MapboxExtendableButtonLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(mapboxExtendableButtonLayoutBindingInflate, "inflate(\n            Lay…           this\n        )");
        this.binding = mapboxExtendableButtonLayoutBindingInflate;
        AppCompatTextView appCompatTextView = mapboxExtendableButtonLayoutBindingInflate.buttonText;
        Intrinsics.i(appCompatTextView, "binding.buttonText");
        this.helper = new ExtendableButtonHelper(appCompatTextView, new Function0<Integer>() { // from class: com.mapbox.navigation.ui.base.view.MapboxExtendableButton$helper$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(this.this$0.binding.iconImage.getLeft());
            }
        }, new Function1<String, Integer>() { // from class: com.mapbox.navigation.ui.base.view.MapboxExtendableButton$helper$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Integer invoke(@NotNull String text) {
                Intrinsics.j(text, "text");
                AppCompatTextView appCompatTextView2 = this.this$0.binding.buttonText;
                Intrinsics.i(appCompatTextView2, "binding.buttonText");
                return Integer.valueOf(((int) TextViewEx.measureTextWidth(appCompatTextView2, text)) + this.this$0.binding.iconImage.getLeft());
            }
        });
        ConstraintLayout constraintLayout = mapboxExtendableButtonLayoutBindingInflate.container;
        Intrinsics.i(constraintLayout, "binding.container");
        this.containerView = constraintLayout;
        AppCompatImageView appCompatImageView = mapboxExtendableButtonLayoutBindingInflate.iconImage;
        Intrinsics.i(appCompatImageView, "binding.iconImage");
        this.iconImage = appCompatImageView;
        AppCompatTextView appCompatTextView2 = mapboxExtendableButtonLayoutBindingInflate.buttonText;
        Intrinsics.i(appCompatTextView2, "binding.buttonText");
        this.textView = appCompatTextView2;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MapboxExtendableButton, i7, i8);
        try {
            Intrinsics.i(typedArrayObtainStyledAttributes, "this");
            applyAttributes(typedArrayObtainStyledAttributes);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
