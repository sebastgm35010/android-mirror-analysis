package net.easyconn.carman.adapter;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.base.mirror.h;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.i1;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.t2;
import net.easyconn.carman.utils.DrivingModeUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.WebViewCaseUtils;
import u3.g;
import v3.b1;

/* JADX INFO: loaded from: classes7.dex */
public class BrowseCardAdapter extends RecyclerView.Adapter<BrowseCardHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f53801b;

    protected class BrowseCardHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        ViewGroup f53802f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        ImageView f53803g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        TextView f53804h0;

        BrowseCardHolder(final View view) {
            super(view);
            this.f53802f0 = (ViewGroup) view.findViewById(R.id.cl_icon_bg);
            this.f53803g0 = (ImageView) view.findViewById(R.id.iv_icon);
            this.f53804h0 = (TextView) view.findViewById(R.id.tv_text);
            view.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f53864b.b(view, view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(View view, View view2) {
            a aVar = (a) BrowseCardAdapter.this.f53801b.get(getBindingAdapterPosition());
            boolean zIsMvWebView = WebViewCaseUtils.isMvWebView(aVar.f53808c);
            if (DrivingModeUtils.isDrivingMOde(view.getContext()) && zIsMvWebView) {
                if (view.getContext() instanceof Activity) {
                    Toast.makeText(view.getContext(), view.getContext().getString(net.easyconn.carman.common.R.string.forbid_in_driving), 0).show();
                    return;
                } else {
                    v.j(view.getContext().getString(net.easyconn.carman.common.R.string.forbid_in_driving));
                    return;
                }
            }
            Bundle bundle = new Bundle();
            t2.b().k(aVar.f53808c);
            bundle.putString("url", aVar.f53808c);
            if (h.f().k() instanceof b1) {
                L.d("BrowseCardAdapter", "TOP LAYER IS WEBVIEWLAYER");
            } else {
                h.f().b(new b1(), bundle);
            }
            if (t2.b().c() != null) {
                Iterator it = t2.b().d().iterator();
                while (it.hasNext()) {
                    ((g) it.next()).k();
                }
                t2.b().c().c(false);
            }
            i1.onAction(h2.a.BROWSE_OPEN_APP, aVar.f53808c);
            h0.k(x.a()).m().C0("start browse web", MusicPlayerStatusManager.isOriginalPlaying());
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Bitmap f53806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f53807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f53808c;
    }

    public BrowseCardAdapter(List list) {
        this.f53801b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(BrowseCardHolder browseCardHolder, int i7) {
        a aVar = (a) this.f53801b.get(i7);
        browseCardHolder.f53803g0.setImageBitmap(aVar.f53806a);
        browseCardHolder.f53804h0.setText(aVar.f53807b);
        TextView textView = browseCardHolder.f53804h0;
        textView.setTextColor(textView.getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_t12));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(browseCardHolder.f53804h0.getContext().getColor(net.easyconn.carman.theme.dark.R.color.c_b6));
        gradientDrawable.setShape(1);
        browseCardHolder.f53802f0.setBackground(gradientDrawable);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public BrowseCardHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return new BrowseCardHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_browse_card, viewGroup, false));
    }

    public void d(List list) {
        this.f53801b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f53801b.size();
    }
}
