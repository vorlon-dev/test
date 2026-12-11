package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.MenuItem;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.firebase.C0618a;
import io.flutter.plugins.firebase.analytics.Constants;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r55 implements dk2, me2, InterfaceC2404k8, InterfaceC1541hq, InterfaceC2356j8, zr0, ew0, InterfaceC0460b6, mg2, ij2, t15 {

    /* JADX INFO: renamed from: c */
    public static r55 f14595c;

    /* JADX INFO: renamed from: d */
    public static final hb1 f14596d = new hb1(1);

    /* JADX INFO: renamed from: e */
    public static final Object f14597e = new Object();

    /* JADX INFO: renamed from: f */
    public static final ae6 f14598f = new ae6();

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14599a;

    /* JADX INFO: renamed from: b */
    public Object f14600b;

    public r55(int i) {
        pk2 pk2Var;
        this.f14599a = i;
        switch (i) {
            case 6:
                this.f14600b = new AtomicLong();
                break;
            case 10:
                this.f14600b = pd6.m8856b(zn4.f20650b);
                break;
            case 17:
                this.f14600b = new tj3[3];
                break;
            case 23:
                this.f14600b = new LinkedHashMap();
                break;
            default:
                nh3 nh3Var = nh3.f11159c;
                try {
                    pk2Var = (pk2) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    pk2Var = f14596d;
                }
                pk2[] pk2VarArr = {hb1.f6478b, pk2Var};
                og2 og2Var = new og2();
                og2Var.f11809a = pk2VarArr;
                Charset charset = ly1.f10266a;
                this.f14600b = og2Var;
                break;
        }
    }

    /* JADX INFO: renamed from: l */
    public static String m9454l(Bundle bundle, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put(Constants.PARAMETERS, jSONObject2);
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: q */
    public static synchronized r55 m9455q(Context context) {
        r55 r55Var;
        Context applicationContext = context.getApplicationContext();
        synchronized (r55.class) {
            r55Var = f14595c;
            if (r55Var == null) {
                r55Var = new r55(applicationContext);
                f14595c = r55Var;
            }
        }
        return r55Var;
        return r55Var;
    }

    /* JADX INFO: renamed from: t */
    public static void m9456t(String str, yd6 yd6Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").format(new Date(yd6Var.f19619b / 1000000)));
        sb.append(": logging error [");
        we6 we6Var = yd6Var.f19621d;
        if (we6Var == null) {
            C0522cg.m1953m("cannot request log site information prior to postProcess()");
            return;
        }
        rl5.m9570G(1, we6Var, sb);
        sb.append("]: ");
        sb.append(str);
        System.err.println(sb);
        System.err.flush();
    }

    @Override // p000.InterfaceC1541hq
    /* JADX INFO: renamed from: a */
    public void mo4443a(sb0 sb0Var) {
        this.f14600b = sb0Var;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Registered Firebase Analytics event receiver for breadcrumbs", null);
        }
    }

    @Override // p000.me2
    /* JADX INFO: renamed from: b */
    public void mo4527b() {
        ((AtomicLong) this.f14600b).getAndAdd(1L);
    }

    @Override // p000.dk2
    /* JADX INFO: renamed from: c */
    public void mo3127c(kj2 kj2Var, boolean z) {
        C2993xa c2993xa;
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) this.f14600b;
        kj2 kj2VarMo3340k = kj2Var.mo3340k();
        int i = 0;
        boolean z2 = kj2VarMo3340k != kj2Var;
        if (z2) {
            kj2Var = kj2VarMo3340k;
        }
        C2993xa[] c2993xaArr = layoutInflaterFactory2C3039ya.f19523a0;
        int length = c2993xaArr != null ? c2993xaArr.length : 0;
        while (true) {
            if (i < length) {
                c2993xa = c2993xaArr[i];
                if (c2993xa != null && c2993xa.f18820h == kj2Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                c2993xa = null;
                break;
            }
        }
        if (c2993xa != null) {
            if (!z2) {
                layoutInflaterFactory2C3039ya.m11563t(c2993xa, z);
            } else {
                layoutInflaterFactory2C3039ya.m11561r(c2993xa.f18813a, c2993xa, kj2VarMo3340k);
                layoutInflaterFactory2C3039ya.m11563t(c2993xa, true);
            }
        }
    }

    @Override // p000.InterfaceC0460b6
    /* JADX INFO: renamed from: d */
    public void mo1332d(Object obj) {
        C0010a6 c0010a6 = (C0010a6) obj;
        q71 q71Var = (q71) this.f14600b;
        m71 m71Var = (m71) q71Var.f13917E.pollFirst();
        if (m71Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = m71Var.f10388a;
        int i = m71Var.f10389b;
        t61 t61VarM1692g = q71Var.f13930c.m1692g(str);
        if (t61VarM1692g != null) {
            t61VarM1692g.onActivityResult(i, c0010a6.f104a, c0010a6.f105b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    /* JADX INFO: renamed from: e */
    public void m9457e(xl2... xl2VarArr) {
        for (xl2 xl2Var : xl2VarArr) {
            int i = xl2Var.f19049a;
            int i2 = xl2Var.f19050b;
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f14600b;
            Integer numValueOf = Integer.valueOf(i);
            Object treeMap = linkedHashMap.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                linkedHashMap.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i2))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i2)) + " with " + xl2Var);
            }
            treeMap2.put(Integer.valueOf(i2), xl2Var);
        }
    }

    @Override // p000.ij2
    /* JADX INFO: renamed from: f */
    public void mo3956f(kj2 kj2Var) {
        Toolbar toolbar = (Toolbar) this.f14600b;
        C2643p5 c2643p5 = toolbar.f594a.f549I;
        if (c2643p5 == null || !c2643p5.m8738k()) {
            Iterator it = toolbar.f592V.f13492b.iterator();
            while (it.hasNext()) {
                ((j71) ((fk2) it.next())).f8242a.m9148t(kj2Var);
            }
        }
        gr3 gr3Var = toolbar.f606g0;
        if (gr3Var != null) {
            gr3Var.mo3956f(kj2Var);
        }
    }

    @Override // p000.dk2
    /* JADX INFO: renamed from: g */
    public boolean mo3128g(kj2 kj2Var) {
        Window.Callback callback;
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) this.f14600b;
        if (kj2Var != kj2Var.mo3340k() || !layoutInflaterFactory2C3039ya.f19517U || (callback = layoutInflaterFactory2C3039ya.f19497A.getCallback()) == null || layoutInflaterFactory2C3039ya.f19528f0) {
            return true;
        }
        callback.onMenuOpened(108, kj2Var);
        return true;
    }

    @Override // p000.th3
    public Object get() {
        switch (this.f14599a) {
            case 13:
                C0618a c0618a = (C0618a) ((kl5) this.f14600b).f9339b;
                e21.Companion.getClass();
                c0618a.getClass();
                ky3 ky3Var = ky3.f9539a;
                return ky3.m7003a(c0618a);
            default:
                return new gy3((ry3) ((sh3) this.f14600b).get());
        }
    }

    /* JADX INFO: renamed from: h */
    public void m9458h(StringBuilder sb, Iterator it) {
        d22 d22Var = (d22) this.f14600b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(d22.m2859c(entry.getKey()));
            sb.append("=");
            sb.append(d22.m2859c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) d22Var.f3392a);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(d22.m2859c(entry2.getKey()));
                sb.append("=");
                sb.append(d22.m2859c(entry2.getValue()));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public b64 m9459i() {
        return (b64) ((e64) this.f14600b).m3322c();
    }

    /* JADX INFO: renamed from: j */
    public void m9460j(tj3 tj3Var) {
        int i = 0;
        while (i < 3) {
            tj3[] tj3VarArr = (tj3[]) this.f14600b;
            tj3 tj3Var2 = tj3VarArr[i];
            tj3VarArr[i] = tj3Var;
            i++;
            tj3Var = tj3Var2;
        }
    }

    @Override // p000.ij2
    /* JADX INFO: renamed from: k */
    public boolean mo3961k(kj2 kj2Var, MenuItem menuItem) {
        return false;
    }

    @Override // p000.InterfaceC2356j8
    /* JADX INFO: renamed from: m */
    public void mo4444m(Bundle bundle) {
        ((C1470g8) ((InterfaceC1430f8) this.f14600b)).m4070a("clx", io.flutter.plugins.firebase.crashlytics.Constants.FIREBASE_APPLICATION_EXCEPTION, bundle);
    }

    /* JADX INFO: renamed from: n */
    public void m9461n(boolean z) {
        eg2 eg2Var = (eg2) this.f14600b;
        eg2Var.f4343Z.m11322j(eg2Var.f4322E, z);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003c  */
    /* JADX INFO: renamed from: o */
    public void m9462o(b64 b64Var) {
        Object objM3322c;
        Object obj;
        b64Var.getClass();
        e64 e64Var = (e64) this.f14600b;
        do {
            objM3322c = e64Var.m3322c();
            obj = (b64) objM3322c;
            if ((obj instanceof cl3) || nz1.m7903b(obj, zn4.f20650b)) {
                obj = b64Var;
            } else if (obj instanceof if0) {
                if (b64Var.f1357a > ((if0) obj).f1357a) {
                    obj = b64Var;
                }
            } else if (!(obj instanceof uz0)) {
                if (obj instanceof xt2) {
                    C0522cg.m1953m("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    return;
                } else {
                    C0522cg.m1945e();
                    return;
                }
            }
            po5 po5Var = yk3.f19809c;
            if (objM3322c == null) {
                objM3322c = po5Var;
            }
            if (obj == null) {
                obj = po5Var;
            }
        } while (!e64Var.m3323d(objM3322c, obj));
    }

    @Override // p000.InterfaceC2404k8
    public void onEvent(String str, Bundle bundle) {
        sb0 sb0Var = (sb0) this.f14600b;
        if (sb0Var != null) {
            try {
                String str2 = "$A$:" + m9454l(bundle, str);
                tb0 tb0Var = sb0Var.f15318a;
                tb0Var.f16015p.f5782a.m3048e(new qb0(tb0Var, System.currentTimeMillis() - tb0Var.f16003d, str2));
            } catch (JSONException unused) {
                Log.w("FirebaseCrashlytics", "Unable to serialize Firebase Analytics event to breadcrumb.", null);
            }
        }
    }

    @Override // p000.zr0
    public void onGreatestScrollPercentageIncreased(int i, Bundle bundle) {
        try {
            ((zk1) this.f14600b).onGreatestScrollPercentageIncreased(i, bundle);
        } catch (RemoteException unused) {
            Log.e("EngagementSigsCallbkRmt", "RemoteException during IEngagementSignalsCallback transaction");
        }
    }

    @Override // p000.zr0
    public void onSessionEnded(boolean z, Bundle bundle) {
        try {
            ((zk1) this.f14600b).onSessionEnded(z, bundle);
        } catch (RemoteException unused) {
            Log.e("EngagementSigsCallbkRmt", "RemoteException during IEngagementSignalsCallback transaction");
        }
    }

    @Override // p000.zr0
    public void onVerticalScrollEvent(boolean z, Bundle bundle) {
        try {
            ((zk1) this.f14600b).onVerticalScrollEvent(z, bundle);
        } catch (RemoteException unused) {
            Log.e("EngagementSigsCallbkRmt", "RemoteException during IEngagementSignalsCallback transaction");
        }
    }

    /* JADX INFO: renamed from: p */
    public void m9463p(int i, Object obj, wt3 wt3Var) {
        c10 c10Var = (c10) this.f14600b;
        c10Var.m1741B(i, 3);
        wt3Var.mo9545d((AbstractC2817t1) obj, c10Var.f1938a);
        c10Var.m1741B(i, 4);
    }

    /* JADX INFO: renamed from: r */
    public synchronized void m9464r() {
        q64 q64Var = (q64) this.f14600b;
        ReentrantLock reentrantLock = q64Var.f13901a;
        reentrantLock.lock();
        try {
            q64Var.f13902b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    public synchronized bm0 m9465s() {
        bm0 bm0VarM1526C;
        f55 f55Var = (f55) this.f14600b;
        synchronized (f55Var) {
            bm0VarM1526C = bm0.m1526C((zd6) ((xd6) f55Var.f4841b).m6825d());
        }
        return bm0VarM1526C;
    }

    public String toString() {
        switch (this.f14599a) {
            case 15:
                StringBuilder sb = new StringBuilder();
                String[] strArr = (String[]) this.f14600b;
                int length = strArr.length / 2;
                for (int i = 0; i < length; i++) {
                    int i2 = i * 2;
                    String str = null;
                    sb.append((i2 < 0 || i2 >= strArr.length) ? null : strArr[i2]);
                    sb.append(": ");
                    int i3 = i2 + 1;
                    if (i3 >= 0 && i3 < strArr.length) {
                        str = strArr[i3];
                    }
                    sb.append(str);
                    sb.append("\n");
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // p000.u15
    /* JADX INFO: renamed from: a */
    public Object mo2137a() {
        return this.f14600b;
    }

    public r55(C2635p c2635p, w82 w82Var) {
        this.f14599a = 29;
        this.f14600b = c2635p;
    }

    public /* synthetic */ r55(Object obj, int i) {
        this.f14599a = i;
        this.f14600b = obj;
    }

    public r55(Context context) {
        String strM9060e;
        this.f14599a = 0;
        q64 q64VarM9055a = q64.m9055a(context);
        this.f14600b = q64VarM9055a;
        q64VarM9055a.m9057b();
        String strM9060e2 = q64VarM9055a.m9060e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strM9060e2) || (strM9060e = q64VarM9055a.m9060e(q64.m9056f("googleSignInOptions", strM9060e2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.m2030i(strM9060e);
        } catch (JSONException unused) {
        }
    }

    public r55(ay4 ay4Var) {
        this.f14599a = 2;
        Context context = ay4Var.f1204a;
        String str = (String) ay4Var.f1205b;
        String str2 = (String) ay4Var.f1206c;
        if (str != null) {
            Context applicationContext = context.getApplicationContext();
            if (str2 == null) {
                PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
            } else {
                applicationContext.getSharedPreferences(str2, 0).edit();
            }
            this.f14600b = (f55) ay4Var.f1211h;
            return;
        }
        C0522cg.m1952l("keysetName cannot be null");
        throw null;
    }

    public r55(c10 c10Var) {
        this.f14599a = 8;
        ly1.m7349a(c10Var, "output");
        this.f14600b = c10Var;
        c10Var.f1938a = this;
    }

    public r55(eg1 eg1Var) {
        this.f14599a = 15;
        ArrayList arrayList = eg1Var.f4309b;
        this.f14600b = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public /* synthetic */ r55(int i, boolean z) {
        this.f14599a = i;
    }
}
