package net.easyconn.carman.common.dialog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.view.f;

/* JADX INFO: loaded from: classes7.dex */
public class OTASelectDialog extends VirtualBaseDialog {
    private e actionListener;
    private c adapter;
    private ListView lvSelect;
    private TextView tvCancel;
    private TextView tvEnter;

    class a extends f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            OTASelectDialog.access$000(OTASelectDialog.this);
            OTASelectDialog.this.dismiss();
        }
    }

    class b extends f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            OTASelectDialog.this.dismiss();
        }
    }

    class c extends BaseAdapter {
        c() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return 0;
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
            if (view != null) {
                return view;
            }
            View viewInflate = LayoutInflater.from(OTASelectDialog.this.getContext()).inflate(R.layout.item_ota_select, (ViewGroup) null);
            d dVar = OTASelectDialog.this.new d();
            dVar.f54887a = (ImageView) viewInflate.findViewById(R.id.iv_icon);
            dVar.f54888b = (TextView) viewInflate.findViewById(R.id.tv_name);
            dVar.f54889c = (TextView) viewInflate.findViewById(R.id.tv_version);
            dVar.f54890d = (TextView) viewInflate.findViewById(R.id.tv_size);
            viewInflate.setTag(dVar);
            return viewInflate;
        }
    }

    class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f54887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f54888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f54889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f54890d;

        d() {
        }
    }

    public interface e {
    }

    public OTASelectDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
        super(virtualDialogLayer);
    }

    static /* synthetic */ e access$000(OTASelectDialog oTASelectDialog) {
        oTASelectDialog.getClass();
        return null;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public boolean dismissOnPxcDisconnect() {
        return true;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogLayoutId() {
        return R.layout.dialog_ota_select;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogWidth() {
        return (int) getResources().getDimension(R.dimen.x972);
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public boolean initBySelf() {
        return true;
    }

    public void initSize(int i7) {
        if (i7 > 3) {
            i7 = 3;
        }
        int dimension = (int) ((getResources().getDimension(R.dimen.x240) * i7) + (getResources().getDimension(R.dimen.x144) * 2.0f));
        View viewInflate = LayoutInflater.from(getContext()).inflate(getDialogLayoutId(), (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getDialogWidth(), dimension);
        layoutParams.gravity = 17;
        addView(viewInflate, layoutParams);
        initView();
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void initView() {
        this.lvSelect = (ListView) findViewById(R.id.lv_select);
        this.tvCancel = (TextView) findViewById(R.id.tv_cancel);
        this.tvEnter = (TextView) findViewById(R.id.tv_enter);
        this.tvCancel.setOnClickListener(new a());
        this.tvEnter.setOnClickListener(new b());
        c cVar = new c();
        this.adapter = cVar;
        this.lvSelect.setAdapter((ListAdapter) cVar);
    }

    public void setActionListener(e eVar) {
    }
}
