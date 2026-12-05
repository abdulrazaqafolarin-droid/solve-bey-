package cn.jiguang.e;

import cn.jiguang.ar.u;
import cn.jiguang.internal.JConstants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class g<T> {
    public static String a = "cn.jpush.preferences.v2";
    String b;
    String c;
    T d;
    boolean e;
    boolean f;

    public static class a {

        /* JADX INFO: renamed from: cn.jiguang.e.g$a$a, reason: collision with other inner class name */
        public static class C0018a {
            public static g<Long> a() {
                return new g("cn.jiguang.sdk.user.profile", "key_uid_e", 0L).aY().aZ();
            }

            public static g<Long> b() {
                return new g("cn.jiguang.sdk.user.profile", "key_uid", 0L).aY();
            }

            public static g<String> c() {
                return new g("cn.jiguang.sdk.user.profile", "key_rid_e", "").aY().aZ();
            }

            public static g<String> d() {
                return new g("cn.jiguang.sdk.user.profile", "key_rid", "").aY();
            }
        }
    }

    public g(String str, String str2, T t) {
        this.b = str;
        this.c = str2;
        if (t == null) {
            throw new IllegalArgumentException("default value can not be null");
        }
        this.d = t;
    }

    public static g<Long> A() {
        return new g<>("cn.jpush.android.user.profile", "net_conn_req", 0L);
    }

    public static g<Long> B() {
        return new g<>("cn.jpush.android.user.profile", "net_conn_count", 0L);
    }

    public static g<Long> C() {
        return new g<>("cn.jpush.android.user.profile", "net_conn_res", 0L);
    }

    public static g<Long> D() {
        return new g<>("cn.jpush.android.user.profile", "net_day_time", 0L);
    }

    public static g<Long> E() {
        return new g("cn.jpush.android.user.profile", "tcp_boot_timestamp", 0L).aY();
    }

    public static g<Long> F() {
        return new g("cn.jpush.android.user.profile", "tcp_report_boot_timestamp", 0L).aY();
    }

    public static g<Long> G() {
        return new g("cn.jpush.android.user.profile", "tcp_time_report_time", 0L).aY();
    }

    public static g<Integer> H() {
        return new g("cn.jpush.android.user.cold_start_main", "cs_cnt", 0).aY();
    }

    public static g<Integer> I() {
        return new g("cn.jpush.android.user.cold_start", "sub_cs_cnt", 0).aY();
    }

    public static g<Integer> J() {
        return new g("cn.jpush.android.user.cold_start", "sub_cs_decr_cnt", 0).aY();
    }

    public static g<Long> K() {
        return new g("cn.jpush.android.user.cold_start", "main_start_id", 0L).aY();
    }

    public static g<Boolean> L() {
        return new g<>("cn.jiguang.sdk.user.profile", "tcp_login", Boolean.FALSE);
    }

    public static g<Boolean> M() {
        return new g<>("cn.jiguang.sdk.user.profile", "report_state", Boolean.FALSE);
    }

    public static g<Long> N() {
        return new g("cn.jiguang.sdk.user.profile", "key_uid_e", 0L).aY().aZ();
    }

    public static g<String> O() {
        return new g("cn.jiguang.sdk.user.profile", "key_rid_e", "").aY().aZ();
    }

    public static g<Long> P() {
        return new g("cn.jiguang.sdk.user.profile", "key_rid_time", 0L).aY();
    }

    public static g<String> Q() {
        return new g("cn.jiguang.sdk.user.profile", "key_ww", "").aY().aZ();
    }

    public static g<String> R() {
        return new g("cn.jiguang.sdk.user.profile", "key_pwd", "").aY();
    }

    public static g<Integer> S() {
        return new g("cn.jiguang.sdk.user.profile", "idc", -1).aY();
    }

    public static g<Long> T() {
        return new g<>("cn.jiguang.sdk.user.profile", "login_local_time", -1L);
    }

    public static g<Long> U() {
        return new g<>("cn.jiguang.sdk.user.profile", "login_server_time", -1L);
    }

    public static g<Long> V() {
        return new g<>("cn.jiguang.sdk.user.profile", "sync_auth", -1L);
    }

    public static g<String> W() {
        return new g("cn.jiguang.sdk.user.profile", "key_c", "").aY();
    }

    public static g<String> X() {
        return new g<>("cn.jiguang.sdk.reg_finger.profile", "reg_n_rule", "");
    }

    public static g<Integer> Y() {
        return new g<>("cn.jiguang.sdk.reg_finger.profile", "reg_new", 0);
    }

    public static g<Boolean> Z() {
        return new g<>("cn.jpush.android.user.profile", "exception_switch", Boolean.FALSE);
    }

    public static g<String> a() {
        return new g("cn.jpush.android.user.profile", "devcie_id_generated", "").aY();
    }

    public static g<Long> aA() {
        return new g<>("cn.jpush.preferences.v2.rid", "next_rid", -1L);
    }

    public static g<Integer> aB() {
        return new g<>("cn.jpush.preferences.v2.rid", "seq_id", -1);
    }

    public static g<String> aC() {
        return new g("cn.jiguang.sdk.address", "ips_in_last_good_sis", "").aZ();
    }

    public static g<String> aD() {
        return new g("cn.jiguang.sdk.address", "ssl_ips_in_last_good_sis", "").aZ();
    }

    public static g<Boolean> aE() {
        return new g<>("cn.jiguang.sdk.address", "udp_data_report", Boolean.FALSE);
    }

    public static g<Long> aF() {
        return new g<>("cn.jiguang.sdk.address", "sis_last_update", 0L);
    }

    public static g<Long> aG() {
        return new g<>("cn.jiguang.sdk.address", "last_sis_report_time", 0L);
    }

    public static g<String> aH() {
        return new g("cn.jiguang.sdk.address", "default_sis_ips", "").aZ();
    }

    public static g<String> aI() {
        return new g("cn.jiguang.sdk.address", "default_conn", "").aZ();
    }

    public static g<String> aJ() {
        return new g("cn.jiguang.sdk.address", "default_conn_srv", "").aZ();
    }

    public static g<String> aK() {
        return new g("cn.jiguang.sdk.address", "tcp_report", "").aY().aZ();
    }

    public static g<String> aL() {
        return new g<>("PrefsFile", "key", "");
    }

    public static g<Integer> aM() {
        return new g("internal_debug", "log_enable", 0).aY();
    }

    public static g<Integer> aN() {
        return new g("internal_debug", "cmd_print_log", 0).aY();
    }

    public static g<Long> aO() {
        return new g("internal_debug", "expire", 0L).aY();
    }

    public static g<Integer> aP() {
        return new g("internal_debug", "delay_upload", 0).aY();
    }

    public static g<Long> aQ() {
        return new g<>("internal_debug", "sentry_time", 0L);
    }

    public static g<Boolean> aR() {
        return new g<>("internal_debug", "sentry_sample_switch", Boolean.FALSE);
    }

    public static g<Boolean> aS() {
        return new g<>("internal_debug", "net_m_switch", Boolean.TRUE);
    }

    public static g<String> aT() {
        return new g<>("cn.jiguang.sdk.device", "di_ml", "");
    }

    public static g<String> aU() {
        return new g<>("cn.jiguang.sdk.device", "di_mft", "");
    }

    public static g<String> aV() {
        return new g<>("cn.jiguang.sdk.device", "di_rm", "");
    }

    public static g<String> aW() {
        return new g("cn.jiguang.sdk.device", "de_info", "").aZ();
    }

    public static g<String> aX() {
        return new g("cn.jiguang.sdk.device", "loc_info", "").aZ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public g<T> aY() {
        this.e = true;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public g<T> aZ() {
        this.f = true;
        return this;
    }

    public static g<String> aa() {
        return new g<>("cn.jiguang.sdk.user.set.profile", "option_channel", "");
    }

    public static g<String> ab() {
        return new g<>("cn.jiguang.sdk.user.set.profile", "analytics_account_id", "");
    }

    public static g<Boolean> ac() {
        return new g<>("cn.jiguang.sdk.user.set.profile", "is_ups_register", Boolean.TRUE);
    }

    public static g<Long> ad() {
        return new g<>("Push_Page_Config", "css", 0L);
    }

    public static g<Long> ae() {
        return new g<>("Push_Page_Config", "cse", 0L);
    }

    public static g<Long> af() {
        return new g<>("Push_Page_Config", "last_pause", -1L);
    }

    public static g<String> ag() {
        return new g<>("Push_Page_Config", "session_id", "");
    }

    public static g<String> ah() {
        return new g("cn.jiguang.sdk.report", "report_urls", "").aZ();
    }

    public static g<String> ai() {
        return new g("cn.jiguang.sdk.report", "report_sis_urls", "").aZ();
    }

    public static g<Long> aj() {
        return new g<>("cn.jiguang.sdk.report", "last_update_report_urls", 0L);
    }

    public static g<Long> ak() {
        return new g<>("cn.jiguang.sdk.report", "report_urls_ttl_millis", Long.valueOf(JConstants.HOUR));
    }

    public static g<Integer> al() {
        return new g(a, "sp_sdk_version", 0).aY();
    }

    public static g<String> am() {
        return new g(a, "sdk_version", "").aY();
    }

    public static g<Long> an() {
        return new g<>(a, "first_init", 0L);
    }

    public static g<Long> ao() {
        return new g<>(a, "exception_report_mill", 0L);
    }

    public static g<Long> ap() {
        return new g<>(a, "lbs_delay", 0L);
    }

    public static g<Boolean> aq() {
        return new g<>(a, "jcore_lbs_enable", Boolean.TRUE);
    }

    public static g<Boolean> ar() {
        return new g<>("cn.jpush.android.user.profile", "is_tcp_close", Boolean.FALSE);
    }

    public static g<Integer> as() {
        return new g("cn.jpush.android.user.profile", "jpush_register_code", -1).aY();
    }

    public static g<String> at() {
        return new g<>(a, "device_config_appkey_n", "");
    }

    public static g<String> au() {
        return new g<>(a, "device_config_appkey", "");
    }

    public static g<String> av() {
        return new g<>(a, "i_new", "");
    }

    public static g<String> aw() {
        return new g<>(a, "push_udid", "");
    }

    public static g<String> ax() {
        return new g<>(a, "last_connection_type", "");
    }

    public static g<String> ay() {
        return new g(a, "sis_report_history", "").aZ();
    }

    public static g<Boolean> az() {
        return new g("internal_debug", "cmd_export_log", Boolean.FALSE).aY();
    }

    public static g<String> b() {
        return new g("cn.jpush.android.user.profile", "devcie_id_generated_n", "").aY();
    }

    public static g<Boolean> c() {
        return new g<>("cn.jpush.android.user.profile", "anr_switch", Boolean.FALSE);
    }

    public static g<Boolean> d() {
        return new g("cn.jpush.android.user.profile", "notify_mssl_verify", Boolean.FALSE).aY();
    }

    public static g<String> e() {
        return new g("cn.jpush.android.user.profile", "cid_desc_data", "").aY();
    }

    public static g<Long> f() {
        return new g<>("cn.jpush.android.user.profile", "ex_report_time", 0L);
    }

    public static g<Long> g() {
        return new g<>("cn.jpush.android.user.profile", "net_data_report_time", 0L);
    }

    public static g<Boolean> h() {
        return new g<>("cn.jpush.android.user.profile", "enable_auto_wakeup", Boolean.TRUE);
    }

    public static g<Boolean> i() {
        return new g<>("cn.jpush.android.user.profile", "enable_ci", Boolean.FALSE);
    }

    public static g<Boolean> j() {
        return new g<>("cn.jpush.android.user.profile", "enable_dynamicload", Boolean.TRUE);
    }

    public static g<Boolean> k() {
        return new g<>("cn.jpush.android.user.profile", "enable_appterminate", Boolean.TRUE);
    }

    public static g<Boolean> l() {
        return new g<>("cn.jpush.android.user.profile", "re_k_e_v2", Boolean.TRUE);
    }

    public static g<Boolean> m() {
        return new g<>("cn.jpush.android.user.profile", "connect_tcp_key_encrypt", Boolean.TRUE);
    }

    public static g<Boolean> n() {
        return new g<>("cn.jpush.android.user.profile", "use_connect_tcp_ssl", Boolean.FALSE);
    }

    public static g<Boolean> o() {
        return new g<>("cn.jpush.android.user.profile", "use_report_tcp_time_switch", Boolean.TRUE);
    }

    public static g<Boolean> p() {
        return new g<>("cn.jpush.android.user.profile", "count_switch", Boolean.TRUE);
    }

    public static g<Boolean> q() {
        return new g<>("cn.jpush.android.user.profile", "android_tcpreport_switch", Boolean.TRUE);
    }

    public static g<Boolean> r() {
        return new g<>("cn.jpush.android.user.profile", "tcp_exception_report_switch", Boolean.FALSE);
    }

    public static g<Boolean> s() {
        return new g<>("cn.jpush.android.user.profile", "net_length_switch", Boolean.FALSE);
    }

    public static g<Long> t() {
        return new g<>("cn.jpush.android.user.profile", "net_count_threshold", Long.valueOf(cn.jiguang.ah.c.b));
    }

    public static g<Long> u() {
        return new g<>("cn.jpush.android.user.profile", "net_length_threshold", Long.valueOf(cn.jiguang.ah.c.a));
    }

    public static g<Long> v() {
        return new g<>("cn.jpush.android.user.profile", "net_conn_count_threshold", Long.valueOf(cn.jiguang.ah.c.d));
    }

    public static g<Long> w() {
        return new g<>("cn.jpush.android.user.profile", "net_conn_length_threshold", Long.valueOf(cn.jiguang.ah.c.c));
    }

    public static g<Long> x() {
        return new g<>("cn.jpush.android.user.profile", "net_req", 0L);
    }

    public static g<Long> y() {
        return new g<>("cn.jpush.android.user.profile", "net_count", 0L);
    }

    public static g<Long> z() {
        return new g<>("cn.jpush.android.user.profile", "net_res", 0L);
    }

    public static g<Long> c(String str) {
        return new g<>("cn.jiguang.sdk.address", "dns_last_update_" + str, 0L);
    }

    public static g<String> d(String str) {
        return new g("cn.jiguang.sdk.address", "srv_" + str, "").aZ();
    }

    public static g<Long> e(String str) {
        return new g<>("cn.jiguang.sdk.address", "srv_last_update_" + str, 0L);
    }

    public static g<String> f(String str) {
        return new g("IpInfos", str, "").aZ();
    }

    public static g<String> g(String str) {
        return new g("IpInfos", u.d(str), "").aZ();
    }

    public static g<Integer> h(String str) {
        return new g<>("netinfo", str, 0);
    }

    public g<T> i(String str) {
        this.b = str;
        return this;
    }

    public g<T> j(String str) {
        this.c = str;
        return this;
    }

    public static g<String> b(String str) {
        return new g("cn.jiguang.sdk.address", "dns_" + str, "").aZ();
    }

    public static g<String> c(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("last_good_conn");
        sb.append(z ? "_V4" : "_V6");
        return new g("cn.jiguang.sdk.address", sb.toString(), "").aZ();
    }

    public static g<String> d(boolean z) {
        return new g("cn.jiguang.sdk.address", z ? "default_https_report" : "default_http_report", "").aY().aZ();
    }

    public g<T> a(T t) {
        this.d = t;
        return this;
    }

    public static g<String> a(String str) {
        return new g<>("cn.jpush.android.user.profile", "sdk_version_" + str, "");
    }

    public static g<String> b(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("last_good_sis_address");
        sb.append(z ? "_V4" : "_V6");
        return new g("cn.jiguang.sdk.address", sb.toString(), "").aZ();
    }

    public static g<String> a(boolean z) {
        return new g("cn.jiguang.sdk.address", z ? "default_https_report" : "default_http_report", "").aY().aZ();
    }
}
