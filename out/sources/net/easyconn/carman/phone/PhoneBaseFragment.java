package net.easyconn.carman.phone;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import net.easyconn.carman.common.base.BaseFragment;

/* JADX INFO: loaded from: classes7.dex */
public abstract class PhoneBaseFragment extends BaseFragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Context f56511f0;

    public abstract void M(int i7);

    public abstract int N();

    public abstract void initView(View view);

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f56511f0 = getActivity();
        View viewInflate = layoutInflater.inflate(N(), viewGroup, false);
        initView(viewInflate);
        return viewInflate;
    }
}
