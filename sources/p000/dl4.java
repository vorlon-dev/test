package p000;

import android.os.SystemClock;
import androidx.webkit.ProxyConfig;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import java.security.GeneralSecurityException;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.security.Signature;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dl4 implements bh6, ib5, mb5, h50, al5, a56, p46 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3798a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ dl4 f3788b = new dl4(8);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ dl4 f3789c = new dl4(9);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ dl4 f3790d = new dl4(10);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ dl4 f3791e = new dl4(11);

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ dl4 f3792f = new dl4(12);

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ dl4 f3793v = new dl4(13);

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ dl4 f3794w = new dl4(14);

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ dl4 f3795x = new dl4(15);

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ dl4 f3796y = new dl4(16);

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ dl4 f3797z = new dl4(17);

    /* JADX INFO: renamed from: A */
    public static final /* synthetic */ dl4 f3778A = new dl4(18);

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ dl4 f3779B = new dl4(19);

    /* JADX INFO: renamed from: C */
    public static final /* synthetic */ dl4 f3780C = new dl4(20);

    /* JADX INFO: renamed from: D */
    public static final /* synthetic */ dl4 f3781D = new dl4(21);

    /* JADX INFO: renamed from: E */
    public static final /* synthetic */ dl4 f3782E = new dl4(23);

    /* JADX INFO: renamed from: F */
    public static final /* synthetic */ dl4 f3783F = new dl4(24);

    /* JADX INFO: renamed from: G */
    public static final /* synthetic */ dl4 f3784G = new dl4(26);

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ dl4 f3785H = new dl4(27);

    /* JADX INFO: renamed from: I */
    public static final /* synthetic */ dl4 f3786I = new dl4(28);

    /* JADX INFO: renamed from: J */
    public static final /* synthetic */ dl4 f3787J = new dl4(29);

    public /* synthetic */ dl4(int i) {
        this.f3798a = i;
    }

    /* JADX INFO: renamed from: a */
    public long m3129a() {
        switch (this.f3798a) {
            case 1:
                return SystemClock.elapsedRealtime();
            default:
                return System.currentTimeMillis();
        }
    }

    @Override // p000.p46
    /* JADX INFO: renamed from: b */
    public Object mo1598b(dc0 dc0Var) {
        return xg6.m11297c((ho5) dc0Var);
    }

    @Override // p000.bh6
    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object mo1496d(String str, Provider provider) {
        switch (this.f3798a) {
            case 3:
                return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
            default:
                return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
        }
    }

    @Override // p000.a56
    /* JADX INFO: renamed from: e */
    public Object mo175e(em5 em5Var) throws GeneralSecurityException {
        dc0 dc0VarM3424a = em5Var.m3424a();
        if (dc0VarM3424a instanceof ho5) {
            return xg6.m11297c((ho5) dc0VarM3424a);
        }
        if (dc0VarM3424a instanceof zo5) {
            return b75.m1338c((zo5) dc0VarM3424a);
        }
        if (dc0VarM3424a instanceof hp5) {
            return bv5.m1661c((hp5) dc0VarM3424a);
        }
        if (dc0VarM3424a instanceof so5) {
            return lg6.m7200c((so5) dc0VarM3424a);
        }
        if (dc0VarM3424a instanceof np5) {
            np5 np5Var = (np5) dc0VarM3424a;
            e75 e75Var = np5Var.f11300l;
            v45 v45Var = np5Var.f11299k;
            if (!lt5.m7305d()) {
                return new b75(4, ((e75) v45Var.f17465b).m3329b(), e75Var.m3329b());
            }
            return new lt5(((e75) v45Var.f17465b).m3329b(), e75Var.m3329b(), lt5.m7304c().getProvider());
        }
        if (!(dc0VarM3424a instanceof qr5)) {
            if (dc0VarM3424a instanceof fr5) {
                return tu5.m10155c((fr5) dc0VarM3424a);
            }
            throw new GeneralSecurityException("Unknown key class: ".concat(String.valueOf(dc0VarM3424a.getClass())));
        }
        qr5 qr5Var = (qr5) dc0VarM3424a;
        e75 e75Var2 = qr5Var.f14362l;
        v45 v45Var2 = qr5Var.f14361k;
        if (!lt5.m7305d()) {
            return new b75(0, ((e75) v45Var2.f17465b).m3329b(), e75Var2.m3329b());
        }
        return new vu5(((e75) v45Var2.f17465b).m3329b(), e75Var2.m3329b(), lt5.m7304c().getProvider());
    }

    @Override // p000.h50
    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object mo146p(mj4 mj4Var) {
        return AnalyticsConnectorRegistrar.lambda$getComponents$0(mj4Var);
    }

    @Override // p000.al5
    /* JADX INFO: renamed from: zza */
    public Object mo12157zza() {
        switch (this.f3798a) {
            case 9:
                return new Boolean(((Boolean) ae5.f240a.get()).booleanValue());
            case 10:
                List list = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(14, "measurement.edpb.events_cached_in_no_data_mode", "_f,_v,_cmp").get();
            case 11:
                List list2 = tq5.f16389a;
                return (String) vd5.f17611c.get();
            case 12:
                List list3 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(10L, 74, "measurement.upload.max_realtime_events_per_day").get()).longValue());
            case 13:
                List list4 = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(44, "measurement.sgtm.service_upload_apps_list", "").get();
            case 14:
                List list5 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(21600000L, 52, "measurement.sgtm.upload.retry_max_wait").get();
            case 15:
                List list6 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(10L, 42, "measurement.sgtm.batch.retry_max_count").get()).longValue());
            case 16:
                List list7 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(1000L, 49, "measurement.sgtm.upload.min_delay_after_broadcast").get();
            case 17:
                List list8 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(43200000L, 63, "measurement.upload.backoff_period").get();
            case 18:
                List list9 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(1000L, 9, "measurement.upload.debug_upload_interval").get();
            case 19:
                List list10 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(604800000L, 34, "measurement.upload.refresh_blacklisted_config_interval").get();
            case 20:
                List list11 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(1800000L, 77, "measurement.upload.retry_time").get();
            case 21:
                List list12 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(4L, 17, "measurement.lifetimevalue.max_currency_tracked").get()).longValue());
            case 22:
            case 25:
            default:
                List list13 = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(59, "measurement.rb.attribution.query_parameters_to_remove", "").get();
            case 23:
                List list14 = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(7, "measurement.config.url_authority", "app-measurement.com").get();
            case 24:
                List list15 = tq5.f16389a;
                xe5.f18922b.get();
                bm0 bm0Var = ye5.f19634a;
                AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) bm0Var.f1636b;
                k26 k26Var = (k26) atomicReferenceArray.get(2);
                if (k26Var == null) {
                    x16 x16Var = new x16("measurement.test.double_flag", (a70) ((f55) bm0Var.f1637c).f4841b);
                    while (!atomicReferenceArray.compareAndSet(2, null, x16Var)) {
                        if (atomicReferenceArray.get(2) != null) {
                            k26Var = (k26) atomicReferenceArray.get(2);
                            k26Var.getClass();
                        }
                    }
                    k26Var = x16Var;
                }
                return (Double) k26Var.get();
            case 26:
                List list16 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(7200000L, 62, "measurement.redaction.app_instance_id.ttl").get();
            case 27:
                List list17 = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(60, "measurement.rb.attribution.uri_scheme", ProxyConfig.MATCH_HTTPS).get();
            case 28:
                List list18 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(3600000L, 12, "measurement.session.engagement_interval").get();
        }
    }

    @Override // p000.ib5
    public boolean zzb(Class cls) {
        return false;
    }

    @Override // p000.ib5
    public wb5 zzc(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public String mo12156zza() {
        return new JSONObject().toString();
    }
}
