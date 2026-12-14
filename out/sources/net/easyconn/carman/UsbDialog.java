package net.easyconn.carman;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.dialog.VirtualBaseDialog;
import net.easyconn.carman.common.dialog.VirtualDialogLayer;

/* JADX INFO: loaded from: classes7.dex */
public class UsbDialog extends VirtualBaseDialog {
    private d mListener;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            UsbDialog.this.dismiss();
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            UsbDialog.this.dismiss();
            if (UsbDialog.this.mListener != null) {
                UsbDialog.this.mListener.goSetting();
            }
        }
    }

    class c extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CheckBox f53779b;

        c(CheckBox checkBox) {
            this.f53779b = checkBox;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (UsbDialog.this.mListener != null) {
                UsbDialog.this.mListener.onCheckedChanged(this.f53779b.isChecked());
            }
        }
    }

    public interface d {
        void goSetting();

        void onCheckedChanged(boolean z6);
    }

    public UsbDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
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
        return -2;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogLayoutId() {
        return net.easyconn.server.R.layout.dialog_usb_tips_layout;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogWidth() {
        return (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x980);
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void initView() {
        TextView textView = (TextView) findViewById(net.easyconn.server.R.id.update_cancel);
        TextView textView2 = (TextView) findViewById(net.easyconn.server.R.id.update_enter);
        CheckBox checkBox = (CheckBox) findViewById(net.easyconn.server.R.id.cb_not_show);
        textView.setOnClickListener(new a());
        textView2.setOnClickListener(new b());
        checkBox.setOnClickListener(new c(checkBox));
    }

    public void setActionListener(d dVar) {
        this.mListener = dVar;
    }
}
