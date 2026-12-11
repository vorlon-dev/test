package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fh5 extends xj0 {

    /* JADX INFO: renamed from: b */
    public Boolean f5056b;

    /* JADX INFO: renamed from: c */
    public String f5057c;

    /* JADX INFO: renamed from: d */
    public vg5 f5058d;

    /* JADX INFO: renamed from: e */
    public Boolean f5059e;

    /* JADX INFO: renamed from: P */
    public final boolean m3620P(String str) {
        gu5.m4321k(((gu5) this.f19021a).f6173x);
        if (j46.m6261r0((String) tq5.f16409g1.m9898a(null), str) || j46.m6261r0((String) tq5.f16412h1.m9898a(null), str) || j46.m6261r0((String) tq5.f16415i1.m9898a(null), str)) {
            return true;
        }
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(this.f5058d.mo9001f(str, "gaia_collection_enabled"));
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m3621Q(String str) {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(this.f5058d.mo9001f(str, "measurement.event_sampling_enabled"));
    }

    /* JADX INFO: renamed from: R */
    public final boolean m3622R() {
        if (this.f5056b == null) {
            Boolean boolM3632b0 = m3632b0("app_measurement_lite");
            this.f5056b = boolM3632b0;
            if (boolM3632b0 == null) {
                this.f5056b = Boolean.FALSE;
            }
        }
        return this.f5056b.booleanValue() || !((gu5) this.f19021a).f6166b;
    }

    /* JADX INFO: renamed from: S */
    public final String m3623S(String str) {
        gu5 gu5Var = (gu5) this.f19021a;
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            lh0.m7228k(str2);
            return str2;
        } catch (ClassNotFoundException e) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12036b(e, "Could not find SystemProperties class");
            return "";
        } catch (IllegalAccessException e2) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12036b(e2, "Could not access SystemProperties.get()");
            return "";
        } catch (NoSuchMethodException e3) {
            cs5 cs5Var3 = gu5Var.f6170f;
            gu5.m4323m(cs5Var3);
            cs5Var3.f3248f.m12036b(e3, "Could not find SystemProperties.get() method");
            return "";
        } catch (InvocationTargetException e4) {
            cs5 cs5Var4 = gu5Var.f6170f;
            gu5.m4323m(cs5Var4);
            cs5Var4.f3248f.m12036b(e4, "SystemProperties.get() threw an exception");
            return "";
        }
    }

    /* JADX INFO: renamed from: T */
    public final int m3624T(String str, boolean z) {
        return Math.max(z ? Math.max(Math.min(m3628X(str, tq5.f16408g0), 500), 100) : 500, 256);
    }

    /* JADX INFO: renamed from: U */
    public final void m3625U() {
        ((gu5) this.f19021a).getClass();
    }

    /* JADX INFO: renamed from: V */
    public final String m3626V(String str, sq5 sq5Var) {
        return TextUtils.isEmpty(str) ? (String) sq5Var.m9898a(null) : (String) sq5Var.m9898a(this.f5058d.mo9001f(str, sq5Var.f15648a));
    }

    /* JADX INFO: renamed from: W */
    public final long m3627W(String str, sq5 sq5Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) sq5Var.m9898a(null)).longValue();
        }
        String strMo9001f = this.f5058d.mo9001f(str, sq5Var.f15648a);
        if (TextUtils.isEmpty(strMo9001f)) {
            return ((Long) sq5Var.m9898a(null)).longValue();
        }
        try {
            return ((Long) sq5Var.m9898a(Long.valueOf(Long.parseLong(strMo9001f)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) sq5Var.m9898a(null)).longValue();
        }
    }

    /* JADX INFO: renamed from: X */
    public final int m3628X(String str, sq5 sq5Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) sq5Var.m9898a(null)).intValue();
        }
        String strMo9001f = this.f5058d.mo9001f(str, sq5Var.f15648a);
        if (TextUtils.isEmpty(strMo9001f)) {
            return ((Integer) sq5Var.m9898a(null)).intValue();
        }
        try {
            return ((Integer) sq5Var.m9898a(Integer.valueOf(Integer.parseInt(strMo9001f)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) sq5Var.m9898a(null)).intValue();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final double m3629Y(String str, sq5 sq5Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) sq5Var.m9898a(null)).doubleValue();
        }
        String strMo9001f = this.f5058d.mo9001f(str, sq5Var.f15648a);
        if (TextUtils.isEmpty(strMo9001f)) {
            return ((Double) sq5Var.m9898a(null)).doubleValue();
        }
        try {
            return ((Double) sq5Var.m9898a(Double.valueOf(Double.parseDouble(strMo9001f)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) sq5Var.m9898a(null)).doubleValue();
        }
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m3630Z(String str, sq5 sq5Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) sq5Var.m9898a(null)).booleanValue();
        }
        String strMo9001f = this.f5058d.mo9001f(str, sq5Var.f15648a);
        return TextUtils.isEmpty(strMo9001f) ? ((Boolean) sq5Var.m9898a(null)).booleanValue() : ((Boolean) sq5Var.m9898a(Boolean.valueOf(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(strMo9001f)))).booleanValue();
    }

    /* JADX INFO: renamed from: a0 */
    public final Bundle m3631a0() {
        gu5 gu5Var = (gu5) this.f19021a;
        try {
            Context context = gu5Var.f6165a;
            Context context2 = gu5Var.f6165a;
            cs5 cs5Var = gu5Var.f6170f;
            if (context.getPackageManager() == null) {
                gu5.m4323m(cs5Var);
                cs5Var.f3248f.m12035a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoM11531a = cy4.m2831a(context2).m11531a(128, context2.getPackageName());
            if (applicationInfoM11531a != null) {
                return applicationInfoM11531a.metaData;
            }
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12036b(e, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final Boolean m3632b0(String str) {
        lh0.m7225h(str);
        Bundle bundleM3631a0 = m3631a0();
        if (bundleM3631a0 != null) {
            if (bundleM3631a0.containsKey(str)) {
                return Boolean.valueOf(bundleM3631a0.getBoolean(str));
            }
            return null;
        }
        cs5 cs5Var = ((gu5) this.f19021a).f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3248f.m12035a("Failed to load metadata: Metadata bundle is null");
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m3633c0() {
        ((gu5) this.f19021a).getClass();
        Boolean boolM3632b0 = m3632b0("firebase_analytics_collection_deactivated");
        return boolM3632b0 != null && boolM3632b0.booleanValue();
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m3634d0() {
        Boolean boolM3632b0 = m3632b0("google_analytics_automatic_screen_reporting_enabled");
        return boolM3632b0 == null || boolM3632b0.booleanValue();
    }

    /* JADX INFO: renamed from: e0 */
    public final pv5 m3635e0(String str, boolean z) {
        Object obj;
        lh0.m7225h(str);
        gu5 gu5Var = (gu5) this.f19021a;
        Bundle bundleM3631a0 = m3631a0();
        if (bundleM3631a0 == null) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleM3631a0.get(str);
        }
        pv5 pv5Var = pv5.UNINITIALIZED;
        if (obj == null) {
            return pv5Var;
        }
        if (Boolean.TRUE.equals(obj)) {
            return pv5.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return pv5.DENIED;
        }
        if (z && "eu_consent_policy".equals(obj)) {
            return pv5.POLICY;
        }
        cs5 cs5Var2 = gu5Var.f6170f;
        gu5.m4323m(cs5Var2);
        cs5Var2.f3251x.m12036b(str, "Invalid manifest metadata for");
        return pv5Var;
    }
}
