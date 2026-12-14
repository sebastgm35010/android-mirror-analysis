package h4;

import android.location.Location;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.util.Map;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class k0 extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private JSONObject f47843h;

    public k0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 66608;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        Location location;
        this.f47843h = new JSONObject();
        try {
            Map mapOnReceiveQueryGps = this.f57083g.onReceiveQueryGps();
            if (mapOnReceiveQueryGps == null || (location = (Location) mapOnReceiveQueryGps.get(EasyDriveProp.LOC)) == null) {
                this.f47843h.put("status", false);
            } else {
                this.f47843h.put("status", true);
                this.f47843h.put(EasyDriveProp.LIT, location.getLongitude());
                this.f47843h.put(EasyDriveProp.LAT, location.getLatitude());
                this.f47843h.put(DirectionsCriteria.ANNOTATION_SPEED, location.getSpeed());
                this.f47843h.put("altitude", location.getAltitude());
                this.f47843h.put("course", location.getBearing());
                this.f47843h.put("time", location.getTime());
                Object obj = "";
                this.f47843h.put("province", mapOnReceiveQueryGps.get("province") == null ? "" : mapOnReceiveQueryGps.get("province"));
                this.f47843h.put("city", mapOnReceiveQueryGps.get("city") == null ? "" : mapOnReceiveQueryGps.get("city"));
                this.f47843h.put("district", mapOnReceiveQueryGps.get("district") == null ? "" : mapOnReceiveQueryGps.get("district"));
                this.f47843h.put("road", mapOnReceiveQueryGps.get("road") == null ? "" : mapOnReceiveQueryGps.get("road"));
                this.f47843h.put("number", mapOnReceiveQueryGps.get("number") == null ? "" : mapOnReceiveQueryGps.get("number"));
                JSONObject jSONObject = this.f47843h;
                if (mapOnReceiveQueryGps.get("poiname") != null) {
                    obj = mapOnReceiveQueryGps.get("poiname");
                }
                jSONObject.put("poiname", obj);
            }
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        this.f57080d.j(this.f47843h.toString().getBytes());
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        JSONObject jSONObject = this.f47843h;
        sb.append(jSONObject == null ? "" : jSONObject.toString());
        return sb.toString();
    }
}
