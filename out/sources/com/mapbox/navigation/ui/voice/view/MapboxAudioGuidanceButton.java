package com.mapbox.navigation.ui.voice.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.StyleRes;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.ui.utils.internal.ExtendableButtonHelper;
import com.mapbox.navigation.ui.utils.internal.extensions.TextViewEx;
import com.mapbox.navigation.ui.voice.R;
import com.mapbox.navigation.ui.voice.databinding.MapboxAudioGuidanceButtonLayoutBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 :2\u00020\u0001:\u0001:B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0002J\b\u00102\u001a\u00020/H\u0007J\u0012\u00103\u001a\u00020/2\b\b\u0002\u00104\u001a\u000205H\u0007J\b\u00106\u001a\u00020/H\u0007J\u0012\u00107\u001a\u00020/2\b\b\u0002\u00104\u001a\u000205H\u0007J\u0010\u00108\u001a\u00020/2\b\b\u0001\u00109\u001a\u00020\tR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001b\"\u0004\b*\u0010\u001dR\u001c\u0010+\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010!\"\u0004\b-\u0010#¨\u0006;"}, d2 = {"Lcom/mapbox/navigation/ui/voice/view/MapboxAudioGuidanceButton;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "binding", "Lcom/mapbox/navigation/ui/voice/databinding/MapboxAudioGuidanceButtonLayoutBinding;", "containerView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getContainerView", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "helper", "Lcom/mapbox/navigation/ui/utils/internal/ExtendableButtonHelper;", "iconImage", "Landroidx/appcompat/widget/AppCompatImageView;", "getIconImage", "()Landroidx/appcompat/widget/AppCompatImageView;", "muteIconResId", "getMuteIconResId", "()I", "setMuteIconResId", "(I)V", "muteText", "", "getMuteText", "()Ljava/lang/String;", "setMuteText", "(Ljava/lang/String;)V", "textView", "Landroidx/appcompat/widget/AppCompatTextView;", "getTextView", "()Landroidx/appcompat/widget/AppCompatTextView;", "unmuteIconResId", "getUnmuteIconResId", "setUnmuteIconResId", "unmuteText", "getUnmuteText", "setUnmuteText", "applyAttributes", "", "typedArray", "Landroid/content/res/TypedArray;", "mute", "muteAndExtend", "duration", "", "unmute", "unmuteAndExtend", "updateStyle", TtmlNode.TAG_STYLE, "Companion", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxAudioGuidanceButton extends FrameLayout {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final long EXTEND_DURATION = 2000;

    @NotNull
    private final MapboxAudioGuidanceButtonLayoutBinding binding;

    @NotNull
    private final ConstraintLayout containerView;

    @NotNull
    private final ExtendableButtonHelper helper;

    @NotNull
    private final AppCompatImageView iconImage;

    @DrawableRes
    private int muteIconResId;

    @Nullable
    private String muteText;

    @NotNull
    private final AppCompatTextView textView;

    @DrawableRes
    private int unmuteIconResId;

    @Nullable
    private String unmuteText;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/ui/voice/view/MapboxAudioGuidanceButton$Companion;", "", "()V", "EXTEND_DURATION", "", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxAudioGuidanceButton(@NotNull Context context) {
        this(context, null);
        Intrinsics.j(context, "context");
    }

    private final void applyAttributes(TypedArray typedArray) {
        this.muteIconResId = typedArray.getResourceId(R.styleable.MapboxAudioGuidanceButton_audioGuidanceButtonMuteIcon, R.drawable.mapbox_ic_sound_off);
        this.unmuteIconResId = typedArray.getResourceId(R.styleable.MapboxAudioGuidanceButton_audioGuidanceButtonUnmuteIcon, R.drawable.mapbox_ic_sound_on);
        ColorStateList colorStateList = typedArray.getColorStateList(R.styleable.MapboxAudioGuidanceButton_audioGuidanceButtonIconTint);
        if (colorStateList != null) {
            getIconImage().setImageTintList(colorStateList);
        }
        setBackground(ContextCompat.getDrawable(getContext(), typedArray.getResourceId(R.styleable.MapboxAudioGuidanceButton_audioGuidanceButtonBackground, R.drawable.mapbox_bg_button)));
        getTextView().setTextAppearance(getContext(), typedArray.getResourceId(R.styleable.MapboxAudioGuidanceButton_audioGuidanceButtonTextAppearance, R.style.MapboxAudioGuidanceButtonTextAppearance));
        this.muteText = typedArray.getString(R.styleable.MapboxAudioGuidanceButton_audioGuidanceButtonMuteText);
        this.unmuteText = typedArray.getString(R.styleable.MapboxAudioGuidanceButton_audioGuidanceButtonUnmuteText);
    }

    public static /* synthetic */ void muteAndExtend$default(MapboxAudioGuidanceButton mapboxAudioGuidanceButton, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 2000;
        }
        mapboxAudioGuidanceButton.muteAndExtend(j7);
    }

    public static /* synthetic */ void unmuteAndExtend$default(MapboxAudioGuidanceButton mapboxAudioGuidanceButton, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 2000;
        }
        mapboxAudioGuidanceButton.unmuteAndExtend(j7);
    }

    @NotNull
    public final ConstraintLayout getContainerView() {
        return this.containerView;
    }

    @NotNull
    public final AppCompatImageView getIconImage() {
        return this.iconImage;
    }

    public final int getMuteIconResId() {
        return this.muteIconResId;
    }

    @Nullable
    public final String getMuteText() {
        return this.muteText;
    }

    @NotNull
    public final AppCompatTextView getTextView() {
        return this.textView;
    }

    public final int getUnmuteIconResId() {
        return this.unmuteIconResId;
    }

    @Nullable
    public final String getUnmuteText() {
        return this.unmuteText;
    }

    @UiThread
    public final void mute() {
        this.iconImage.setImageResource(this.muteIconResId);
    }

    @JvmOverloads
    @UiThread
    public final void muteAndExtend() {
        muteAndExtend$default(this, 0L, 1, null);
    }

    public final void setMuteIconResId(int i7) {
        this.muteIconResId = i7;
    }

    public final void setMuteText(@Nullable String str) {
        this.muteText = str;
    }

    public final void setUnmuteIconResId(int i7) {
        this.unmuteIconResId = i7;
    }

    public final void setUnmuteText(@Nullable String str) {
        this.unmuteText = str;
    }

    @UiThread
    public final void unmute() {
        this.iconImage.setImageResource(this.unmuteIconResId);
    }

    @JvmOverloads
    @UiThread
    public final void unmuteAndExtend() {
        unmuteAndExtend$default(this, 0L, 1, null);
    }

    public final void updateStyle(@StyleRes int style) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(style, R.styleable.MapboxAudioGuidanceButton);
        try {
            Intrinsics.i(typedArrayObtainStyledAttributes, "this");
            applyAttributes(typedArrayObtainStyledAttributes);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxAudioGuidanceButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.j(context, "context");
    }

    @JvmOverloads
    @UiThread
    public final void muteAndExtend(long duration) {
        this.iconImage.setImageResource(this.muteIconResId);
        if (this.muteText == null || this.helper.getIsAnimationRunning()) {
            return;
        }
        ExtendableButtonHelper extendableButtonHelper = this.helper;
        String str = this.muteText;
        Intrinsics.g(str);
        extendableButtonHelper.showTextAndExtend(str, duration);
    }

    @JvmOverloads
    @UiThread
    public final void unmuteAndExtend(long duration) {
        this.iconImage.setImageResource(this.unmuteIconResId);
        if (this.unmuteText == null || this.helper.getIsAnimationRunning()) {
            return;
        }
        ExtendableButtonHelper extendableButtonHelper = this.helper;
        String str = this.unmuteText;
        Intrinsics.g(str);
        extendableButtonHelper.showTextAndExtend(str, duration);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxAudioGuidanceButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, R.style.MapboxStyleAudioGuidanceButton);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxAudioGuidanceButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        Intrinsics.j(context, "context");
        MapboxAudioGuidanceButtonLayoutBinding mapboxAudioGuidanceButtonLayoutBindingInflate = MapboxAudioGuidanceButtonLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(mapboxAudioGuidanceButtonLayoutBindingInflate, "inflate(LayoutInflater.from(context), this)");
        this.binding = mapboxAudioGuidanceButtonLayoutBindingInflate;
        AppCompatTextView appCompatTextView = mapboxAudioGuidanceButtonLayoutBindingInflate.buttonText;
        Intrinsics.i(appCompatTextView, "binding.buttonText");
        this.helper = new ExtendableButtonHelper(appCompatTextView, new Function0<Integer>() { // from class: com.mapbox.navigation.ui.voice.view.MapboxAudioGuidanceButton$helper$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(this.this$0.binding.iconImage.getLeft());
            }
        }, new Function1<String, Integer>() { // from class: com.mapbox.navigation.ui.voice.view.MapboxAudioGuidanceButton$helper$2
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
        ConstraintLayout constraintLayout = mapboxAudioGuidanceButtonLayoutBindingInflate.container;
        Intrinsics.i(constraintLayout, "binding.container");
        this.containerView = constraintLayout;
        AppCompatImageView appCompatImageView = mapboxAudioGuidanceButtonLayoutBindingInflate.iconImage;
        Intrinsics.i(appCompatImageView, "binding.iconImage");
        this.iconImage = appCompatImageView;
        AppCompatTextView appCompatTextView2 = mapboxAudioGuidanceButtonLayoutBindingInflate.buttonText;
        Intrinsics.i(appCompatTextView2, "binding.buttonText");
        this.textView = appCompatTextView2;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MapboxAudioGuidanceButton, i7, i8);
        try {
            Intrinsics.i(typedArrayObtainStyledAttributes, "this");
            applyAttributes(typedArrayObtainStyledAttributes);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
