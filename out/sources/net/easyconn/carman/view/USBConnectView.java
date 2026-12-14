package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.GeneralUtil;

/* JADX INFO: loaded from: classes8.dex */
public class USBConnectView extends ConstraintLayout implements net.easyconn.carman.mirror.d.InterfaceC0289d {
    public USBConnectView(Context context) {
        this(context, null);
    }

    @Override // net.easyconn.carman.mirror.d.InterfaceC0289d
    public void h() {
    }

    public USBConnectView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public USBConnectView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.view_usb_connect, this);
        ((TextView) findViewById(R.id.tv_usb_desc)).setText(GeneralUtil.getFormatString(getContext().getString(net.easyconn.carman.common.R.string.connect_phone_and_car)));
    }
}
