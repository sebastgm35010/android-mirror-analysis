package net.easyconn.carman.common.dialog;

import android.annotation.SuppressLint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import i2.h;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.view.f;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public class MirrorMaskDialog extends MirrorDialog {
    private h mActionListener;
    private View vBottom;
    private ImageView vContent;
    private TextView vEnter;
    private View vRoot;
    private TextView vTitle;
    private View vTop;

    class a extends f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MirrorMaskDialog.this.dismiss();
            if (MirrorMaskDialog.this.mActionListener != null) {
                MirrorMaskDialog.this.mActionListener.onEnterClick();
            }
        }
    }

    public MirrorMaskDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogHeight() {
        return -1;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return R.layout.dialog_mirror_mask;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogWidth() {
        return -1;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        this.vRoot = findViewById(R.id.root_dialog_view);
        this.vTop = findViewById(R.id.v_top);
        this.vTitle = (TextView) findViewById(R.id.tv_title);
        this.vContent = (ImageView) findViewById(R.id.im_content);
        TextView textView = (TextView) findViewById(R.id.enter_button);
        this.vEnter = textView;
        textView.setOnClickListener(new a());
        onThemeChanged();
    }

    public void onThemeChanged() {
        this.vTop.setBackgroundColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_popup_bg));
        this.vTitle.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.vEnter.setBackgroundResource(net.easyconn.carman.theme.dark.R.drawable.theme_safe_driver_sure_button);
        this.vEnter.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t3));
    }

    public void setActionListener(h hVar) {
        this.mActionListener = hVar;
    }

    public void setCancelText(String str) {
    }

    public void setCenterEnterText(String str) {
    }

    public void setContent(String str) {
    }

    public void setEnterText(@StringRes int i7) {
        setEnterText(getResources().getString(i7));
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

    public void setContent(@StringRes int i7) {
        setContent(getResources().getString(i7));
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
}
