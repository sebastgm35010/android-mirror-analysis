package net.easyconn.carman.common.dialog;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.l;
import net.easyconn.carman.common.view.f;

/* JADX INFO: loaded from: classes7.dex */
public class StandardCheckedDialog extends VirtualBaseDialog {
    private c mActionListener;
    protected TextView vCancel;
    protected TextView vContent;
    protected TextView vEnter;
    protected View vLineContent;
    protected View vLineTitle;
    protected CheckBox vNotRemind;
    protected TextView vTitle;

    class a extends f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            StandardCheckedDialog.this.dismiss();
            if (StandardCheckedDialog.this.mActionListener != null) {
                StandardCheckedDialog.this.mActionListener.a(StandardCheckedDialog.this.vNotRemind.isChecked());
            }
        }
    }

    class b extends f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            StandardCheckedDialog.this.dismiss();
            if (StandardCheckedDialog.this.mActionListener != null) {
                StandardCheckedDialog.this.mActionListener.c(StandardCheckedDialog.this.vNotRemind.isChecked());
            }
        }
    }

    public static abstract class c {
        public void a(boolean z6) {
        }

        public void b() {
        }

        public abstract void c(boolean z6);
    }

    public StandardCheckedDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
        super(virtualDialogLayer);
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public boolean cancelable() {
        return false;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public boolean canceledOnTouchOutside() {
        return false;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogHeight() {
        return l.c() - ((int) getResources().getDimension(R.dimen.x440));
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogLayoutId() {
        return R.layout.dialog_standard_checked;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void initView() {
        this.vTitle = (TextView) findViewById(R.id.tv_title);
        this.vContent = (TextView) findViewById(R.id.tv_content);
        this.vNotRemind = (CheckBox) findViewById(R.id.cb_do_not_remind);
        this.vCancel = (TextView) findViewById(R.id.tv_cancel);
        this.vEnter = (TextView) findViewById(R.id.tv_enter);
        this.vLineTitle = findViewById(R.id.line_title);
        this.vLineContent = findViewById(R.id.line_content);
        this.vCancel.setOnClickListener(new a());
        this.vEnter.setOnClickListener(new b());
    }

    public int onCenterKey(int i7) {
        dismiss();
        return 0;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void onDismiss() {
        super.onDismiss();
        c cVar = this.mActionListener;
        if (cVar != null) {
            cVar.b();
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

    public void setActionListener(c cVar) {
        this.mActionListener = cVar;
    }

    public void setCancelText(@StringRes int i7) {
        setCancelText(getResources().getString(i7));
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
