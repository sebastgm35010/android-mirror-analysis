package net.easyconn.carman.common.httpapi.response;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class RemindTimeResponse implements Serializable {
    private List<Configs> configs;

    public class Configs {
        private String id;
        private String is_active;
        private String remind_day;
        private String remind_time;
        private String route_direct;
        private String user_id;

        public Configs() {
        }

        public String getId() {
            return this.id;
        }

        public String getIs_active() {
            return this.is_active;
        }

        public String getRemind_day() {
            return this.remind_day;
        }

        public String getRemind_time() {
            return this.remind_time;
        }

        public String getRoute_direct() {
            return this.route_direct;
        }

        public String getUser_id() {
            return this.user_id;
        }

        public void setId(String str) {
            this.id = str;
        }

        public void setIs_active(String str) {
            this.is_active = str;
        }

        public void setRemind_day(String str) {
            this.remind_day = str;
        }

        public void setRemind_time(String str) {
            this.remind_time = str;
        }

        public void setRoute_direct(String str) {
            this.route_direct = str;
        }

        public void setUser_id(String str) {
            this.user_id = str;
        }

        public String toString() {
            return "Configs{id='" + this.id + "', user_id='" + this.user_id + "', remind_time='" + this.remind_time + "', remind_day='" + this.remind_day + "', route_direct='" + this.route_direct + "', is_active='" + this.is_active + "'}";
        }
    }

    public List<Configs> getConfigs() {
        return this.configs;
    }

    public void setConfigs(List<Configs> list) {
        this.configs = list;
    }

    public String toString() {
        return "RemindTimeResponse{configs=" + this.configs + '}';
    }
}
