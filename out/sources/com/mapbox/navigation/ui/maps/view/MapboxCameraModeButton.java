package com.mapbox.navigation.ui.maps.view;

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
import com.mapbox.navigation.ui.maps.R;
import com.mapbox.navigation.ui.maps.camera.state.NavigationCameraState;
import com.mapbox.navigation.ui.maps.databinding.MapboxCameraModeButtonLayoutBinding;
import com.mapbox.navigation.ui.utils.internal.ExtendableButtonHelper;
import com.mapbox.navigation.ui.utils.internal.extensions.TextViewEx;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001>B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0002J\u0012\u00102\u001a\u0004\u0018\u00010\u00192\u0006\u00103\u001a\u000204H\u0002J\u0010\u00105\u001a\u0002062\u0006\u00103\u001a\u000204H\u0002J\u000e\u00107\u001a\u00020/2\u0006\u00103\u001a\u000204J\u001a\u00108\u001a\u00020/2\u0006\u00103\u001a\u0002042\b\b\u0002\u00109\u001a\u00020:H\u0007J\u0010\u0010;\u001a\u00020/2\u0006\u00103\u001a\u000204H\u0002J\u0010\u0010<\u001a\u00020/2\b\b\u0001\u0010=\u001a\u00020\tR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R\u001c\u0010'\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001dR\u0011\u0010*\u001a\u00020+¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u0006?"}, d2 = {"Lcom/mapbox/navigation/ui/maps/view/MapboxCameraModeButton;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "binding", "Lcom/mapbox/navigation/ui/maps/databinding/MapboxCameraModeButtonLayoutBinding;", "containerView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getContainerView", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "followingIconResId", "getFollowingIconResId", "()I", "setFollowingIconResId", "(I)V", "followingText", "", "getFollowingText", "()Ljava/lang/String;", "setFollowingText", "(Ljava/lang/String;)V", "helper", "Lcom/mapbox/navigation/ui/utils/internal/ExtendableButtonHelper;", "iconImage", "Landroidx/appcompat/widget/AppCompatImageView;", "getIconImage", "()Landroidx/appcompat/widget/AppCompatImageView;", "overviewIconResId", "getOverviewIconResId", "setOverviewIconResId", "overviewText", "getOverviewText", "setOverviewText", "textView", "Landroidx/appcompat/widget/AppCompatTextView;", "getTextView", "()Landroidx/appcompat/widget/AppCompatTextView;", "applyAttributes", "", "typedArray", "Landroid/content/res/TypedArray;", "getText", "state", "Lcom/mapbox/navigation/ui/maps/camera/state/NavigationCameraState;", "isInFollowMode", "", "setState", "setStateAndExtend", "duration", "", "updateIconDrawable", "updateStyle", TtmlNode.TAG_STYLE, "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxCameraModeButton extends FrameLayout {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final long EXTEND_DURATION = 2000;

    @NotNull
    private final MapboxCameraModeButtonLayoutBinding binding;

    @NotNull
    private final ConstraintLayout containerView;

    @DrawableRes
    private int followingIconResId;

    @Nullable
    private String followingText;

    @NotNull
    private final ExtendableButtonHelper helper;

    @NotNull
    private final AppCompatImageView iconImage;

    @DrawableRes
    private int overviewIconResId;

    @Nullable
    private String overviewText;

    @NotNull
    private final AppCompatTextView textView;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/ui/maps/view/MapboxCameraModeButton$Companion;", "", "()V", "EXTEND_DURATION", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxCameraModeButton(@NotNull Context context) {
        this(context, null);
        Intrinsics.j(context, "context");
    }

    private final void applyAttributes(TypedArray typedArray) {
        this.followingIconResId = typedArray.getResourceId(R.styleable.MapboxCameraModeButton_cameraModeButtonFollowIcon, R.drawable.mapbox_ic_camera_follow);
        this.overviewIconResId = typedArray.getResourceId(R.styleable.MapboxCameraModeButton_cameraModeButtonOverviewIcon, R.drawable.mapbox_ic_camera_overview);
        ColorStateList colorStateList = typedArray.getColorStateList(R.styleable.MapboxCameraModeButton_cameraModeButtonIconTint);
        if (colorStateList != null) {
            getIconImage().setImageTintList(colorStateList);
        }
        setBackground(ContextCompat.getDrawable(getContext(), typedArray.getResourceId(R.styleable.MapboxCameraModeButton_cameraModeButtonBackground, R.drawable.mapbox_bg_button)));
        getTextView().setTextAppearance(getContext(), typedArray.getResourceId(R.styleable.MapboxCameraModeButton_cameraModeButtonTextAppearance, R.style.MapboxCameraModeButtonTextAppearance));
        this.followingText = typedArray.getString(R.styleable.MapboxCameraModeButton_cameraModeButtonFollowText);
        this.overviewText = typedArray.getString(R.styleable.MapboxCameraModeButton_cameraModeButtonOverviewText);
    }

    private final String getText(NavigationCameraState state) {
        return isInFollowMode(state) ? this.overviewText : this.followingText;
    }

    private final boolean isInFollowMode(NavigationCameraState state) {
        return state == NavigationCameraState.TRANSITION_TO_FOLLOWING || state == NavigationCameraState.FOLLOWING;
    }

    public static /* synthetic */ void setStateAndExtend$default(MapboxCameraModeButton mapboxCameraModeButton, NavigationCameraState navigationCameraState, long j7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j7 = 2000;
        }
        mapboxCameraModeButton.setStateAndExtend(navigationCameraState, j7);
    }

    private final void updateIconDrawable(NavigationCameraState state) {
        if (isInFollowMode(state)) {
            this.iconImage.setImageResource(this.overviewIconResId);
        } else {
            this.iconImage.setImageResource(this.followingIconResId);
        }
    }

    @NotNull
    public final ConstraintLayout getContainerView() {
        return this.containerView;
    }

    public final int getFollowingIconResId() {
        return this.followingIconResId;
    }

    @Nullable
    public final String getFollowingText() {
        return this.followingText;
    }

    @NotNull
    public final AppCompatImageView getIconImage() {
        return this.iconImage;
    }

    public final int getOverviewIconResId() {
        return this.overviewIconResId;
    }

    @Nullable
    public final String getOverviewText() {
        return this.overviewText;
    }

    @NotNull
    public final AppCompatTextView getTextView() {
        return this.textView;
    }

    public final void setFollowingIconResId(int i7) {
        this.followingIconResId = i7;
    }

    public final void setFollowingText(@Nullable String str) {
        this.followingText = str;
    }

    public final void setOverviewIconResId(int i7) {
        this.overviewIconResId = i7;
    }

    public final void setOverviewText(@Nullable String str) {
        this.overviewText = str;
    }

    public final void setState(@NotNull NavigationCameraState state) {
        Intrinsics.j(state, "state");
        updateIconDrawable(state);
    }

    @JvmOverloads
    public final void setStateAndExtend(@NotNull NavigationCameraState state) {
        Intrinsics.j(state, "state");
        setStateAndExtend$default(this, state, 0L, 2, null);
    }

    public final void updateStyle(@StyleRes int style) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(style, R.styleable.MapboxCameraModeButton);
        try {
            Intrinsics.i(typedArrayObtainStyledAttributes, "this");
            applyAttributes(typedArrayObtainStyledAttributes);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxCameraModeButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.j(context, "context");
    }

    @JvmOverloads
    public final void setStateAndExtend(@NotNull NavigationCameraState state, long duration) {
        Intrinsics.j(state, "state");
        updateIconDrawable(state);
        String text = getText(state);
        if (text == null || this.helper.getIsAnimationRunning()) {
            return;
        }
        this.helper.showTextAndExtend(text, duration);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxCameraModeButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, R.style.MapboxStyleCameraModeButton);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxCameraModeButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        Intrinsics.j(context, "context");
        MapboxCameraModeButtonLayoutBinding mapboxCameraModeButtonLayoutBindingInflate = MapboxCameraModeButtonLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(mapboxCameraModeButtonLayoutBindingInflate, "inflate(LayoutInflater.from(context), this)");
        this.binding = mapboxCameraModeButtonLayoutBindingInflate;
        AppCompatTextView appCompatTextView = mapboxCameraModeButtonLayoutBindingInflate.buttonText;
        Intrinsics.i(appCompatTextView, "binding.buttonText");
        this.helper = new ExtendableButtonHelper(appCompatTextView, new Function0<Integer>() { // from class: com.mapbox.navigation.ui.maps.view.MapboxCameraModeButton$helper$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(this.this$0.binding.iconImage.getLeft());
            }
        }, new Function1<String, Integer>() { // from class: com.mapbox.navigation.ui.maps.view.MapboxCameraModeButton$helper$2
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
        ConstraintLayout constraintLayout = mapboxCameraModeButtonLayoutBindingInflate.container;
        Intrinsics.i(constraintLayout, "binding.container");
        this.containerView = constraintLayout;
        AppCompatImageView appCompatImageView = mapboxCameraModeButtonLayoutBindingInflate.iconImage;
        Intrinsics.i(appCompatImageView, "binding.iconImage");
        this.iconImage = appCompatImageView;
        AppCompatTextView appCompatTextView2 = mapboxCameraModeButtonLayoutBindingInflate.buttonText;
        Intrinsics.i(appCompatTextView2, "binding.buttonText");
        this.textView = appCompatTextView2;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MapboxCameraModeButton, i7, i8);
        try {
            Intrinsics.i(typedArrayObtainStyledAttributes, "this");
            applyAttributes(typedArrayObtainStyledAttributes);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
