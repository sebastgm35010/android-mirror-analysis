package net.easyconn.carman.common.avatar;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GalleryAdapter extends BaseAdapter {
    private List<PhotoUpImageBucket> mDataList;
    private net.easyconn.carman.common.avatar.a mItemHolder;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public net.easyconn.carman.common.avatar.a f54110a;

        a() {
        }
    }

    public GalleryAdapter(List<PhotoUpImageBucket> list) {
        new ArrayList();
        this.mDataList = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mDataList.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    @Nullable
    public View getView(int i7, @Nullable View view, ViewGroup viewGroup) {
        a aVar;
        if (view != null) {
            aVar = (a) view.getTag();
        } else {
            aVar = new a();
            net.easyconn.carman.common.avatar.a aVar2 = new net.easyconn.carman.common.avatar.a();
            this.mItemHolder = aVar2;
            aVar.f54110a = aVar2;
            view = aVar2.b();
            view.setTag(aVar);
        }
        aVar.f54110a.c(getItem(i7));
        return view;
    }

    public List<PhotoUpImageBucket> getmDataList() {
        return this.mDataList;
    }

    public void setmDataList(List<PhotoUpImageBucket> list) {
        this.mDataList = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public PhotoUpImageBucket getItem(int i7) {
        return this.mDataList.get(i7);
    }
}
