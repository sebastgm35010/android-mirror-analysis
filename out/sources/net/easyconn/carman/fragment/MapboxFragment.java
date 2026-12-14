package net.easyconn.carman.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.dialog.CommonDialog;
import net.easyconn.carman.common.dialog.c;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.common.view.NormalWebviewFragment;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class MapboxFragment extends BaseFragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f55299f0;

    class a implements CommonDialog.d {
        a() {
        }

        @Override // net.easyconn.carman.common.dialog.CommonDialog.d
        public void onConfirm() {
            if (((BaseFragment) MapboxFragment.this).mActivity instanceof BaseActivity) {
                Bundle bundle = new Bundle();
                bundle.putString("url", HttpConstants.getWjxUrl());
                ((BaseActivity) ((BaseFragment) MapboxFragment.this).mActivity).S(new NormalWebviewFragment(), true, bundle);
            }
        }
    }

    private void O() {
        CommonDialog commonDialog = (CommonDialog) c.a(CommonDialog.class);
        if (commonDialog != null) {
            commonDialog.setButton(getString(R.string.ec_usb_cancel), getString(R.string.dialog_sure));
            commonDialog.setContent(getString(R.string.mapbox_feedback_msg), null);
            commonDialog.setCanceledOnTouchOutside(false);
            commonDialog.setCancelable(false);
            commonDialog.setOnActionListener(new a());
            commonDialog.show();
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "MapboxFragment";
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        int i7 = SpUtil.getInt(x.a(), "mapbox_use_times", 0);
        L.d(getSelfTag(), "mapbox use times:" + i7);
        if (i7 < 3) {
            SpUtil.put(x.a(), "mapbox_use_times", Integer.valueOf(i7 + 1));
            O();
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        L.d(getSelfTag(), BaseCoverLayout.ADD_COVER_FROM_ON_CREATE);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(net.easyconn.carman.ec.R.layout.fragment_mapbox, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        L.d(getSelfTag(), "onDestroy");
    }

    @Override // net.easyconn.carman.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f55299f0) {
            Activity activity = this.mActivity;
            if (activity instanceof BaseActivity) {
                activity.onBackPressed();
            }
        }
    }
}
