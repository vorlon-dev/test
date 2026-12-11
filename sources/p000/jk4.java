package p000;

import android.graphics.Path;
import android.os.Bundle;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.internal.p012firebaseauthapi.C0535a;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.security.Provider;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class jk4 implements bh6, SuccessContinuation, OnFailureListener, al5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8538a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ jk4 f8528b = new jk4(5);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ jk4 f8529c = new jk4(9);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ jk4 f8530d = new jk4(10);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ jk4 f8531e = new jk4(12);

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ jk4 f8532f = new jk4(13);

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ jk4 f8533v = new jk4(14);

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ jk4 f8534w = new jk4(15);

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ jk4 f8535x = new jk4(16);

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ jk4 f8536y = new jk4(17);

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ jk4 f8537z = new jk4(18);

    /* JADX INFO: renamed from: A */
    public static final /* synthetic */ jk4 f8517A = new jk4(19);

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ jk4 f8518B = new jk4(20);

    /* JADX INFO: renamed from: C */
    public static final /* synthetic */ jk4 f8519C = new jk4(21);

    /* JADX INFO: renamed from: D */
    public static final /* synthetic */ jk4 f8520D = new jk4(22);

    /* JADX INFO: renamed from: E */
    public static final /* synthetic */ jk4 f8521E = new jk4(23);

    /* JADX INFO: renamed from: F */
    public static final /* synthetic */ jk4 f8522F = new jk4(24);

    /* JADX INFO: renamed from: G */
    public static final /* synthetic */ jk4 f8523G = new jk4(25);

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ jk4 f8524H = new jk4(26);

    /* JADX INFO: renamed from: I */
    public static final /* synthetic */ jk4 f8525I = new jk4(27);

    /* JADX INFO: renamed from: J */
    public static final /* synthetic */ jk4 f8526J = new jk4(28);

    /* JADX INFO: renamed from: K */
    public static final /* synthetic */ jk4 f8527K = new jk4(29);

    public /* synthetic */ jk4(int i) {
        this.f8538a = i;
    }

    /* JADX INFO: renamed from: a */
    public static Path m6538a(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return path;
    }

    /* JADX INFO: renamed from: c */
    public static final ma5 m6539c(long j, Object obj) {
        ma5 ma5Var = (ma5) mc5.m7459i(j, obj);
        if (((p85) ma5Var).f13257a) {
            return ma5Var;
        }
        int size = ma5Var.size();
        ma5 ma5VarZzg = ma5Var.zzg(size == 0 ? 10 : size + size);
        mc5.m7460j(obj, j, ma5VarZzg);
        return ma5VarZzg;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo6540b(CharSequence charSequence) {
        return false;
    }

    @Override // p000.bh6
    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object mo1496d(String str, Provider provider) {
        switch (this.f8538a) {
            case 3:
                return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
            default:
                return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        C0535a.f2444e.m11951c(n32.m7632h("SmsRetrieverClient failed to start: ", exc.getMessage()), new Object[0]);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i = qr3.f14350h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? Tasks.forResult(bundle) : Tasks.forResult(null);
    }

    @Override // p000.al5
    /* JADX INFO: renamed from: zza */
    public Object mo12157zza() {
        switch (this.f8538a) {
            case 9:
                return new Boolean(((Boolean) sd5.f15386a.get()).booleanValue());
            case 10:
                List list = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(4, "measurement.gbraid_campaign.campaign_params_triggering_info_update", "gclid,gbraid,gad_campaignid").get();
            case 11:
            default:
                List list2 = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(13, "measurement.rb.attribution.event_params", "value|currency").get();
            case 12:
                List list3 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(10000L, 68, "measurement.upload.max_conversions_per_day").get()).longValue());
            case 13:
                List list4 = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(16, "measurement.sgtm.google_signal.url", "https://app-measurement.com/s/d").get();
            case 14:
                List list5 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(86400000L, 29, "measurement.monitoring.sample_period_millis").get();
            case 15:
                List list6 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(21600000L, 43, "measurement.sgtm.batch.retry_max_wait").get();
            case 16:
                List list7 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(5000L, 50, "measurement.sgtm.upload.min_delay_after_startup").get();
            case 17:
                List list8 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(86400000L, 5, "measurement.config.cache_time").get();
            case 18:
                List list9 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(10000L, 33, "measurement.upload.realtime_upload_interval").get();
            case 19:
                List list10 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(86400000L, 53, "measurement.upload.stale_data_deletion_interval").get();
            case 20:
                List list11 = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(8, "measurement.config.url_scheme", ProxyConfig.MATCH_HTTPS).get();
            case 21:
                List list12 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(605000L, 15, "measurement.upload.google_signal_max_queue_time").get();
            case 22:
                List list13 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(1000L, 38, "measurement.service_client.reconnect_millis").get();
            case 23:
                List list14 = tq5.f16389a;
                xe5.f18922b.get();
                return (String) ye5.f19634a.m1545V(5, "measurement.test.string_flag", "---").get();
            case 24:
                List list15 = tq5.f16389a;
                xe5.f18922b.get();
                return Integer.valueOf((int) ((Long) ye5.f19634a.m1543T(-2L, 3, "measurement.test.int_flag").get()).longValue());
            case 25:
                List list16 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(27L, 23, "measurement.upload.max_item_scoped_custom_parameters").get()).longValue());
            case 26:
                List list17 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(604800000L, 61, "measurement.sdk.attribution.cache.ttl").get();
            case 27:
                List list18 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(1L, 18, "measurement.dma_consent.max_daily_dcu_realtime_events").get()).longValue());
            case 28:
                List list19 = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(58, "measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion").get();
        }
    }
}
