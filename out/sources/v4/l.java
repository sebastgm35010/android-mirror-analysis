package v4;

import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.ftp.y;
import net.easyconn.carman.common.httpapi.model.CheckUpdateOtaUpdateData;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.system.R;
import net.easyconn.carman.system.ota.LayerOtaDownloadView;
import net.easyconn.carman.utils.L;
import org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener;
import org.wlf.filedownloader.file_download.http_downloader.HttpDownloader;
import org.wlf.filedownloader.listener.OnFileDownloadStatusListener;

/* JADX INFO: loaded from: classes8.dex */
public class l extends net.easyconn.carman.common.base.mirror.b implements z4.e.InterfaceC0385e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListView f60689b;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private b f60691g0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final List f60690f0 = new ArrayList();

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final SimpleDateFormat f60692h0 = new SimpleDateFormat(EasyDriveProp.DATEFORMATE);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final SimpleDateFormat f60693i0 = new SimpleDateFormat("yyyy年MM月dd日");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final List f60694j0 = new ArrayList();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final SparseBooleanArray f60695k0 = new SparseBooleanArray();

    class b extends BaseAdapter {

        class a extends net.easyconn.carman.common.view.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ CheckUpdateOtaUpdateData f60697b;

            /* JADX INFO: renamed from: v4.l$b$a$a, reason: collision with other inner class name */
            class C0375a implements OnStopFileDownloadTaskListener {
                C0375a() {
                }

                @Override // org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener
                public void onStopFileDownloadTaskFailed(String str, OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason stopDownloadFileTaskFailReason) {
                    L.d(l.this.TAG(), "onStopFileDownloadTaskFailed() tempData: " + a.this.f60697b + " failReason: " + stopDownloadFileTaskFailReason);
                    if (OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason.TYPE_TASK_HAS_BEEN_STOPPED.equalsIgnoreCase(stopDownloadFileTaskFailReason.getType())) {
                        a.this.f60697b.setStatus(4);
                        b.this.notifyDataSetChanged();
                    }
                }

                @Override // org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener
                public void onStopFileDownloadTaskSucceed(String str) {
                    L.d(l.this.TAG(), "onStopFileDownloadTaskSucceed() tempData: " + a.this.f60697b + " url: " + str);
                }
            }

            a(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
                this.f60697b = checkUpdateOtaUpdateData;
            }

            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view) {
                L.d(l.this.TAG(), "downloadView onClick status: " + this.f60697b.getStatus());
                if (this.f60697b.getStatus() == 1) {
                    z4.e.k().i(this.f60697b);
                } else if (this.f60697b.getStatus() == 3) {
                    z4.e.k().q(this.f60697b, new C0375a());
                } else if (this.f60697b.getStatus() == 4) {
                    z4.e.k().g(this.f60697b);
                }
            }
        }

        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return l.this.f60690f0.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i7) {
            return Integer.valueOf(i7);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i7) {
            return i7;
        }

        @Override // android.widget.Adapter
        public View getView(int i7, View view, ViewGroup viewGroup) {
            c cVar;
            if (view == null) {
                view = LayoutInflater.from(l.this.getContext()).inflate(R.layout.layer_item_ota_update, viewGroup, false);
                cVar = new c();
                cVar.f60701b = (TextView) view.findViewById(R.id.tv_name);
                cVar.f60703d = (TextView) view.findViewById(R.id.tv_size);
                cVar.f60700a = (ImageView) view.findViewById(R.id.iv_icon);
                cVar.f60702c = (TextView) view.findViewById(R.id.tv_time);
                cVar.f60704e = (LayerOtaDownloadView) view.findViewById(R.id.view_download);
                cVar.f60705f = (TextView) view.findViewById(R.id.tv_versionContent);
                cVar.f60706g = (TextView) view.findViewById(R.id.tv_updateContent);
                view.setTag(cVar);
            } else {
                cVar = (c) view.getTag();
            }
            CheckUpdateOtaUpdateData checkUpdateOtaUpdateData = (CheckUpdateOtaUpdateData) l.this.f60690f0.get(i7);
            Glide.with(l.this.getContext()).load(checkUpdateOtaUpdateData.getIcon()).into(cVar.f60700a);
            cVar.f60701b.setText(checkUpdateOtaUpdateData.getName());
            cVar.f60704e.setData(checkUpdateOtaUpdateData);
            cVar.f60704e.setOnClickListener(new a(checkUpdateOtaUpdateData));
            cVar.f60703d.setText(y.f(checkUpdateOtaUpdateData.getPkgSize()));
            try {
                cVar.f60702c.setText(l.this.f60693i0.format(l.this.f60692h0.parse(checkUpdateOtaUpdateData.getUpdatedAt())));
            } catch (Exception e7) {
                e7.printStackTrace();
            }
            cVar.f60705f.setText(checkUpdateOtaUpdateData.getVersionCodeDesc());
            cVar.f60706g.setText(checkUpdateOtaUpdateData.getDetail());
            return view;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f60700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f60701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f60702c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f60703d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        LayerOtaDownloadView f60704e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        TextView f60705f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        TextView f60706g;

        private c() {
        }
    }

    private CheckUpdateOtaUpdateData A(String str) {
        if (str == null || str.length() <= 0 || this.f60690f0.size() <= 0) {
            return null;
        }
        for (CheckUpdateOtaUpdateData checkUpdateOtaUpdateData : this.f60690f0) {
            if (str.equalsIgnoreCase(checkUpdateOtaUpdateData.getDownloadPkgName())) {
                return checkUpdateOtaUpdateData;
            }
        }
        return null;
    }

    private void B(View view) {
        this.f60689b = (ListView) view.findViewById(R.id.lv_list);
    }

    private void D() {
        int size = this.f60694j0.size();
        L.ps(TAG(), "setDownloadAllStatus() ->> size: " + size);
    }

    private void initData() {
        List listI = net.easyconn.carman.common.ftp.p.E().I();
        List listN = net.easyconn.carman.common.ftp.p.E().N();
        if (listI == null || listI.size() <= 0) {
            L.v(TAG(), "localDownloadedCacheDataList null");
            if (listN == null || listN.size() <= 0) {
                L.ps(TAG(), "remoteUpdateCacheDataList null");
                return;
            }
        }
        this.f60690f0.addAll(z4.e.k().s(listI, listN));
        for (CheckUpdateOtaUpdateData checkUpdateOtaUpdateData : this.f60690f0) {
            L.d(TAG(), "initData tempData stats: " + checkUpdateOtaUpdateData.getStatus());
            if (checkUpdateOtaUpdateData.getStatus() != 5 && checkUpdateOtaUpdateData.getStatus() != 2) {
                this.f60694j0.add(checkUpdateOtaUpdateData.getDownloadPkgName());
            }
        }
        ListView listView = this.f60689b;
        b bVar = new b();
        this.f60691g0 = bVar;
        listView.setAdapter((ListAdapter) bVar);
        z4.e.k().r(this);
        D();
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "OtaLayer";
    }

    @Override // z4.e.InterfaceC0385e
    public void c(String str) {
        CheckUpdateOtaUpdateData checkUpdateOtaUpdateDataA = A(str);
        if (checkUpdateOtaUpdateDataA != null) {
            checkUpdateOtaUpdateDataA.setStatus(4);
            this.f60691g0.notifyDataSetChanged();
            String downloadPkgName = checkUpdateOtaUpdateDataA.getDownloadPkgName();
            if (!this.f60694j0.contains(downloadPkgName)) {
                this.f60694j0.add(downloadPkgName);
            }
            D();
        }
    }

    @Override // z4.e.InterfaceC0385e
    public void d(String str) {
        CheckUpdateOtaUpdateData checkUpdateOtaUpdateDataA = A(str);
        if (checkUpdateOtaUpdateDataA != null) {
            checkUpdateOtaUpdateDataA.setStatus(3);
            this.f60691g0.notifyDataSetChanged();
            this.f60694j0.remove(checkUpdateOtaUpdateDataA.getDownloadPkgName());
            D();
        }
    }

    @Override // z4.e.InterfaceC0385e
    public void f(String str, double d7) {
        CheckUpdateOtaUpdateData checkUpdateOtaUpdateDataA = A(str);
        if (checkUpdateOtaUpdateDataA != null) {
            checkUpdateOtaUpdateDataA.setStatus(3);
            checkUpdateOtaUpdateDataA.setProgress(d7);
            this.f60691g0.notifyDataSetChanged();
        }
    }

    @Override // z4.e.InterfaceC0385e
    public void g(String str) {
        CheckUpdateOtaUpdateData checkUpdateOtaUpdateDataA = A(str);
        if (checkUpdateOtaUpdateDataA != null) {
            checkUpdateOtaUpdateDataA.setStatus(2);
            this.f60691g0.notifyDataSetChanged();
            this.f60694j0.remove(checkUpdateOtaUpdateDataA.getDownloadPkgName());
            D();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_ota;
    }

    @Override // z4.e.InterfaceC0385e
    public void h(String str) {
        CheckUpdateOtaUpdateData checkUpdateOtaUpdateDataA = A(str);
        if (checkUpdateOtaUpdateDataA != null) {
            checkUpdateOtaUpdateDataA.setStatus(5);
            this.f60691g0.notifyDataSetChanged();
            this.f60694j0.remove(checkUpdateOtaUpdateDataA.getDownloadPkgName());
            D();
        }
    }

    @Override // z4.e.InterfaceC0385e
    public boolean m() {
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        B(view);
        initData();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        z4.e.k().r(null);
    }

    @Override // z4.e.InterfaceC0385e
    public void p(String str, String str2, String str3) {
        CheckUpdateOtaUpdateData checkUpdateOtaUpdateDataA = A(str);
        if (checkUpdateOtaUpdateDataA != null) {
            if (OnFileDownloadStatusListener.FileDownloadStatusFailReason.TYPE_SAVE_FILE_NOT_EXIST.equalsIgnoreCase(str2)) {
                checkUpdateOtaUpdateDataA.setStatus(1);
                v.e(net.easyconn.carman.common.R.string.ota_download_failure);
            } else if (HttpDownloader.HttpDownloadException.TYPE_RESPONSE_CODE_ERROR.equalsIgnoreCase(str2)) {
                checkUpdateOtaUpdateDataA.setStatus(4);
            } else {
                checkUpdateOtaUpdateDataA.setStatus(4);
                v.e(net.easyconn.carman.common.R.string.ota_download_failure);
            }
            this.f60691g0.notifyDataSetChanged();
            String downloadPkgName = checkUpdateOtaUpdateDataA.getDownloadPkgName();
            if (!this.f60694j0.contains(downloadPkgName)) {
                this.f60694j0.add(downloadPkgName);
            }
            D();
        }
    }

    @Override // z4.e.InterfaceC0385e
    public void r() {
    }

    @Override // z4.e.InterfaceC0385e
    public void s(String str) {
    }
}
