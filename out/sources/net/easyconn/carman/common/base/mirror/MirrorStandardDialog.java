package net.easyconn.carman.common.base.mirror;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.view.RatingBar;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorStandardDialog extends MirrorDialog {
    private boolean isReverseButton;
    private i2.h mActionListener;

    @Nullable
    private String mContent;
    private boolean mDismissClickButton;
    private float mRatingValue;

    @Nullable
    private String mTitle;
    private TextView vCancel;
    private TextView vCenterEnter;
    private TextView vContent;
    private TextView vEnter;
    private RatingBar vRatingBar;
    private TextView vTitle;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (MirrorStandardDialog.this.mDismissClickButton) {
                MirrorStandardDialog.this.dismiss();
            }
            if (MirrorStandardDialog.this.mActionListener != null) {
                if (MirrorStandardDialog.this.isReverseButton) {
                    MirrorStandardDialog.this.mActionListener.onEnterClick();
                } else {
                    MirrorStandardDialog.this.mActionListener.onCancelClick();
                }
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (MirrorStandardDialog.this.mDismissClickButton) {
                MirrorStandardDialog.this.dismiss();
            }
            if (MirrorStandardDialog.this.mActionListener != null) {
                if (MirrorStandardDialog.this.isReverseButton) {
                    MirrorStandardDialog.this.mActionListener.onCancelClick();
                } else {
                    MirrorStandardDialog.this.mActionListener.onEnterClick();
                }
            }
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (MirrorStandardDialog.this.mDismissClickButton) {
                MirrorStandardDialog.this.dismiss();
            }
            if (MirrorStandardDialog.this.mActionListener != null) {
                MirrorStandardDialog.this.mActionListener.onCenterEnterClick();
            }
        }
    }

    public static abstract class d extends i2.h {
        @Override // i2.h
        public void onCancelClick() {
        }

        @Override // i2.h
        public void onCenterEnterClick() {
        }

        @Override // i2.h
        public void onEnterClick() {
        }
    }

    public MirrorStandardDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
        this.mDismissClickButton = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(float f7) {
        this.mRatingValue = f7;
    }

    public int getClipRect() {
        return R.dimen.r_2;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return net.easyconn.carman.common.R.layout.dialog_mirror_standard;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public String getLabel() {
        if (TextUtils.isEmpty(this.mTitle) && TextUtils.isEmpty(this.mContent)) {
            return null;
        }
        return this.mTitle + this.mContent;
    }

    public float getRatingValue() {
        return this.mRatingValue;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        View viewFindViewById = findViewById(net.easyconn.carman.common.R.id.root_dialog_view);
        this.vTitle = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_title);
        this.vContent = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_content);
        this.vCancel = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_cancel);
        this.vEnter = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_enter);
        this.vCenterEnter = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_center_enter);
        RatingBar ratingBar = (RatingBar) findViewById(net.easyconn.carman.common.R.id.rating_rate);
        this.vRatingBar = ratingBar;
        if (ratingBar != null) {
            ratingBar.setOnRatingChangedListener(new RatingBar.a() { // from class: net.easyconn.carman.common.base.mirror.z
                @Override // net.easyconn.carman.view.RatingBar.a
                public final void onRatingChange(float f7) {
                    this.f54544a.lambda$initView$0(f7);
                }
            });
        }
        this.vCancel.setOnClickListener(new a());
        this.vEnter.setOnClickListener(new b());
        this.vCenterEnter.setOnClickListener(new c());
        OutlineProvider.clipRoundRect(viewFindViewById, getClipRect());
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

    public void setDismissClickButton(boolean z6) {
        this.mDismissClickButton = z6;
    }

    public void setEnterText(@StringRes int i7) {
        setEnterText(getResources().getString(i7));
    }

    public void setReverseButton(boolean z6) {
        this.isReverseButton = z6;
        if (z6) {
            this.vCancel.setText(net.easyconn.carman.common.R.string.dialog_sure);
            this.vEnter.setText(net.easyconn.carman.common.R.string.ec_usb_cancel);
        } else {
            this.vCancel.setText(net.easyconn.carman.common.R.string.ec_usb_cancel);
            this.vEnter.setText(net.easyconn.carman.common.R.string.dialog_sure);
        }
    }

    public void setTitle(@StringRes int i7) {
        setTitle(getResources().getString(i7));
    }

    public void showRatingBar() {
        this.vRatingBar.setVisibility(0);
    }

    public void setCancelText(String str) {
        this.vCancel.setText(str);
    }

    public void setCenterEnterText(String str) {
        this.vCancel.setVisibility(8);
        this.vEnter.setVisibility(8);
        this.vCenterEnter.setVisibility(0);
        this.vCenterEnter.setText(str);
    }

    public void setContent(String str) {
        setContent(str, 8388611);
    }

    public void setEnterText(String str) {
        this.vEnter.setText(str);
    }

    public void setTitle(String str) {
        this.mTitle = str;
        if (str == null || str.length() == 0) {
            this.vTitle.setVisibility(8);
        } else {
            this.vTitle.setVisibility(0);
            this.vTitle.setText(str);
        }
    }

    public void setContent(@StringRes int i7, int i8) {
        setContent(getResources().getString(i7), i8);
    }

    public void setContent(String str, int i7) {
        this.mContent = str;
        this.vContent.setGravity(i7 | 16);
        this.vContent.setText(str);
        this.vContent.setVisibility(0);
    }
}
