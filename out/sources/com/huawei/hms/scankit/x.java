package com.huawei.hms.scankit;

import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
class x implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y f44681a;

    x(y yVar) {
        this.f44681a = yVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.isSelected()) {
            this.f44681a.f();
            this.f44681a.o();
            this.f44681a.B.setContentDescription(this.f44681a.B.getResources().getString(R.string.scankit_light));
        } else {
            this.f44681a.g();
            view.setSelected(true);
            this.f44681a.C.setText(R.string.scankit_light_off);
            this.f44681a.B.setContentDescription(this.f44681a.B.getResources().getString(R.string.scankit_light_off));
        }
    }
}
