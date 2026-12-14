package com.mapbox.navigation.ui.voice.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.StyleRes;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.ui.resources.databinding.ExtendableButtonLayoutBinding;
import com.mapbox.navigation.ui.utils.internal.ExtendableButtonHelper;
import com.mapbox.navigation.ui.voice.R;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\u001a\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0007J\u0018\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0006\u0010\u001f\u001a\u00020\u0018J\u001a\u0010 \u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0007J\u0010\u0010!\u001a\u00020\u00132\b\b\u0001\u0010\"\u001a\u00020\tR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/mapbox/navigation/ui/voice/view/MapboxSoundButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/mapbox/navigation/ui/resources/databinding/ExtendableButtonLayoutBinding;", "helper", "Lcom/mapbox/navigation/ui/utils/internal/ExtendableButtonHelper;", "muteDrawable", "Landroid/graphics/drawable/Drawable;", "unmuteDrawable", "applyAttributes", "", "typedArray", "Landroid/content/res/TypedArray;", "initAttributes", "mute", "", "muteAndExtend", "duration", "", "text", "", "showTextWithAnimation", "unmute", "unmuteAndExtend", "updateStyle", TtmlNode.TAG_STYLE, "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxSoundButton extends ConstraintLayout {

    @NotNull
    private final ExtendableButtonLayoutBinding binding;

    @NotNull
    private final ExtendableButtonHelper helper;

    @Nullable
    private Drawable muteDrawable;

    @Nullable
    private Drawable unmuteDrawable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxSoundButton(@NotNull Context context) {
        super(context);
        Intrinsics.j(context, "context");
        ExtendableButtonLayoutBinding extendableButtonLayoutBindingInflate = ExtendableButtonLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(extendableButtonLayoutBindingInflate, "inflate(LayoutInflater.from(context), this)");
        this.binding = extendableButtonLayoutBindingInflate;
        AppCompatTextView appCompatTextView = extendableButtonLayoutBindingInflate.buttonText;
        Intrinsics.i(appCompatTextView, "binding.buttonText");
        this.helper = new ExtendableButtonHelper(appCompatTextView, getContext().getResources().getDimensionPixelSize(R.dimen.mapbox_button_size), getContext().getResources().getDimension(R.dimen.mapbox_soundButton_minExtendedWidth));
    }

    private final void applyAttributes(TypedArray typedArray) {
        this.muteDrawable = ContextCompat.getDrawable(getContext(), typedArray.getResourceId(R.styleable.MapboxSoundButton_soundButtonMuteDrawable, R.drawable.mapbox_ic_sound_off));
        this.unmuteDrawable = ContextCompat.getDrawable(getContext(), typedArray.getResourceId(R.styleable.MapboxSoundButton_soundButtonUnmuteDrawable, R.drawable.mapbox_ic_sound_on));
        Drawable drawable = typedArray.getDrawable(R.styleable.MapboxSoundButton_soundButtonBackground);
        if (drawable != null) {
            this.binding.buttonIcon.setBackground(drawable);
            this.binding.buttonText.setBackground(drawable);
        }
        ColorStateList colorStateList = typedArray.getColorStateList(R.styleable.MapboxSoundButton_soundButtonTextColor);
        if (colorStateList == null) {
            return;
        }
        this.binding.buttonText.setTextColor(colorStateList);
    }

    private final void initAttributes(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.MapboxSoundButton);
        Intrinsics.i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…pboxSoundButton\n        )");
        applyAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ boolean muteAndExtend$default(MapboxSoundButton mapboxSoundButton, long j7, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = mapboxSoundButton.getContext().getString(R.string.mapbox_muted);
            Intrinsics.i(str, "fun muteAndExtend(\n     …n(text, duration) }\n    }");
        }
        return mapboxSoundButton.muteAndExtend(j7, str);
    }

    private final void showTextWithAnimation(String text, long duration) {
        this.helper.removeDelayedAnimations();
        this.helper.showTextAndExtend(text, duration);
    }

    public static /* synthetic */ boolean unmuteAndExtend$default(MapboxSoundButton mapboxSoundButton, long j7, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = mapboxSoundButton.getContext().getString(R.string.mapbox_unmuted);
            Intrinsics.i(str, "fun unmuteAndExtend(\n   …n(text, duration) }\n    }");
        }
        return mapboxSoundButton.unmuteAndExtend(j7, str);
    }

    public final boolean mute() {
        this.binding.buttonIcon.setImageDrawable(this.muteDrawable);
        return true;
    }

    @JvmOverloads
    public final boolean muteAndExtend(long j7) {
        return muteAndExtend$default(this, j7, null, 2, null);
    }

    public final boolean unmute() {
        this.binding.buttonIcon.setImageDrawable(this.unmuteDrawable);
        return false;
    }

    @JvmOverloads
    public final boolean unmuteAndExtend(long j7) {
        return unmuteAndExtend$default(this, j7, null, 2, null);
    }

    public final void updateStyle(@StyleRes int style) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(style, R.styleable.MapboxSoundButton);
        Intrinsics.i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…pboxSoundButton\n        )");
        applyAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    @JvmOverloads
    public final boolean muteAndExtend(long duration, @NotNull String text) {
        Intrinsics.j(text, "text");
        boolean zMute = mute();
        showTextWithAnimation(text, duration);
        return zMute;
    }

    @JvmOverloads
    public final boolean unmuteAndExtend(long duration, @NotNull String text) {
        Intrinsics.j(text, "text");
        boolean zUnmute = unmute();
        showTextWithAnimation(text, duration);
        return zUnmute;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxSoundButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        ExtendableButtonLayoutBinding extendableButtonLayoutBindingInflate = ExtendableButtonLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(extendableButtonLayoutBindingInflate, "inflate(LayoutInflater.from(context), this)");
        this.binding = extendableButtonLayoutBindingInflate;
        AppCompatTextView appCompatTextView = extendableButtonLayoutBindingInflate.buttonText;
        Intrinsics.i(appCompatTextView, "binding.buttonText");
        this.helper = new ExtendableButtonHelper(appCompatTextView, getContext().getResources().getDimensionPixelSize(R.dimen.mapbox_button_size), getContext().getResources().getDimension(R.dimen.mapbox_soundButton_minExtendedWidth));
        initAttributes(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxSoundButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
        ExtendableButtonLayoutBinding extendableButtonLayoutBindingInflate = ExtendableButtonLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(extendableButtonLayoutBindingInflate, "inflate(LayoutInflater.from(context), this)");
        this.binding = extendableButtonLayoutBindingInflate;
        AppCompatTextView appCompatTextView = extendableButtonLayoutBindingInflate.buttonText;
        Intrinsics.i(appCompatTextView, "binding.buttonText");
        this.helper = new ExtendableButtonHelper(appCompatTextView, getContext().getResources().getDimensionPixelSize(R.dimen.mapbox_button_size), getContext().getResources().getDimension(R.dimen.mapbox_soundButton_minExtendedWidth));
        initAttributes(attributeSet);
    }
}
