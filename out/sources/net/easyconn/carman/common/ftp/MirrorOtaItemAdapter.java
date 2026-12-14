package net.easyconn.carman.common.ftp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.httpapi.model.CheckUpdateOtaUpdateData;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorOtaItemAdapter extends BaseAdapter {

    @NonNull
    private final List<CheckUpdateOtaUpdateData> mDataList = new ArrayList();

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ShapeableImageView f54909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f54910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f54911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f54912d;

        private b() {
        }
    }

    void addData(@NonNull CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        this.mDataList.add(checkUpdateOtaUpdateData);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mDataList.size();
    }

    List<CheckUpdateOtaUpdateData> getDataList() {
        return this.mDataList;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i7) {
        return this.mDataList.get(i7);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.dialog_item_mirror_ota_transfer, viewGroup, false);
            bVar = new b();
            bVar.f54909a = (ShapeableImageView) view.findViewById(R.id.iv_icon);
            bVar.f54910b = (TextView) view.findViewById(R.id.tv_name);
            bVar.f54911c = (TextView) view.findViewById(R.id.tv_version);
            bVar.f54912d = (TextView) view.findViewById(R.id.tv_size);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        CheckUpdateOtaUpdateData checkUpdateOtaUpdateData = this.mDataList.get(i7);
        Glide.with(viewGroup.getContext()).load(checkUpdateOtaUpdateData.getIcon()).into(bVar.f54909a);
        bVar.f54910b.setText(checkUpdateOtaUpdateData.getName());
        bVar.f54911c.setText(view.getContext().getString(R.string.ota_dialog_title_version, checkUpdateOtaUpdateData.getVersionCodeDesc()));
        bVar.f54912d.setText(view.getContext().getString(R.string.ota_dialog_title_size, y.f(checkUpdateOtaUpdateData.getPkgSize())));
        return view;
    }

    void setDataList(@NonNull List<CheckUpdateOtaUpdateData> list) {
        this.mDataList.addAll(list);
    }
}
