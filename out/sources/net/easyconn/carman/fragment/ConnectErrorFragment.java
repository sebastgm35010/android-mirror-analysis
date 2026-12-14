package net.easyconn.carman.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.GeneralUtil;

/* JADX INFO: loaded from: classes7.dex */
public class ConnectErrorFragment extends BaseFragment {

    class a extends f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            ((BaseFragment) ConnectErrorFragment.this).mActivity.onBackPressed();
        }
    }

    class b extends f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (((BaseFragment) ConnectErrorFragment.this).mActivity instanceof BaseActivity) {
                ((BaseActivity) ((BaseFragment) ConnectErrorFragment.this).mActivity).G0(new HWQrFragment(), false);
            }
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "ConnectErrorFragment";
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_connect_error, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.findViewById(R.id.v_back).setOnClickListener(new a());
        ((TextView) view.findViewById(R.id.tv_text)).setText("1." + GeneralUtil.getFormatString(getString(net.easyconn.carman.common.R.string.ble_connect_error_text_1)) + "\n2." + getString(net.easyconn.carman.common.R.string.ble_connect_error_text_2));
        view.findViewById(R.id.tv_button).setOnClickListener(new b());
    }
}
