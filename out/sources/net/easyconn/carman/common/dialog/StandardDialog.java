package net.easyconn.carman.common.dialog;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.view.f;

/* JADX INFO: loaded from: classes7.dex */
public class StandardDialog extends VirtualBaseDialog {
    private d mActionListener;
    protected TextView vCancel;
    protected TextView vCenterEnter;
    protected TextView vContent;
    protected TextView vEnter;
    protected View vLineTitle;
    protected TextView vTitle;
    protected LinearLayout vTwoButtonParent;

    class a extends f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            StandardDialog.this.dismiss();
            if (StandardDialog.this.mActionListener != null) {
                StandardDialog.this.mActionListener.a();
            }
        }
    }

    class b extends f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            StandardDialog.this.dismiss();
            if (StandardDialog.this.mActionListener != null) {
                StandardDialog.this.mActionListener.d();
            }
        }
    }

    class c extends f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            StandardDialog.this.dismiss();
            if (StandardDialog.this.mActionListener != null) {
                StandardDialog.this.mActionListener.b();
            }
        }
    }

    public static abstract class d {
        public void a() {
        }

        public void b() {
        }

        public void c() {
        }

        public abstract void d();
    }

    public StandardDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
        super(virtualDialogLayer);
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogLayoutId() {
        return R.layout.dialog_standard;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void initView() {
        this.vTitle = (TextView) findViewById(R.id.tv_title);
        this.vContent = (TextView) findViewById(R.id.tv_content);
        this.vTwoButtonParent = (LinearLayout) findViewById(R.id.ll_two_button_layout);
        this.vCancel = (TextView) findViewById(R.id.tv_cancel);
        this.vEnter = (TextView) findViewById(R.id.tv_enter);
        this.vCenterEnter = (TextView) findViewById(R.id.tv_center_enter);
        this.vLineTitle = findViewById(R.id.line_title);
        this.vCancel.setOnClickListener(new a());
        this.vEnter.setOnClickListener(new b());
        this.vCenterEnter.setOnClickListener(new c());
    }

    public int onCenterKey(int i7) {
        dismiss();
        return 0;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void onDismiss() {
        super.onDismiss();
        d dVar = this.mActionListener;
        if (dVar != null) {
            dVar.c();
        }
    }

    public boolean onLeftDownKey(int i7) {
        this.vCancel.performClick();
        return false;
    }

    public boolean onLeftUpKey(int i7) {
        return false;
    }

    public int onMiniCenterKey(int i7) {
        return 0;
    }

    public boolean onMiniLeftKey(int i7) {
        return false;
    }

    public boolean onMiniRightKey(int i7) {
        return false;
    }

    public boolean onRightDownKey(int i7) {
        this.vEnter.performClick();
        return false;
    }

    public boolean onRightUpKey(int i7) {
        return false;
    }

    public void setActionListener(d dVar) {
        this.mActionListener = dVar;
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
        this.vCenterEnter.setText(str);
    }

    public void setContent(CharSequence charSequence) {
        this.vContent.setText(charSequence);
    }

    public void setEnterText(String str) {
        this.vEnter.setText(str);
    }

    public void setTitle(String str) {
        this.vTitle.setText(str);
    }
}
