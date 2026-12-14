package com.mapbox.navigation.ui.voice.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mapbox.navigation.ui.voice.R;

/* JADX INFO: loaded from: classes4.dex */
public final class MapboxAudioGuidanceButtonLayoutBinding implements ViewBinding {

    @NonNull
    public final AppCompatTextView buttonText;

    @NonNull
    public final ConstraintLayout container;

    @NonNull
    public final AppCompatImageView iconImage;

    @NonNull
    private final View rootView;

    private MapboxAudioGuidanceButtonLayoutBinding(@NonNull View view, @NonNull AppCompatTextView appCompatTextView, @NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView) {
        this.rootView = view;
        this.buttonText = appCompatTextView;
        this.container = constraintLayout;
        this.iconImage = appCompatImageView;
    }

    @NonNull
    public static MapboxAudioGuidanceButtonLayoutBinding bind(@NonNull View view) {
        int i7 = R.id.buttonText;
        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i7);
        if (appCompatTextView != null) {
            i7 = R.id.container;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i7);
            if (constraintLayout != null) {
                i7 = R.id.iconImage;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i7);
                if (appCompatImageView != null) {
                    return new MapboxAudioGuidanceButtonLayoutBinding(view, appCompatTextView, constraintLayout, appCompatImageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i7)));
    }

    @NonNull
    public static MapboxAudioGuidanceButtonLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.mapbox_audio_guidance_button_layout, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
