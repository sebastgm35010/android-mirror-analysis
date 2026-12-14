package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.server.R;

/* JADX INFO: loaded from: classes8.dex */
public class HudDeviceConnectedView extends LinearLayout {
    private b mActionListener;
    private TextView vDeviceMac;
    private TextView vDeviceName;
    private TextView vVersionCode;
    private View vVersionItem;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (HudDeviceConnectedView.this.mActionListener != null) {
                HudDeviceConnectedView.this.mActionListener.a();
            }
        }
    }

    public interface b {
        void a();
    }

    public HudDeviceConnectedView(Context context) {
        this(context, null);
    }

    public void hide() {
        setVisibility(8);
    }

    public void setActionListener(b bVar) {
        this.mActionListener = bVar;
    }

    public void setDevice(@NonNull IDevice iDevice) {
        this.vDeviceName.setText(iDevice.f53952g0);
        this.vDeviceMac.setText(iDevice.a());
    }

    public void setVersion(@NonNull IDevice iDevice) {
        this.vVersionCode.setText(iDevice.b());
        this.vVersionItem.setVisibility(0);
    }

    public void show() {
        this.vVersionItem.setVisibility(4);
        setVisibility(0);
    }

    public HudDeviceConnectedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HudDeviceConnectedView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        setOrientation(1);
        View.inflate(context, R.layout.view_hud_device_connected, this);
        View viewFindViewById = findViewById(R.id.v_connected_item);
        this.vDeviceName = (TextView) viewFindViewById.findViewById(R.id.tv_name);
        this.vDeviceMac = (TextView) viewFindViewById.findViewById(R.id.tv_address);
        viewFindViewById.findViewById(R.id.view_item_root).setBackgroundResource(R.drawable.ble_device_item_selector);
        viewFindViewById.setOnClickListener(new a());
        View viewFindViewById2 = findViewById(R.id.v_version_item);
        this.vVersionItem = viewFindViewById2;
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.view_item_root);
        viewFindViewById3.setClickable(false);
        viewFindViewById3.setBackgroundColor(ContextCompat.getColor(context, net.easyconn.carman.theme.dark.R.color.c_bg));
        TextView textView = (TextView) this.vVersionItem.findViewById(R.id.tv_name);
        this.vVersionCode = (TextView) this.vVersionItem.findViewById(R.id.tv_address);
        textView.setText(net.easyconn.carman.common.R.string.wrc_version);
    }
}
