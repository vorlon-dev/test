package p000;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: g8 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1470g8 implements InterfaceC1430f8 {

    /* JADX INFO: renamed from: c */
    public static volatile C1470g8 f5678c;

    /* JADX INFO: renamed from: a */
    public final AppMeasurementSdk f5679a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f5680b;

    public C1470g8(AppMeasurementSdk appMeasurementSdk) {
        lh0.m7228k(appMeasurementSdk);
        this.f5679a = appMeasurementSdk;
        this.f5680b = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final void m4070a(String str, String str2, Bundle bundle) {
        if (vl5.f17758c.contains(str) || vl5.f17757b.contains(str2)) {
            return;
        }
        um3 um3Var = vl5.f17759d;
        int i = um3Var.f17081d;
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            boolean zContainsKey = bundle.containsKey((String) um3Var.get(i3));
            i3++;
            if (zContainsKey) {
                return;
            }
        }
        if ("_cmp".equals(str2)) {
            if (vl5.f17758c.contains(str)) {
                return;
            }
            um3 um3Var2 = vl5.f17759d;
            int i4 = um3Var2.f17081d;
            while (i2 < i4) {
                boolean zContainsKey2 = bundle.containsKey((String) um3Var2.get(i2));
                i2++;
                if (zContainsKey2) {
                    return;
                }
            }
            int iHashCode = str.hashCode();
            if (iHashCode != 101200) {
                if (iHashCode != 101230) {
                    if (iHashCode != 3142703 || !str.equals("fiam")) {
                        return;
                    } else {
                        bundle.putString("_cis", "fiam_integration");
                    }
                } else if (!str.equals("fdl")) {
                    return;
                } else {
                    bundle.putString("_cis", "fdl_integration");
                }
            } else if (!str.equals("fcm")) {
                return;
            } else {
                bundle.putString("_cis", "fcm_integration");
            }
        }
        if ("clx".equals(str) && Constants.FIREBASE_APPLICATION_EXCEPTION.equals(str2)) {
            bundle.putLong("_r", 1L);
        }
        this.f5679a.logEvent(str, str2, bundle);
    }

    /* JADX INFO: renamed from: b */
    public final jg1 m4071b(kx4 kx4Var, String str) {
        InterfaceC2870ue m75Var;
        if (!vl5.f17758c.contains(str)) {
            boolean zIsEmpty = str.isEmpty();
            ConcurrentHashMap concurrentHashMap = this.f5680b;
            if (zIsEmpty || !concurrentHashMap.containsKey(str) || concurrentHashMap.get(str) == null) {
                boolean zEquals = "fiam".equals(str);
                AppMeasurementSdk appMeasurementSdk = this.f5679a;
                if (zEquals) {
                    m75Var = new wx4(appMeasurementSdk, kx4Var);
                } else {
                    m75Var = "clx".equals(str) ? new m75(appMeasurementSdk, kx4Var) : null;
                }
                if (m75Var != null) {
                    concurrentHashMap.put(str, m75Var);
                    return new jg1(8);
                }
            }
        }
        return null;
    }
}
