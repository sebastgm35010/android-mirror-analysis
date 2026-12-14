package net.easyconn.carman.common.dialog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public class CommonSelectDialog<T> extends VirtualBaseDialog {
    private static final String TAG = "CommonSelectDialog";

    @Nullable
    private CommonSelectDialog<T>.b mAdapter;

    @Nullable
    private List<T> mDatas;

    @Nullable
    private d mListener;

    @Nullable
    private RecyclerView vRecyclerView;

    @Nullable
    private TextView vTitle;

    private class b extends RecyclerView.Adapter {
        private b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(c cVar, int i7) {
            if (CommonSelectDialog.this.mDatas != null) {
                cVar.f54879f0.setText(CommonSelectDialog.this.mDatas.get(i7).toString());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c onCreateViewHolder(ViewGroup viewGroup, int i7) {
            CommonSelectDialog commonSelectDialog = CommonSelectDialog.this;
            return new c(LayoutInflater.from(commonSelectDialog.getContext()).inflate(R.layout.common_select_item, viewGroup, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (CommonSelectDialog.this.mDatas == null) {
                return 0;
            }
            return CommonSelectDialog.this.mDatas.size();
        }
    }

    private class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        TextView f54879f0;

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ CommonSelectDialog f54881b;

            a(CommonSelectDialog commonSelectDialog) {
                this.f54881b = commonSelectDialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (c.this.getAdapterPosition() != -1) {
                    CommonSelectDialog.access$200(CommonSelectDialog.this);
                }
            }
        }

        public c(View view) {
            super(view);
            this.f54879f0 = (TextView) view.findViewById(R.id.tv_text);
            view.setOnClickListener(new a(CommonSelectDialog.this));
        }
    }

    public interface d {
    }

    public CommonSelectDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
        super(virtualDialogLayer);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
    }

    static /* synthetic */ d access$200(CommonSelectDialog commonSelectDialog) {
        commonSelectDialog.getClass();
        return null;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogHeight() {
        return -2;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogLayoutId() {
        return R.layout.common_select_dialog;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void initView() {
        this.vTitle = (TextView) findViewById(R.id.tv_title);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.vRecyclerView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        CommonSelectDialog<T>.b bVar = new b();
        this.mAdapter = bVar;
        this.vRecyclerView.setAdapter(bVar);
    }

    public void setData(List<T> list) {
        this.mDatas = list;
        CommonSelectDialog<T>.b bVar = this.mAdapter;
        if (bVar != null) {
            bVar.notifyDataSetChanged();
        }
    }

    public void setListner(d dVar) {
    }

    public void setTitle(String str) {
        TextView textView = this.vTitle;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
