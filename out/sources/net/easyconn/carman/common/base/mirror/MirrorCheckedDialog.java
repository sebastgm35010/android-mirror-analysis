package net.easyconn.carman.common.base.mirror;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import net.easyconn.carman.common.R;
import net.easyconn.carman.utils.OutlineProvider;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorCheckedDialog extends MirrorDialog {
    private e mActionListener;
    private TextView vCancel;
    private TextView vCenterEnter;
    private View vChecked;
    private ImageView vCheckedIcon;
    private TextView vCheckedText;
    private TextView vContent;
    private TextView vEnter;
    private TextView vTitle;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MirrorCheckedDialog.this.dismiss();
            if (MirrorCheckedDialog.this.mActionListener != null) {
                MirrorCheckedDialog.this.mActionListener.onCancelClick(MirrorCheckedDialog.this.vCheckedIcon.isSelected());
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MirrorCheckedDialog.this.dismiss();
            if (MirrorCheckedDialog.this.mActionListener != null) {
                MirrorCheckedDialog.this.mActionListener.onEnterClick(MirrorCheckedDialog.this.vCheckedIcon.isSelected());
            }
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MirrorCheckedDialog.this.dismiss();
            if (MirrorCheckedDialog.this.mActionListener != null) {
                MirrorCheckedDialog.this.mActionListener.onEnterClick(MirrorCheckedDialog.this.vCheckedIcon.isSelected());
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MirrorCheckedDialog.this.vCheckedIcon.setSelected(!MirrorCheckedDialog.this.vCheckedIcon.isSelected());
        }
    }

    public static abstract class e {
        public void onCancelClick(boolean z6) {
        }

        public abstract void onEnterClick(boolean z6);
    }

    public MirrorCheckedDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public boolean cancelable() {
        return false;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public boolean canceledOnTouchOutside() {
        return false;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return R.layout.dialog_mirror_checked;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        View viewFindViewById = findViewById(R.id.root_dialog_view);
        this.vTitle = (TextView) findViewById(R.id.tv_title);
        this.vContent = (TextView) findViewById(R.id.tv_content);
        this.vChecked = findViewById(R.id.v_checked);
        this.vCheckedIcon = (ImageView) findViewById(R.id.iv_checked);
        this.vCheckedText = (TextView) findViewById(R.id.tv_checked);
        this.vCancel = (TextView) findViewById(R.id.tv_cancel);
        this.vEnter = (TextView) findViewById(R.id.tv_enter);
        this.vCenterEnter = (TextView) findViewById(R.id.tv_center_enter);
        this.vCancel.setOnClickListener(new a());
        this.vEnter.setOnClickListener(new b());
        this.vCenterEnter.setOnClickListener(new c());
        this.vChecked.setOnClickListener(new d());
        OutlineProvider.clipRoundRect(viewFindViewById, net.easyconn.carman.theme.dark.R.dimen.r_2);
    }

    public void setActionListener(e eVar) {
        this.mActionListener = eVar;
    }

    public void setCancelText(@StringRes int i7) {
        setCancelText(getResources().getString(i7));
    }

    public void setCenterEnterText(@StringRes int i7) {
        setCenterEnterText(getResources().getString(i7));
    }

    public void setChecked(boolean z6) {
        this.vCheckedIcon.setSelected(z6);
    }

    public void setCheckedText(@StringRes int i7) {
        setCheckedText(getResources().getString(i7));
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
        this.vCenterEnter.setText(str);
        this.vCenterEnter.setVisibility(0);
    }

    public void setCheckedText(String str) {
        this.vCheckedText.setText(str);
    }

    public void setContent(String str) {
        this.vContent.setText(str);
    }

    public void setEnterText(String str) {
        this.vEnter.setText(str);
    }

    public void setTitle(String str) {
        this.vTitle.setText(str);
    }
}
