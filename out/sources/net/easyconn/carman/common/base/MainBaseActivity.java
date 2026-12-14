package net.easyconn.carman.common.base;

import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MainBaseActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f54154b;

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f54154b = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f54154b = true;
        l2.g.r(this);
    }
}
