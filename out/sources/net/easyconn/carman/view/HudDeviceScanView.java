package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Map;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.recycler.RecyclerAdapter;
import net.easyconn.carman.common.recycler.RecyclerViewHolder;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class HudDeviceScanView extends RecyclerView {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Map f57910f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private c f57911g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private b f57912h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f57913i0;

    public interface b {
        void a();

        void b(IDevice iDevice);
    }

    private class c extends RecyclerAdapter {

        class a extends net.easyconn.carman.common.view.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f57915b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ RecyclerViewHolder f57916f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            final /* synthetic */ IDevice f57917g0;

            a(int i7, RecyclerViewHolder recyclerViewHolder, IDevice iDevice) {
                this.f57915b = i7;
                this.f57916f0 = recyclerViewHolder;
                this.f57917g0 = iDevice;
            }

            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view) {
                if (HudDeviceScanView.this.f57913i0 != -1) {
                    if (HudDeviceScanView.this.f57913i0 == this.f57915b) {
                        l2.e.b(HudDeviceScanView.this.getContext(), R.string.this_ble_connecting);
                        return;
                    } else {
                        l2.e.b(HudDeviceScanView.this.getContext(), R.string.other_ble_connecting);
                        return;
                    }
                }
                this.f57916f0.e(net.easyconn.server.R.id.tv_connecting, 0);
                HudDeviceScanView.this.f57913i0 = this.f57915b;
                if (HudDeviceScanView.this.f57912h0 != null) {
                    HudDeviceScanView.this.f57912h0.b(this.f57917g0);
                }
            }
        }

        private c() {
        }

        @Override // net.easyconn.carman.common.recycler.RecyclerAdapter
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void c(RecyclerViewHolder recyclerViewHolder, IDevice iDevice, int i7) {
            recyclerViewHolder.d(net.easyconn.server.R.id.tv_name, iDevice.f53952g0);
            recyclerViewHolder.d(net.easyconn.server.R.id.tv_address, iDevice.a());
            recyclerViewHolder.e(net.easyconn.server.R.id.tv_connecting, HudDeviceScanView.this.f57913i0 == i7 ? 0 : 8);
            recyclerViewHolder.c(net.easyconn.server.R.id.view_item_root, new a(i7, recyclerViewHolder, iDevice));
        }
    }

    public HudDeviceScanView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void k() {
        this.f57910f0.clear();
        this.f57911g0.b();
    }

    public boolean l() {
        return this.f57911g0.getItemCount() <= 0;
    }

    public void m() {
        this.f57911g0.notifyDataSetChanged();
        this.f57913i0 = -1;
    }

    public synchronized void n(IDevice iDevice, boolean z6) {
        try {
            String str = iDevice.f53955j0;
            if (str != null && str.length() > 0) {
                IDevice iDevice2 = (IDevice) this.f57910f0.put(iDevice.f53955j0, iDevice);
                L.d("HudDeviceScanView", "onScanDevice() put: " + iDevice2 + " autoConnect: " + z6);
                if (iDevice2 == null) {
                    this.f57911g0.a(iDevice);
                    int itemCount = this.f57911g0.getItemCount() - 1;
                    if (itemCount >= 0) {
                        if (z6) {
                            int i7 = this.f57913i0;
                            if (i7 != -1) {
                                this.f57911g0.notifyItemChanged(i7);
                            }
                            this.f57913i0 = itemCount;
                        }
                        this.f57911g0.notifyItemInserted(itemCount);
                    }
                } else {
                    int iD = this.f57911g0.d(iDevice);
                    if (iD > 0) {
                        if (z6) {
                            int i8 = this.f57913i0;
                            if (i8 != -1) {
                                this.f57911g0.notifyItemChanged(i8);
                            }
                            this.f57913i0 = iD;
                        }
                        this.f57911g0.notifyItemChanged(iD);
                    }
                }
                b bVar = this.f57912h0;
                if (bVar != null) {
                    bVar.a();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setActionListener(b bVar) {
        this.f57912h0 = bVar;
    }

    public HudDeviceScanView(@NonNull Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f57910f0 = new HashMap();
        this.f57913i0 = -1;
        setLayoutManager(new LinearLayoutManager(context));
        c cVar = new c();
        this.f57911g0 = cVar;
        cVar.g(net.easyconn.server.R.layout.fragment_scan_device_item);
        setAdapter(this.f57911g0);
    }
}
