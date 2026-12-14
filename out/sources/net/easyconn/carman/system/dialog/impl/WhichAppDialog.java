package net.easyconn.carman.system.dialog.impl;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import net.easyconn.carman.common.dialog.VirtualBaseDialog;
import net.easyconn.carman.common.dialog.VirtualDialogLayer;
import net.easyconn.carman.common.view.OnItemSingleClickListener;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.system.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.SpUtil;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes8.dex */
public class WhichAppDialog extends VirtualBaseDialog {
    private static final String TAG = "WhichAppDialog";
    private e mAdapter;

    @Nullable
    private b mHeaderAppInfo;
    private ListView mListView;
    private d mListener;
    private ArrayList<PackageInfo> mPackageInfos;
    private TextView mTitle;
    private TextView tv_title;

    class a extends OnItemSingleClickListener {
        a() {
        }

        @Override // net.easyconn.carman.common.view.OnItemSingleClickListener
        public void onItemSingleClick(AdapterView adapterView, View view, int i7, long j7) {
            if (WhichAppDialog.this.mHeaderAppInfo == null) {
                WhichAppDialog.this.mListener.a((PackageInfo) WhichAppDialog.this.mPackageInfos.get(i7));
                return;
            }
            if (i7 == 0) {
                SpUtil.remove(WhichAppDialog.this.getContext(), "which_map");
                WhichAppDialog.this.dismiss();
            } else {
                WhichAppDialog.this.mListener.a((PackageInfo) WhichAppDialog.this.mPackageInfos.get(i7 - 1));
            }
            EventBus.getDefault().post(MapHelper.EVENT_NAV_APP_CHANGE);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f57334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f57335b;
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f57336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f57337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        LinearLayout f57338c;

        private c() {
        }

        /* synthetic */ c(WhichAppDialog whichAppDialog, a aVar) {
            this();
        }
    }

    public interface d {
        void a(PackageInfo packageInfo);
    }

    class e extends BaseAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        PackageManager f57340b;

        class a extends f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f57342b;

            a(int i7) {
                this.f57342b = i7;
            }

            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view) {
                if (WhichAppDialog.this.mHeaderAppInfo == null) {
                    WhichAppDialog.this.mListener.a((PackageInfo) WhichAppDialog.this.mPackageInfos.get(this.f57342b));
                    return;
                }
                if (this.f57342b == 0) {
                    SpUtil.remove(WhichAppDialog.this.getContext(), "which_map");
                    WhichAppDialog.this.dismiss();
                } else {
                    WhichAppDialog.this.mListener.a((PackageInfo) WhichAppDialog.this.mPackageInfos.get(this.f57342b - 1));
                }
                EventBus.getDefault().post(MapHelper.EVENT_NAV_APP_CHANGE);
            }
        }

        e() {
            this.f57340b = WhichAppDialog.this.getContext().getPackageManager();
        }

        private void a(c cVar, PackageInfo packageInfo) {
            cVar.f57337b.setText(packageInfo.applicationInfo.loadLabel(this.f57340b));
            try {
                cVar.f57336a.setImageDrawable(packageInfo.applicationInfo.loadIcon(this.f57340b));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return WhichAppDialog.this.mHeaderAppInfo == null ? WhichAppDialog.this.mPackageInfos.size() : WhichAppDialog.this.mPackageInfos.size() + 1;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i7) {
            if (WhichAppDialog.this.mHeaderAppInfo == null) {
                return WhichAppDialog.this.mPackageInfos.get(i7);
            }
            return i7 == 0 ? WhichAppDialog.this.mHeaderAppInfo : WhichAppDialog.this.mPackageInfos.get(i7 - 1);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i7) {
            return i7;
        }

        @Override // android.widget.Adapter
        public View getView(int i7, View view, ViewGroup viewGroup) {
            c cVar;
            if (view == null) {
                view = LayoutInflater.from(WhichAppDialog.this.getContext()).inflate(R.layout.which_music_dialog_item, (ViewGroup) null);
                cVar = new c(WhichAppDialog.this, null);
                cVar.f57336a = (ImageView) view.findViewById(R.id.img_map_icon);
                cVar.f57337b = (TextView) view.findViewById(R.id.tv_map_name);
                cVar.f57338c = (LinearLayout) view.findViewById(R.id.ll_which_map_item);
                view.setTag(cVar);
            } else {
                cVar = (c) view.getTag();
            }
            if (WhichAppDialog.this.mHeaderAppInfo == null) {
                a(cVar, (PackageInfo) WhichAppDialog.this.mPackageInfos.get(i7));
                String str = ((PackageInfo) WhichAppDialog.this.mPackageInfos.get(i7)).packageName;
                cVar.f57337b.setText(((PackageInfo) WhichAppDialog.this.mPackageInfos.get(i7)).applicationInfo.loadLabel(this.f57340b));
                try {
                    cVar.f57336a.setImageDrawable(((PackageInfo) WhichAppDialog.this.mPackageInfos.get(i7)).applicationInfo.loadIcon(this.f57340b));
                } catch (Throwable th) {
                    L.e(WhichAppDialog.TAG, th);
                }
            } else if (i7 == 0) {
                cVar.f57337b.setText(WhichAppDialog.this.mHeaderAppInfo.f57334a);
                cVar.f57336a.setImageResource(WhichAppDialog.this.mHeaderAppInfo.f57335b);
            } else {
                a(cVar, (PackageInfo) WhichAppDialog.this.mPackageInfos.get(i7 - 1));
            }
            cVar.f57338c.setOnClickListener(new a(i7));
            return view;
        }
    }

    public WhichAppDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
        super(virtualDialogLayer);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogLayoutId() {
        return R.layout.which_music_dialog;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void initView() {
        this.mListView = (ListView) findViewById(R.id.lv_which_map);
        this.mTitle = (TextView) findViewById(R.id.tv_title);
        this.mListView.setOnItemClickListener(new a());
    }

    public void setHeaderAppInfo(b bVar) {
        this.mHeaderAppInfo = bVar;
    }

    public void setListner(d dVar) {
        this.mListener = dVar;
    }

    public void setPackageInfos(@NonNull ArrayList<PackageInfo> arrayList) {
        this.mPackageInfos = arrayList;
        e eVar = new e();
        this.mAdapter = eVar;
        this.mListView.setAdapter((ListAdapter) eVar);
    }

    public void setTitle(int i7) {
        this.mTitle.setText(i7);
    }
}
