package m2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.common.httpapi.model.AcquireRightModel;
import net.easyconn.carman.common.httpapi.model.GetDeviceFunctionModel;
import net.easyconn.carman.common.httpapi.model.OrederListModel;
import net.easyconn.carman.common.httpapi.response.AcquireRightResponse;
import net.easyconn.carman.common.httpapi.response.GetDeviceFunctionResponse;
import net.easyconn.carman.common.httpapi.response.OrderListResponse;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {

    class a implements net.easyconn.carman.common.g {
        a() {
        }

        @Override // net.easyconn.carman.common.g
        public void a(int i7, String str) {
            d.this.m(i7, str);
        }

        @Override // net.easyconn.carman.common.g
        public void b(OrderListResponse orderListResponse, String str) {
            n5.c cVar = new n5.c();
            cVar.setOredeListModel(d.this.f(new ArrayList(), orderListResponse.oredeListModel));
            d.this.k(cVar, str);
        }

        @Override // net.easyconn.carman.common.g
        public void c(GetDeviceFunctionResponse getDeviceFunctionResponse, String str) {
            n5.b bVar = new n5.b();
            bVar.a(d.this.e(new ArrayList(), getDeviceFunctionResponse.function_list));
            d.this.j(bVar, str);
        }

        @Override // net.easyconn.carman.common.g
        public void d(AcquireRightResponse acquireRightResponse, String str) {
            n5.a aVar = new n5.a();
            if (acquireRightResponse != null) {
                List<AcquireRightModel> list = acquireRightResponse.function_list;
                aVar.f53615b = d.this.d(new ArrayList(), list);
            }
            d.this.l(aVar, str);
        }

        @Override // net.easyconn.carman.common.g
        public void f(AcquireRightResponse acquireRightResponse, String str) {
            n5.a aVar = new n5.a();
            List<AcquireRightModel> list = acquireRightResponse.function_list;
            aVar.f53615b = d.this.d(new ArrayList(), list);
            d.this.h(aVar, str);
        }

        @Override // net.easyconn.carman.common.g
        public void onError(int i7, String str) {
            if (i7 != 0) {
                d.this.i(i7, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List d(List list, List list2) {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            AcquireRightModel acquireRightModel = (AcquireRightModel) it.next();
            m5.a aVar = new m5.a();
            aVar.f53556c = acquireRightModel.binding_status;
            aVar.f53557d = acquireRightModel.expired_date;
            aVar.f53555b = acquireRightModel.function_code;
            aVar.f53554a = acquireRightModel.function_id;
            list.add(aVar);
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List e(List list, List list2) {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            GetDeviceFunctionModel getDeviceFunctionModel = (GetDeviceFunctionModel) it.next();
            m5.c cVar = new m5.c();
            cVar.f53559b = getDeviceFunctionModel.function_code;
            cVar.f53558a = getDeviceFunctionModel.function_id;
            cVar.f53560c = getDeviceFunctionModel.biding_status;
            list.add(cVar);
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List f(List list, List list2) {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            OrederListModel orederListModel = (OrederListModel) it.next();
            OrederListModel orederListModel2 = new OrederListModel();
            orederListModel2.function_id = orederListModel.function_id;
            orederListModel2.id = orederListModel.id;
            orederListModel2.platform = orederListModel.platform;
            orederListModel2.platform_order_id = orederListModel.platform_order_id;
            orederListModel2.renew_date = orederListModel.renew_date;
            orederListModel2.product_id = orederListModel.product_id;
            list.add(orederListModel2);
        }
        return list;
    }

    public net.easyconn.carman.common.g g() {
        return new a();
    }

    public abstract void h(n5.a aVar, String str);

    public abstract void i(int i7, String str);

    public abstract void j(n5.b bVar, String str);

    public abstract void k(n5.c cVar, String str);

    public abstract void l(n5.a aVar, String str);

    public abstract void m(int i7, String str);
}
