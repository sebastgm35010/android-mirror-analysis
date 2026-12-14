package net.easyconn.carman.common.ftp;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.httpapi.model.CheckUpdateOtaUpdateData;

/* JADX INFO: loaded from: classes7.dex */
class z extends BaseAdapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f55016b = new ArrayList();

    z() {
    }

    void a(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        this.f55016b.add(checkUpdateOtaUpdateData);
    }

    List b() {
        return this.f55016b;
    }

    void c(List list) {
        this.f55016b.addAll(list);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f55016b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i7) {
        return this.f55016b.get(i7);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) {
        return view;
    }
}
