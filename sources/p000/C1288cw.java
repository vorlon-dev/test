package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import io.flutter.plugins.firebase.auth.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: cw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1288cw implements xk4 {

    /* JADX INFO: renamed from: a */
    public final kl5 f3273a;

    /* JADX INFO: renamed from: b */
    public final ConnectivityManager f3274b;

    /* JADX INFO: renamed from: c */
    public final Context f3275c;

    /* JADX INFO: renamed from: d */
    public final URL f3276d;

    /* JADX INFO: renamed from: e */
    public final dl4 f3277e;

    /* JADX INFO: renamed from: f */
    public final dl4 f3278f;

    /* JADX INFO: renamed from: g */
    public final int f3279g;

    public C1288cw(Context context, dl4 dl4Var, dl4 dl4Var2) {
        o22 o22Var = new o22();
        C3046yg c3046yg = C3046yg.f19657a;
        o22Var.m7944a(AbstractC2422ko.class, c3046yg);
        o22Var.m7944a(C1572ij.class, c3046yg);
        C1440fh c1440fh = C1440fh.f5035a;
        o22Var.m7944a(jc2.class, c1440fh);
        o22Var.m7944a(C2618ol.class, c1440fh);
        C3090zg c3090zg = C3090zg.f20490a;
        o22Var.m7944a(e00.class, c3090zg);
        o22Var.m7944a(C2368jj.class, c3090zg);
        C2999xg c2999xg = C2999xg.f18934a;
        o22Var.m7944a(AbstractC2693q8.class, c2999xg);
        o22Var.m7944a(C1483gj.class, c2999xg);
        C1388eh c1388eh = C1388eh.f4389a;
        o22Var.m7944a(vb2.class, c1388eh);
        o22Var.m7944a(C2568nl.class, c1388eh);
        C0024ah c0024ah = C0024ah.f304a;
        o22Var.m7944a(l40.class, c0024ah);
        o22Var.m7944a(C2417kj.class, c0024ah);
        C1315dh c1315dh = C1315dh.f3676a;
        o22Var.m7944a(pv0.class, c1315dh);
        o22Var.m7944a(C1485gl.class, c1315dh);
        C0523ch c0523ch = C0523ch.f2247a;
        o22Var.m7944a(ov0.class, c0523ch);
        o22Var.m7944a(C1445fl.class, c0523ch);
        C1481gh c1481gh = C1481gh.f5904a;
        o22Var.m7944a(ks2.class, c1481gh);
        o22Var.m7944a(C2707ql.class, c1481gh);
        C0479bh c0479bh = C0479bh.f1534a;
        o22Var.m7944a(su0.class, c0479bh);
        o22Var.m7944a(C1392el.class, c0479bh);
        o22Var.f11554d = true;
        this.f3273a = new kl5(o22Var, 16);
        this.f3275c = context;
        this.f3274b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f3276d = m2799b(C2383ju.f8698c);
        this.f3277e = dl4Var2;
        this.f3278f = dl4Var;
        this.f3279g = 130000;
    }

    /* JADX INFO: renamed from: b */
    public static URL m2799b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(n32.m7632h("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:34:0x0110  */
    /* JADX INFO: renamed from: a */
    public final C0527cl m2800a(C0527cl c0527cl) {
        int type;
        int subtype;
        HashMap map;
        String simOperator;
        NetworkInfo activeNetworkInfo = this.f3274b.getActiveNetworkInfo();
        C0483bl c0483blM1993c = c0527cl.m1993c();
        int i = Build.VERSION.SDK_INT;
        HashMap map2 = (HashMap) c0483blM1993c.f1614h;
        if (map2 == null) {
            C0522cg.m1953m("Property \"autoMetadata\" has not been set");
            return null;
        }
        map2.put("sdk-version", String.valueOf(i));
        c0483blM1993c.m1511a("model", Build.MODEL);
        c0483blM1993c.m1511a("hardware", Build.HARDWARE);
        c0483blM1993c.m1511a("device", Build.DEVICE);
        c0483blM1993c.m1511a("product", Build.PRODUCT);
        c0483blM1993c.m1511a("os-uild", Build.ID);
        c0483blM1993c.m1511a("manufacturer", Build.MANUFACTURER);
        c0483blM1993c.m1511a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map3 = (HashMap) c0483blM1993c.f1614h;
        if (map3 == null) {
            C0522cg.m1953m("Property \"autoMetadata\" has not been set");
            return null;
        }
        map3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = js2.f8671a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap map4 = (HashMap) c0483blM1993c.f1614h;
        if (map4 == null) {
            C0522cg.m1953m("Property \"autoMetadata\" has not been set");
            return null;
        }
        map4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = is2.f7513a;
                subtype = 100;
            } else if (((is2) is2.f7513a.get(subtype)) == null) {
            }
            map = (HashMap) c0483blM1993c.f1614h;
            if (map != null) {
                C0522cg.m1953m("Property \"autoMetadata\" has not been set");
                return null;
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            c0483blM1993c.m1511a("country", Locale.getDefault().getCountry());
            c0483blM1993c.m1511a("locale", Locale.getDefault().getLanguage());
            Context context = this.f3275c;
            simOperator = ((TelephonyManager) context.getSystemService(Constants.SIGN_IN_METHOD_PHONE)).getSimOperator();
            if (simOperator == null) {
                simOperator = "";
            }
            c0483blM1993c.m1511a("mcc_mnc", simOperator);
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                u30.m10306w(e, "CctTransportBackend", "Unable to find version code for package");
            }
            c0483blM1993c.m1511a("application_build", Integer.toString(i2));
            return c0483blM1993c.m1512b();
        }
        SparseArray sparseArray3 = is2.f7513a;
        subtype = 0;
        map = (HashMap) c0483blM1993c.f1614h;
        if (map != null) {
            C0522cg.m1953m("Property \"autoMetadata\" has not been set");
            return null;
        }
        map.put("mobile-subtype", String.valueOf(subtype));
        c0483blM1993c.m1511a("country", Locale.getDefault().getCountry());
        c0483blM1993c.m1511a("locale", Locale.getDefault().getLanguage());
        Context context2 = this.f3275c;
        simOperator = ((TelephonyManager) context2.getSystemService(Constants.SIGN_IN_METHOD_PHONE)).getSimOperator();
        if (simOperator == null) {
            simOperator = "";
        }
        c0483blM1993c.m1511a("mcc_mnc", simOperator);
        i2 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        c0483blM1993c.m1511a("application_build", Integer.toString(i2));
        return c0483blM1993c.m1512b();
    }
}
