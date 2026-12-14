package net.easyconn.carman.phone;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import c4.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import l2.i0;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.view.OnItemSingleClickListener;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.common.view.g;
import net.easyconn.carman.phone.adapter.PhoneSelectAdapter;
import net.easyconn.carman.phone.model.CustomContact;
import net.easyconn.carman.phone.model.PinyinBaseUnit;
import net.easyconn.carman.phone.model.PinyinUnit;
import net.easyconn.carman.phone.view.VerPhoneContactSideView;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class CustomContactFragment extends BaseFragment implements e, VerPhoneContactSideView.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Context f56484f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private LinearLayout f56485g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f56486h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f56487i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ListView f56488j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private PhoneSelectAdapter f56489k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private List f56490l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private List f56491m0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private TextView f56493o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private String f56494p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f56495q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private VerPhoneContactSideView f56496r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private TextView f56497s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private TextView f56498t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private EditText f56499u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private g f56500v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private LinearLayout f56501w0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f56492n0 = false;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    TextWatcher f56502x0 = new b();

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private f f56503y0 = new c();

    class a extends OnItemSingleClickListener {
        a() {
        }

        @Override // net.easyconn.carman.common.view.OnItemSingleClickListener
        public void onItemSingleClick(AdapterView adapterView, View view, int i7, long j7) {
            CustomContact customContact = (CustomContact) CustomContactFragment.this.f56490l0.get(i7);
            CustomContactFragment customContactFragment = CustomContactFragment.this;
            customContactFragment.R(customContact, customContactFragment.f56495q0);
            ((BaseActivity) CustomContactFragment.this.f56484f0).onBackPressed();
        }
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable.toString())) {
                CustomContactFragment.this.f56490l0.clear();
                CustomContactFragment.this.f56490l0.addAll(CustomContactFragment.this.f56491m0);
                CustomContactFragment.this.f56489k0.setKeywords("");
                CustomContactFragment.this.f56489k0.notifyDataSetChanged();
                return;
            }
            List listA = d.a(editable.toString(), CustomContactFragment.this.f56491m0);
            CustomContactFragment.this.f56490l0.clear();
            CustomContactFragment.this.f56490l0.addAll(listA);
            CustomContactFragment.this.f56489k0.setKeywords(editable.toString());
            CustomContactFragment.this.f56489k0.notifyDataSetChanged();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
            L.i("CustomContactFragment", "beforeTextChanged" + i7 + "---" + i8 + "---" + i9);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }
    }

    class c extends f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (view.getId() == R.id.ll_psc_back) {
                ((BaseActivity) CustomContactFragment.this.f56484f0).onBackPressed();
            }
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static ArrayList f56507a = new ArrayList();

        public static List a(String str, List list) {
            f56507a.clear();
            for (int i7 = 0; i7 < list.size(); i7++) {
                CustomContact customContact = (CustomContact) list.get(i7);
                if (customContact.getName().toLowerCase().contains(str.toLowerCase()) || customContact.l().contains(str)) {
                    f56507a.add(customContact);
                }
            }
            return f56507a;
        }
    }

    private void S(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.ll_psc_back);
        this.f56485g0 = linearLayout;
        linearLayout.setOnClickListener(this.f56503y0);
        this.f56486h0 = (TextView) view.findViewById(R.id.tv_psc_title);
        this.f56488j0 = (ListView) view.findViewById(R.id.lv_psc_contact);
        this.f56493o0 = (TextView) view.findViewById(R.id.tv_phone_slide_show);
        VerPhoneContactSideView verPhoneContactSideView = (VerPhoneContactSideView) view.findViewById(R.id.view_slide);
        this.f56496r0 = verPhoneContactSideView;
        verPhoneContactSideView.setTextView(this.f56493o0);
        this.f56496r0.setOnTouchingLetterChangedListener(this);
        this.f56496r0.setShow(true);
        TextView textView = (TextView) view.findViewById(R.id.tv_psc_save);
        this.f56487i0 = textView;
        textView.setOnClickListener(this.f56503y0);
        this.f56497s0 = (TextView) view.findViewById(R.id.tv_psc_size);
        EditText editText = (EditText) view.findViewById(R.id.et_search_contacts);
        this.f56499u0 = editText;
        editText.addTextChangedListener(this.f56502x0);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.ll_search);
        this.f56501w0 = linearLayout2;
        linearLayout2.setVisibility(8);
        this.f56498t0 = (TextView) view.findViewById(R.id.tv_no_contact);
        Bundle arguments = getArguments();
        this.f56494p0 = arguments.getString("number");
        this.f56495q0 = arguments.getInt("position");
        this.f56490l0 = new ArrayList();
        this.f56491m0 = new ArrayList();
        this.f56486h0.setText(getString(net.easyconn.carman.common.R.string.phone_custom_title_vip));
        PhoneSelectAdapter phoneSelectAdapter = new PhoneSelectAdapter(this.f56484f0, this.f56490l0);
        this.f56489k0 = phoneSelectAdapter;
        this.f56488j0.setAdapter((ListAdapter) phoneSelectAdapter);
        this.f56488j0.setSelector(new ColorDrawable(0));
        this.f56488j0.setOnItemClickListener(new a());
        g gVar = new g(this.f56484f0);
        this.f56500v0 = gVar;
        gVar.show();
        b4.c.f().n(this);
        b4.c.f().i(this.f56484f0);
    }

    private boolean U(HashMap map, CustomContact customContact) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            CustomContact customContact2 = (CustomContact) ((Map.Entry) it.next()).getValue();
            if (customContact2 != null && customContact2.l().equals(customContact.l())) {
                i0.b(this.f56484f0, net.easyconn.carman.common.R.string.contact_already_exists);
                return true;
            }
        }
        return false;
    }

    @Override // c4.e
    public void C(List list) {
        this.f56500v0.dismiss();
        if (list != null && list.size() > 0) {
            List list2 = this.f56490l0;
            if (list2 != null) {
                list2.clear();
            }
            this.f56490l0.addAll(list);
            this.f56491m0.addAll(list);
        }
        this.f56489k0.setKeywords("");
        this.f56489k0.notifyDataSetChanged();
    }

    public void R(CustomContact customContact, int i7) {
        if (customContact == null) {
            return;
        }
        HashMap map = (HashMap) SpUtil.readObject(this.f56484f0, "VIP_CONTACT");
        if (map == null) {
            map = new HashMap();
            map.put(Integer.valueOf(i7), customContact);
            SpUtil.saveObject(this.f56484f0, "VIP_CONTACT", map);
        } else {
            if (U(map, customContact)) {
                return;
            }
            map.put(Integer.valueOf(i7), customContact);
            SpUtil.saveObject(this.f56484f0, "VIP_CONTACT", map);
        }
        V(map);
    }

    public int T(String str) {
        List listF;
        List list = this.f56490l0;
        if (list == null || list.size() == 0 || TextUtils.isEmpty(str)) {
            return -1;
        }
        if (VerPhoneContactSideView.f56753m0[0].equals(str)) {
            return 0;
        }
        for (int i7 = 0; i7 < this.f56490l0.size(); i7++) {
            CustomContact customContact = (CustomContact) this.f56490l0.get(i7);
            if (!"-1".equals(str)) {
                if (!"#".equals(str)) {
                    List listM = customContact.m();
                    if (listM != null && listM.size() > 0 && (listF = ((PinyinUnit) listM.get(0)).f()) != null && listF.size() > 0 && ((PinyinBaseUnit) listF.get(0)).h().toLowerCase().startsWith(str.toLowerCase())) {
                        return i7;
                    }
                } else if (Character.isDigit(customContact.getName().charAt(0))) {
                    return i7;
                }
            }
        }
        return -1;
    }

    public void V(HashMap map) {
        e4.a.a((BaseActivity) getActivity()).b(map);
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "CustomContactFragment";
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        VerPhoneContactSideView verPhoneContactSideView = this.f56496r0;
        if (verPhoneContactSideView != null) {
            verPhoneContactSideView.invalidate();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentActivity activity = getActivity();
        this.f56484f0 = activity;
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.view_phone_select_contact, (ViewGroup) null);
        S(viewInflate);
        e4.g.h(this.mActivity);
        return viewInflate;
    }

    @Override // net.easyconn.carman.phone.view.VerPhoneContactSideView.a
    public void r(String str) {
        int iT = T(str);
        if (iT >= 0) {
            this.f56488j0.setSelection(iT);
        } else {
            this.f56496r0.setPartHighLight(-1);
        }
    }

    @Override // c4.e
    public void u() {
        this.f56500v0.dismiss();
        this.f56498t0.setVisibility(0);
        this.f56496r0.setShow(false);
    }
}
