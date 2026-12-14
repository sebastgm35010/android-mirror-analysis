package net.easyconn.carman.common.base.mirror;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.common.R;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.ScreenUtils;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorShapeDialog extends MirrorDialog {
    private ImageView imageView;
    private i2.h mActionListener;
    private int statusBarHeight;
    private View vBottom;
    private TextView vContent;
    private TextView vEnter;
    private View vRoot;
    private TextView vTitle;
    private View vTop;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MirrorShapeDialog.this.dismiss();
            if (MirrorShapeDialog.this.mActionListener != null) {
                MirrorShapeDialog.this.mActionListener.onEnterClick();
            }
        }
    }

    public MirrorShapeDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog, android.view.ViewGroup
    public void addView(View view) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getDialogWidth(), getDialogHeight());
        layoutParams.gravity = 5;
        addView(this.vShade, layoutParams);
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogHeight() {
        return -1;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return R.layout.dialog_mirror_shape;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogWidth() {
        return -1;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        this.vRoot = findViewById(R.id.root_dialog_view);
        this.imageView = (ImageView) findViewById(R.id.shape_id);
        this.vTop = findViewById(R.id.v_top);
        this.vTitle = (TextView) findViewById(R.id.tv_title);
        this.vContent = (TextView) findViewById(R.id.tv_content);
        TextView textView = (TextView) findViewById(R.id.enter_button);
        this.vEnter = textView;
        textView.setOnClickListener(new a());
        OutlineProvider.clipRoundRect(this.vTop, net.easyconn.carman.theme.dark.R.dimen.r_2);
        onThemeChanged();
    }

    public void onThemeChanged() {
        this.vTop.setBackgroundColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_popup_bg));
        this.vTitle.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.vContent.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.vEnter.setBackgroundResource(net.easyconn.carman.theme.dark.R.drawable.theme_button_navi_protocol_sure);
        this.vEnter.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t3));
        this.imageView.setBackgroundResource(net.easyconn.carman.theme.dark.R.drawable.shape_reverse_triangle);
    }

    public void setActionListener(i2.h hVar) {
        this.mActionListener = hVar;
    }

    public void setCancelText(String str) {
    }

    public void setCenterEnterText(String str) {
    }

    public void setContent(@StringRes int i7) {
        setContent(getResources().getString(i7));
    }

    public void setEnterText(@StringRes int i7) {
        setEnterText(getResources().getString(i7));
    }

    public void setLayoutParams(int i7, int i8) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.vTop.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i7;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = OrientationManager.get().getMirrorWidth() - i8;
        ((ViewGroup.MarginLayoutParams) layoutParams).width = ScreenUtils.dp2px(getContext(), 224);
        this.vTop.setLayoutParams(layoutParams);
    }

    public void setTitle(@StringRes int i7) {
        setTitle(getResources().getString(i7));
    }

    public void setCancelText(@StringRes int i7) {
        setCancelText(getResources().getString(i7));
    }

    public void setCenterEnterText(@StringRes int i7) {
        setCenterEnterText(getResources().getString(i7));
    }

    public void setContent(String str) {
        setContent(str, 17);
    }

    public void setEnterText(String str) {
        this.vEnter.setText(str);
    }

    public void setTitle(String str) {
        if (str == null || str.length() <= 0) {
            this.vTitle.setVisibility(8);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.vContent.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) TypedValue.applyDimension(1, 20.0f, getResources().getDisplayMetrics());
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) TypedValue.applyDimension(1, 20.0f, getResources().getDisplayMetrics());
            return;
        }
        this.vTitle.setText(str);
        this.vTitle.setVisibility(0);
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.vContent.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
    }

    public void setContent(@StringRes int i7, int i8) {
        setContent(getResources().getString(i7), i8);
    }

    public void setContent(String str, int i7) {
        setContent(str, 17, true);
    }

    public void setContent(String str, int i7, boolean z6) {
        this.vContent.setGravity(i7);
        this.vContent.setText(str);
    }
}
