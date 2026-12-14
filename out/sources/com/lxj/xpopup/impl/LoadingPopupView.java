package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.transition.ChangeBounds;
import androidx.transition.Fade;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.lxj.xpopup.R;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.XPopupUtils;

/* JADX INFO: loaded from: classes5.dex */
public class LoadingPopupView extends CenterPopupView {
    private boolean first;
    private Style loadingStyle;
    private View progressBar;
    private View spinnerView;
    private CharSequence title;
    private TextView tv_title;

    public enum Style {
        Spinner,
        ProgressBar
    }

    public LoadingPopupView(@NonNull Context context, int i7) {
        super(context);
        this.loadingStyle = Style.Spinner;
        this.first = true;
        this.bindLayoutId = i7;
        addInnerContent();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    protected int getImplLayoutId() {
        int i7 = this.bindLayoutId;
        return i7 != 0 ? i7 : R.layout._xpopup_center_impl_loading;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected void onCreate() {
        super.onCreate();
        this.tv_title = (TextView) findViewById(R.id.tv_title);
        this.progressBar = findViewById(R.id.loadProgress);
        this.spinnerView = findViewById(R.id.loadview);
        getPopupImplView().setElevation(10.0f);
        if (this.bindLayoutId == 0) {
            getPopupImplView().setBackground(XPopupUtils.createDrawable(Color.parseColor("#212121"), this.popupInfo.borderRadius));
        }
        setup();
    }

    public LoadingPopupView setStyle(Style style) {
        this.loadingStyle = style;
        setup();
        return this;
    }

    public LoadingPopupView setTitle(CharSequence charSequence) {
        this.title = charSequence;
        setup();
        return this;
    }

    protected void setup() {
        post(new Runnable() { // from class: com.lxj.xpopup.impl.LoadingPopupView.1
            @Override // java.lang.Runnable
            public void run() {
                if (!LoadingPopupView.this.first) {
                    TransitionManager.beginDelayedTransition(((CenterPopupView) LoadingPopupView.this).centerPopupContainer, new TransitionSet().setDuration(LoadingPopupView.this.getAnimationDuration()).addTransition(new Fade()).addTransition(new ChangeBounds()));
                }
                LoadingPopupView.this.first = false;
                if (LoadingPopupView.this.title == null || LoadingPopupView.this.title.length() == 0) {
                    XPopupUtils.setVisible(LoadingPopupView.this.tv_title, false);
                } else {
                    XPopupUtils.setVisible(LoadingPopupView.this.tv_title, true);
                    if (LoadingPopupView.this.tv_title != null) {
                        LoadingPopupView.this.tv_title.setText(LoadingPopupView.this.title);
                    }
                }
                if (LoadingPopupView.this.loadingStyle == Style.Spinner) {
                    XPopupUtils.setVisible(LoadingPopupView.this.progressBar, false);
                    XPopupUtils.setVisible(LoadingPopupView.this.spinnerView, true);
                } else {
                    XPopupUtils.setVisible(LoadingPopupView.this.progressBar, true);
                    XPopupUtils.setVisible(LoadingPopupView.this.spinnerView, false);
                }
            }
        });
    }
}
