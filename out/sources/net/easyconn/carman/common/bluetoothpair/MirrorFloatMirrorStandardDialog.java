package net.easyconn.carman.common.bluetoothpair;

import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.DisplayMetricsUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.Protocol;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorFloatMirrorStandardDialog extends MirrorDialog {
    private static final String TAG = "MirrorFloatMirrorStandardDialog";
    private boolean isReverseButton;
    private i2.h mActionListener;

    @Nullable
    protected String mContent;
    private boolean mDismissClickButton;

    @Nullable
    protected String mTitle;
    private int modifyWidth;
    private View vBottom;
    protected TextView vCancel;
    protected TextView vCenterEnter;
    private View vCenterLine;
    protected TextView vContent;
    private View vDivider;
    protected TextView vEnter;
    private View vRoot;
    protected TextView vTitle;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (MirrorFloatMirrorStandardDialog.this.mDismissClickButton) {
                MirrorFloatMirrorStandardDialog.this.dismiss();
            }
            if (MirrorFloatMirrorStandardDialog.this.mActionListener != null) {
                if (MirrorFloatMirrorStandardDialog.this.isReverseButton) {
                    MirrorFloatMirrorStandardDialog.this.mActionListener.onEnterClick();
                } else {
                    MirrorFloatMirrorStandardDialog.this.mActionListener.onCancelClick();
                }
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (MirrorFloatMirrorStandardDialog.this.mDismissClickButton) {
                MirrorFloatMirrorStandardDialog.this.dismiss();
            }
            if (MirrorFloatMirrorStandardDialog.this.mActionListener != null) {
                if (MirrorFloatMirrorStandardDialog.this.isReverseButton) {
                    MirrorFloatMirrorStandardDialog.this.mActionListener.onCancelClick();
                } else {
                    MirrorFloatMirrorStandardDialog.this.mActionListener.onEnterClick();
                }
            }
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (MirrorFloatMirrorStandardDialog.this.mDismissClickButton) {
                MirrorFloatMirrorStandardDialog.this.dismiss();
            }
            if (MirrorFloatMirrorStandardDialog.this.mActionListener != null) {
                MirrorFloatMirrorStandardDialog.this.mActionListener.onCenterEnterClick();
            }
        }
    }

    public MirrorFloatMirrorStandardDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
        this.mDismissClickButton = true;
        x.a();
        Point phoneDisplaySize = DisplayMetricsUtil.getPhoneDisplaySize(x.a());
        if (phoneDisplaySize.x == 0 || phoneDisplaySize.y == 0) {
            L.d(TAG, "phoneSize.x == 0 || phoneSize.y == 0");
            return;
        }
        Protocol.ReqConfigCapture reqConfigCaptureA = o0.z().A();
        float fMin = (Math.min(phoneDisplaySize.x, phoneDisplaySize.y) * 1.0f) / Math.max(phoneDisplaySize.x, phoneDisplaySize.y);
        if (reqConfigCaptureA == null || reqConfigCaptureA.getDeviceWidth() == 0 || reqConfigCaptureA.getDeviceHeight() == 0) {
            L.d(TAG, "capture == null || capture.getDeviceWidth() == 0 || capture.getDeviceHeight() == 0");
            return;
        }
        boolean z6 = (((float) reqConfigCaptureA.getDeviceWidth()) * 1.0f) / ((float) reqConfigCaptureA.getDeviceHeight()) >= fMin;
        int height = dialogContainer.getHeight();
        this.modifyWidth = dialogContainer.getWidth();
        if (z6) {
            this.modifyWidth = (int) (height * fMin);
        }
        this.modifyWidth = dialogContainer.getWidth();
        if (z6) {
            this.modifyWidth = (int) (fMin * height);
        }
        setCancelable(false);
        setClickable(true);
        setCanceledOnTouchOutside(false);
        View viewInflate = LayoutInflater.from(getContext()).inflate(getDialogLayoutId(), (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getDialogWidth(), getDialogHeight());
        layoutParams.gravity = 17;
        addView(viewInflate, layoutParams);
        initView();
        L.d(TAG, "modifyWidth = " + this.modifyWidth + "  modifyHeight = " + height);
        onThemeChanged();
    }

    public int getClipRect() {
        return R.dimen.r_5;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return net.easyconn.carman.common.R.layout.dialog_mirror_standard_float;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogWidth() {
        return (int) (this.modifyWidth - DimenUtil.dp2Pixel(getContext(), 24.0f));
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public boolean initBySelf() {
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        this.vRoot = findViewById(net.easyconn.carman.common.R.id.root_dialog_view);
        this.vCenterLine = findViewById(net.easyconn.carman.common.R.id.v_center_line);
        this.vBottom = findViewById(net.easyconn.carman.common.R.id.v_bottom);
        this.vDivider = findViewById(net.easyconn.carman.common.R.id.line_divider);
        this.vTitle = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_title);
        this.vContent = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_content);
        this.vCancel = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_cancel);
        this.vEnter = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_enter);
        this.vCenterEnter = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_center_enter);
        this.vCancel.setOnClickListener(new a());
        this.vEnter.setOnClickListener(new b());
        this.vCenterEnter.setOnClickListener(new c());
        OutlineProvider.clipRoundRect(this.vRoot, getClipRect());
    }

    protected void onThemeChanged() {
        this.vRoot.setBackgroundColor(getResources().getColor(R.color.c_popup_bg));
        this.vBottom.setBackgroundColor(getResources().getColor(R.color.c_popup_btn));
        this.vTitle.setTextColor(getResources().getColor(R.color.c_t1));
        this.vContent.setTextColor(getResources().getColor(R.color.c_t1));
        this.vCancel.setTextColor(getResources().getColor(R.color.c_t1));
        this.vCancel.setBackgroundResource(net.easyconn.carman.common.R.drawable.theme_c_popup_btn_selector);
        this.vCenterEnter.setBackgroundResource(net.easyconn.carman.common.R.drawable.theme_c_popup_btn_selector);
        this.vEnter.setBackgroundResource(net.easyconn.carman.common.R.drawable.theme_c_popup_btn_selector);
        this.vCenterEnter.setTextColor(getResources().getColor(R.color.c_t_popup));
        this.vEnter.setTextColor(getResources().getColor(R.color.c_t_popup));
        this.vDivider.setBackgroundColor(getResources().getColor(R.color.c_l4));
    }

    public void setActionListener(i2.h hVar) {
        this.mActionListener = hVar;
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

    public void setEnterText(@StringRes int i7) {
        setEnterText(getResources().getString(i7));
    }

    public void setTitle(@StringRes int i7) {
        setTitle(getResources().getString(i7));
    }

    public void setCancelText(String str) {
        this.vCancel.setText(str);
    }

    public void setCenterEnterText(String str) {
        this.vCancel.setVisibility(8);
        this.vEnter.setVisibility(8);
        this.vDivider.setVisibility(8);
        this.vCenterEnter.setVisibility(0);
        this.vCenterEnter.setText(str);
    }

    public void setContent(String str) {
        setContent(str, 17);
    }

    public void setEnterText(String str) {
        this.vEnter.setText(str);
    }

    public void setTitle(String str) {
        this.mTitle = str;
        if (str != null && str.length() != 0) {
            this.vTitle.setVisibility(0);
            this.vTitle.setText(str);
            this.vCenterLine.setVisibility(8);
        } else {
            this.vTitle.setVisibility(8);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.vContent.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = DimenUtil.dp2PixelSize(getContext(), 12.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = DimenUtil.dp2PixelSize(getContext(), 12.0f);
            this.vContent.setLayoutParams(layoutParams);
            this.vCenterLine.setVisibility(0);
        }
    }

    public void setContent(@StringRes int i7, int i8) {
        setContent(getResources().getString(i7), i8);
    }

    public void setContent(String str, int i7) {
        this.mContent = str;
        this.vContent.setGravity(i7);
        this.vContent.setText(str);
        this.vContent.setVisibility(0);
    }
}
