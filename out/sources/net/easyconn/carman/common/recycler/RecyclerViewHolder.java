package net.easyconn.carman.common.recycler;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public class RecyclerViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private SparseArray f55065f0;

    private RecyclerViewHolder(View view) {
        super(view);
        this.f55065f0 = new SparseArray();
    }

    static RecyclerViewHolder a(Context context, ViewGroup viewGroup, int i7) {
        return new RecyclerViewHolder(LayoutInflater.from(context).inflate(i7, viewGroup, false));
    }

    static RecyclerViewHolder b(View view) {
        return new RecyclerViewHolder(view);
    }

    private View getView(int i7) {
        View view = (View) this.f55065f0.get(i7);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.itemView.findViewById(i7);
        this.f55065f0.put(i7, viewFindViewById);
        return viewFindViewById;
    }

    public void c(int i7, View.OnClickListener onClickListener) {
        getView(i7).setOnClickListener(onClickListener);
    }

    public void d(int i7, String str) {
        ((TextView) getView(i7)).setText(str);
    }

    public void e(int i7, int i8) {
        getView(i7).setVisibility(i8);
    }
}
