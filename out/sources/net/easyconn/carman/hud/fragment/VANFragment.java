package net.easyconn.carman.hud.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import m3.a;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.hud.R;

/* JADX INFO: loaded from: classes7.dex */
public class VANFragment extends BaseFragment implements a.b {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final String f55508i0 = "VANFragment";

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final int f55509j0 = R.layout.fragment_van;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f55510f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private VANCardAdapter f55511g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private EditText f55512h0;

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return f55508i0;
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        a.b().c(this);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = viewGroup.getContext();
        a.b().a(this);
        View viewInflate = layoutInflater.inflate(f55509j0, viewGroup, false);
        this.f55511g0 = new VANCardAdapter(context, new ArrayList());
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.view_card_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(this.f55511g0);
        this.f55512h0 = (EditText) viewInflate.findViewById(R.id.packetLog);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f55510f0 = (TextView) view.findViewById(R.id.tv_title);
    }
}
