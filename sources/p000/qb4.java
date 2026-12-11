package p000;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.Provider;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qb4 implements InterfaceC2356j8, bh6, Continuation, al5, dl5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14064a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ qb4 f14054b = new qb4(5);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ qb4 f14055c = new qb4(6);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ qb4 f14056d = new qb4(9);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ qb4 f14057e = new qb4(10);

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ qb4 f14058f = new qb4(11);

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ qb4 f14059v = new qb4(12);

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ qb4 f14060w = new qb4(13);

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ qb4 f14061x = new qb4(14);

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ qb4 f14062y = new qb4(15);

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ qb4 f14063z = new qb4(16);

    /* JADX INFO: renamed from: A */
    public static final /* synthetic */ qb4 f14042A = new qb4(17);

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ qb4 f14043B = new qb4(18);

    /* JADX INFO: renamed from: C */
    public static final /* synthetic */ qb4 f14044C = new qb4(19);

    /* JADX INFO: renamed from: D */
    public static final /* synthetic */ qb4 f14045D = new qb4(20);

    /* JADX INFO: renamed from: E */
    public static final /* synthetic */ qb4 f14046E = new qb4(21);

    /* JADX INFO: renamed from: F */
    public static final /* synthetic */ qb4 f14047F = new qb4(22);

    /* JADX INFO: renamed from: G */
    public static final /* synthetic */ qb4 f14048G = new qb4(24);

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ qb4 f14049H = new qb4(25);

    /* JADX INFO: renamed from: I */
    public static final /* synthetic */ qb4 f14050I = new qb4(26);

    /* JADX INFO: renamed from: J */
    public static final /* synthetic */ qb4 f14051J = new qb4(27);

    /* JADX INFO: renamed from: K */
    public static final /* synthetic */ qb4 f14052K = new qb4(28);

    /* JADX INFO: renamed from: L */
    public static final /* synthetic */ qb4 f14053L = new qb4(29);

    public /* synthetic */ qb4(int i) {
        this.f14064a = i;
    }

    @Override // p000.dl5
    /* JADX INFO: renamed from: a */
    public Object mo3130a(bm0 bm0Var, Class cls) throws GeneralSecurityException {
        if (cls == yk5.class) {
            return cls.cast(oq4.m8585Y(bm0Var, new dl4(22)));
        }
        nl5.m7797e("AeadConfigurationV1 can only create AEADs");
        return null;
    }

    @Override // p000.bh6
    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object mo1496d(String str, Provider provider) {
        return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
    }

    @Override // p000.InterfaceC2356j8
    /* JADX INFO: renamed from: m */
    public void mo4444m(Bundle bundle) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task task) throws IOException {
        switch (this.f14064a) {
            case 5:
                Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
                if (intent != null) {
                    return new u00(intent);
                }
                return null;
            default:
                if (task.isSuccessful()) {
                    return (Bundle) task.getResult();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(task.getException())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", task.getException());
        }
    }

    @Override // p000.al5
    /* JADX INFO: renamed from: zza */
    public Object mo12157zza() {
        switch (this.f14064a) {
            case 9:
                return new Boolean(((Boolean) nd5.f11109b.get()).booleanValue());
            case 10:
                List list = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(3600000L, 1, "measurement.app_uninstalled_additional_ad_id_cache_time").get();
            case 11:
                List list2 = tq5.f16389a;
                return (String) vd5.f17610b.get();
            case 12:
                List list3 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(50000L, 72, "measurement.upload.max_public_events_per_day").get()).longValue());
            case 13:
                List list4 = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(78, "measurement.upload.url", "https://app-measurement.com/a").get();
            case 14:
                List list5 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(600000L, 51, "measurement.sgtm.upload.retry_interval").get();
            case 15:
                List list6 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(1800000L, 41, "measurement.sgtm.batch.retry_interval").get();
            case 16:
                List list7 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(5L, 46, "measurement.sgtm.upload.batches_retrieval_limit").get()).longValue());
            case 17:
                List list8 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(240000L, 40, "measurement.sgtm.batch.long_queuing_threshold").get();
            case 18:
                List list9 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(3600000L, 65, "measurement.upload.interval").get();
            case 19:
                List list10 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(60000L, 27, "measurement.alarm_manager.minimum_interval").get();
            case 20:
                List list11 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(15000L, 64, "measurement.upload.initial_upload_delay_time").get();
            case 21:
                List list12 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(518400000L, 73, "measurement.upload.max_queue_time").get();
            case 22:
                List list13 = tq5.f16389a;
                zc5.f20439b.get();
                return (Long) bd5.f1463a.m1543T(5000L, 36, "measurement.service_client.idle_disconnect_millis").get();
            case 23:
            default:
                List list14 = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(80, "measurement.rb.attribution.user_properties", "_npa,npa|_fot,fot").get();
            case 24:
                List list15 = tq5.f16389a;
                xe5.f18922b.get();
                return (Long) ye5.f19634a.m1543T(-1L, 1, "measurement.test.cached_long_flag").get();
            case 25:
                List list16 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(50L, 21, "measurement.experiment.max_ids").get()).longValue());
            case 26:
                List list17 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(100L, 3, "measurement.max_bundles_per_iteration").get()).longValue());
            case 27:
                List list18 = tq5.f16389a;
                zc5.f20439b.get();
                return Integer.valueOf((int) ((Long) bd5.f1463a.m1543T(7L, 26, "measurement.rb.attribution.client.min_ad_services_version").get()).longValue());
            case 28:
                List list19 = tq5.f16389a;
                zc5.f20439b.get();
                return (String) bd5.f1463a.m1545V(56, "measurement.rb.attribution.uri_authority", "google-analytics.com").get();
        }
    }
}
