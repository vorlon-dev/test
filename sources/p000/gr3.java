package p000;

import android.content.ClipDescription;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.Result;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gr3 implements dk2, t70, a23, InterfaceC0460b6, fw0, uy1, om3, OnCompleteListener, ij2, jv4, InterfaceC2925vn, q35 {

    /* JADX INFO: renamed from: c */
    public static gr3 f6093c;

    /* JADX INFO: renamed from: d */
    public static final hr3 f6094d = new hr3(0, false, false, 0, 0);

    /* JADX INFO: renamed from: e */
    public static final int[] f6095e = {0, 9, 11, 1114111};

    /* JADX INFO: renamed from: f */
    public static final int[] f6096f = {0, 1114111};

    /* JADX INFO: renamed from: v */
    public static final dl4 f6097v = new dl4(6);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6098a;

    /* JADX INFO: renamed from: b */
    public Object f6099b;

    public gr3(int i, byte b) {
        Handler handler;
        Handler handlerM8767c;
        this.f6098a = i;
        switch (i) {
            case 2:
                int i2 = q85.f13994a;
                this.f6099b = new v45(new ib5[]{sn5.f15609f, f6097v}, 3);
                return;
            case 9:
                Looper mainLooper = Looper.getMainLooper();
                if (Build.VERSION.SDK_INT < 28) {
                    try {
                        handler = (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(mainLooper, null, Boolean.TRUE);
                    } catch (IllegalAccessException e) {
                        e = e;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                    } catch (InstantiationException e2) {
                        e = e2;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                    } catch (NoSuchMethodException e3) {
                        e = e3;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                    } catch (InvocationTargetException e4) {
                        Throwable cause = e4.getCause();
                        if (cause instanceof RuntimeException) {
                            throw ((RuntimeException) cause);
                        }
                        if (cause instanceof Error) {
                            throw ((Error) cause);
                        }
                        qg1.m9205m(cause);
                        throw null;
                    }
                    handlerM8767c = handler;
                    break;
                } else {
                    handlerM8767c = p80.m8767c(mainLooper);
                }
                this.f6099b = handlerM8767c;
                return;
            case 12:
                this.f6099b = null;
                return;
            default:
                a10 a10Var = new a10();
                a10Var.f24e = new kx1[10];
                a10Var.f21b = 0;
                a10Var.f23d = 2;
                this.f6099b = a10Var;
                m4293v(5);
                return;
        }
    }

    /* JADX INFO: renamed from: u */
    public static synchronized gr3 m4280u() {
        try {
            if (f6093c == null) {
                f6093c = new gr3((char) 0, 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6093c;
    }

    /* JADX INFO: renamed from: A */
    public void m4281A(fl2 fl2Var, byte[] bArr) {
        ha3.m4460c();
        try {
            String str = "/" + ((h23) this.f6099b).f6302h.f15523b;
            if (bArr != null) {
                ((h23) this.f6099b).f6309o = true;
                str = str + "?" + C2840tn.f16285e.m10072c(bArr);
            }
            synchronized (((h23) this.f6099b).f6306l.f5557v) {
                g23.m3993a(((h23) this.f6099b).f6306l, fl2Var, str);
            }
            ha3.f6472a.getClass();
        } catch (Throwable th) {
            try {
                ha3.f6472a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.om3
    /* JADX INFO: renamed from: a */
    public boolean mo4282a() {
        return ((mh2) this.f6099b).m7479a();
    }

    @Override // p000.InterfaceC2925vn
    /* JADX INFO: renamed from: b */
    public void mo4283b(n60 n60Var) {
        ((fe1) this.f6099b).mo3602b(n60Var);
    }

    @Override // p000.dk2
    /* JADX INFO: renamed from: c */
    public void mo3127c(kj2 kj2Var, boolean z) {
        if (kj2Var instanceof e84) {
            ((e84) kj2Var).f4148A.mo3340k().m6831c(false);
        }
        dk2 dk2Var = ((C2643p5) this.f6099b).f13156e;
        if (dk2Var != null) {
            dk2Var.mo3127c(kj2Var, z);
        }
    }

    @Override // p000.InterfaceC0460b6
    /* JADX INFO: renamed from: d */
    public void mo1332d(Object obj) {
        Map map = (Map) obj;
        q71 q71Var = (q71) this.f6099b;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        m71 m71Var = (m71) q71Var.f13917E.pollFirst();
        if (m71Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = m71Var.f10388a;
        int i2 = m71Var.f10389b;
        t61 t61VarM1692g = q71Var.f13930c.m1692g(str);
        if (t61VarM1692g != null) {
            t61VarM1692g.onRequestPermissionsResult(i2, strArr, iArr);
            return;
        }
        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
    }

    @Override // p000.uy1
    /* JADX INFO: renamed from: e */
    public void mo4284e(char c) {
        tx3.m10169G((C2757rs) this.f6099b, c);
    }

    @Override // p000.ij2
    /* JADX INFO: renamed from: f */
    public void mo3956f(kj2 kj2Var) {
        fj4 fj4Var = (fj4) this.f6099b;
        boolean zM476o = fj4Var.f5089a.f7248a.m476o();
        Window.Callback callback = fj4Var.f5090b;
        if (zM476o) {
            callback.onPanelClosed(108, kj2Var);
        } else if (callback.onPreparePanel(0, null, kj2Var)) {
            callback.onMenuOpened(108, kj2Var);
        }
    }

    @Override // p000.dk2
    /* JADX INFO: renamed from: g */
    public boolean mo3128g(kj2 kj2Var) {
        C2643p5 c2643p5 = (C2643p5) this.f6099b;
        if (kj2Var == c2643p5.f13154c) {
            return false;
        }
        ((e84) kj2Var).f4149B.getClass();
        dk2 dk2Var = c2643p5.f13156e;
        if (dk2Var != null) {
            return dk2Var.mo3128g(kj2Var);
        }
        return false;
    }

    @Override // p000.th3
    public Object get() {
        switch (this.f6098a) {
            case 14:
                return this.f6099b;
            default:
                return new yt3(Integer.valueOf(yt3.f20007d).intValue(), (Context) ((th3) this.f6099b).get(), "com.google.android.datatransport.events");
        }
    }

    @Override // p000.uy1
    /* JADX INFO: renamed from: h */
    public void mo4285h(String str) {
        str.getClass();
        C2757rs c2757rs = (C2757rs) this.f6099b;
        tx3.m10169G(c2757rs, 34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            String[] strArr = d74.f3498a;
            if (cCharAt < strArr.length && strArr[cCharAt] != null) {
                tx3.m10170H(c2757rs, str, i, i2);
                String str2 = strArr[cCharAt];
                str2.getClass();
                tx3.m10170H(c2757rs, str2, 0, str2.length());
                i = i2 + 1;
            }
        }
        tx3.m10170H(c2757rs, str, i, str.length());
        tx3.m10169G(c2757rs, 34);
    }

    @Override // p000.uy1
    /* JADX INFO: renamed from: i */
    public void mo4286i(String str) {
        str.getClass();
        tx3.m10170H((C2757rs) this.f6099b, str, 0, str.length());
    }

    @Override // p000.q35
    /* JADX INFO: renamed from: j */
    public void mo1823j(Bundle bundle) {
        z45 z45Var = (z45) this.f6099b;
        z45Var.f20314x.lock();
        try {
            z45Var.f20312v = n60.f10986f;
            z45Var.m11881j();
        } finally {
            z45Var.f20314x.unlock();
        }
    }

    @Override // p000.ij2
    /* JADX INFO: renamed from: k */
    public boolean mo3961k(kj2 kj2Var, MenuItem menuItem) {
        return false;
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: l */
    public void mo121l(Object obj) {
        f72 f72Var = (f72) obj;
        rm0 rm0Var = (rm0) this.f6099b;
        if (f72Var == null || !rm0Var.f14884f) {
            return;
        }
        View viewRequireView = rm0Var.requireView();
        if (viewRequireView.getParent() != null) {
            C0522cg.m1953m("DialogFragment can not be attached to a container view");
            return;
        }
        if (rm0Var.f14888y != null) {
            if (q71.m9101J(3)) {
                Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + rm0Var.f14888y);
            }
            rm0Var.f14888y.setContentView(viewRequireView);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m4287m(Object obj) {
        ((ArrayList) this.f6099b).add(obj);
    }

    @Override // p000.q35
    /* JADX INFO: renamed from: n */
    public void mo1825n(n60 n60Var) {
        z45 z45Var = (z45) this.f6099b;
        z45Var.f20314x.lock();
        try {
            z45Var.f20312v = n60Var;
            z45Var.m11881j();
        } finally {
            z45Var.f20314x.unlock();
        }
    }

    @Override // p000.q35
    /* JADX INFO: renamed from: o */
    public void mo1826o(int i) {
        z45 z45Var = (z45) this.f6099b;
        Lock lock = z45Var.f20314x;
        Lock lock2 = z45Var.f20314x;
        lock.lock();
        try {
            if (z45Var.f20313w) {
                z45Var.f20313w = false;
                z45Var.f20303b.mo1826o(i);
                z45Var.f20312v = null;
                z45Var.f20311u = null;
            } else {
                z45Var.f20313w = true;
                z45Var.f20305d.mo3371c(i);
            }
        } finally {
            lock2.unlock();
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        C2891uv c2891uv = (C2891uv) this.f6099b;
        Exception exception = task.getException();
        if (exception != null) {
            c2891uv.resumeWith(Result.m12273constructorimpl(new Result.Failure(exception)));
        } else if (task.isCanceled()) {
            c2891uv.cancel(null);
        } else {
            c2891uv.resumeWith(Result.m12273constructorimpl(task.getResult()));
        }
    }

    /* JADX INFO: renamed from: p */
    public void m4288p(Object obj) {
        ArrayList arrayList = (ArrayList) this.f6099b;
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    /* JADX INFO: renamed from: q */
    public tj3 m4289q(int i) {
        tj3 tj3VarM4293v = m4293v(3);
        int i2 = tj3VarM4293v.f16147b;
        tj3VarM4293v.f16148c = i2 << 1;
        a10 a10Var = (a10) this.f6099b;
        ((kx1[]) a10Var.f24e)[i2].f9518c = i;
        int i3 = i + 1;
        if (a10Var.f23d < i3) {
            a10Var.f23d = i3;
        }
        return tj3VarM4293v;
    }

    /* JADX INFO: renamed from: r */
    public tj3 m4290r(tj3 tj3Var, tj3 tj3Var2) {
        int i;
        int i2 = tj3Var.f16147b;
        if (i2 == 0 || (i = tj3Var2.f16147b) == 0) {
            return new tj3(0, 0, 1);
        }
        ((a10) this.f6099b).m47e(tj3Var.f16148c, i);
        return new tj3(i2, tj3Var2.f16148c, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public tj3 m4291s(sm3 sm3Var) {
        int i;
        a10 a10Var = (a10) this.f6099b;
        tj3 tj3VarM4290r = null;
        switch (ba0.m1357C(sm3Var.f15585a)) {
            case 0:
                return new tj3(0, 0, 1);
            case 1:
                return m4294w();
            case 2:
                int[] iArr = sm3Var.f15588d;
                if (iArr.length == 0) {
                    return m4294w();
                }
                for (int i2 : iArr) {
                    tj3 tj3VarM4296y = m4296y(sm3Var.f15586b, new int[]{i2});
                    tj3VarM4290r = tj3VarM4290r == null ? tj3VarM4296y : m4290r(tj3VarM4290r, tj3VarM4296y);
                }
                return tj3VarM4290r;
            case 3:
                return m4296y(sm3Var.f15586b, sm3Var.f15588d);
            case 4:
                return m4296y(0, f6095e);
            case 5:
                return m4296y(0, f6096f);
            case 6:
                return m4292t(1);
            case 7:
                return m4292t(2);
            case 8:
                return m4292t(4);
            case 9:
                return m4292t(8);
            case 10:
                return m4292t(16);
            case 11:
                return m4292t(32);
            case 12:
                return m4290r(m4290r(m4289q(sm3Var.f15591g << 1), m4291s(sm3Var.f15587c[0])), m4289q((sm3Var.f15591g << 1) | 1));
            case 13:
                return m4297z(m4291s(sm3Var.f15587c[0]), (sm3Var.f15586b & 32) != 0);
            case 14:
                tj3 tj3VarM4291s = m4291s(sm3Var.f15587c[0]);
                return new tj3(tj3VarM4291s.f16147b, m4297z(tj3VarM4291s, (sm3Var.f15586b & 32) != 0).f16148c, 1);
            case 15:
                tj3 tj3VarM4291s2 = m4291s(sm3Var.f15587c[0]);
                Object[] objArr = (sm3Var.f15586b & 32) != 0 ? 1 : 0;
                tj3 tj3VarM4293v = m4293v(1);
                int i3 = tj3VarM4293v.f16147b;
                kx1 kx1Var = ((kx1[]) a10Var.f24e)[i3];
                if (objArr != 0) {
                    kx1Var.f9518c = tj3VarM4291s2.f16147b;
                    tj3VarM4293v.f16148c = i3 << 1;
                } else {
                    kx1Var.f9517b = tj3VarM4291s2.f16147b;
                    tj3VarM4293v.f16148c = (i3 << 1) | 1;
                }
                tj3VarM4293v.f16148c = a10Var.m39a(tj3VarM4293v.f16148c, tj3VarM4291s2.f16148c);
                return tj3VarM4293v;
            case 16:
            default:
                C0522cg.m1953m("regexp: unhandled case in compile");
                return null;
            case 17:
                sm3[] sm3VarArr = sm3Var.f15587c;
                if (sm3VarArr.length == 0) {
                    return m4294w();
                }
                for (sm3 sm3Var2 : sm3VarArr) {
                    tj3 tj3VarM4291s3 = m4291s(sm3Var2);
                    if (tj3VarM4290r != null) {
                        tj3VarM4291s3 = m4290r(tj3VarM4290r, tj3VarM4291s3);
                    }
                    tj3VarM4290r = tj3VarM4291s3;
                }
                return tj3VarM4290r;
            case 18:
                sm3[] sm3VarArr2 = sm3Var.f15587c;
                if (sm3VarArr2.length == 0) {
                    return m4294w();
                }
                for (sm3 sm3Var3 : sm3VarArr2) {
                    tj3 tj3VarM4291s4 = m4291s(sm3Var3);
                    if (tj3VarM4290r == null || (i = tj3VarM4290r.f16147b) == 0) {
                        tj3VarM4290r = tj3VarM4291s4;
                    } else if (tj3VarM4291s4.f16147b != 0) {
                        tj3 tj3VarM4293v2 = m4293v(1);
                        kx1 kx1Var2 = ((kx1[]) a10Var.f24e)[tj3VarM4293v2.f16147b];
                        kx1Var2.f9517b = i;
                        kx1Var2.f9518c = tj3VarM4291s4.f16147b;
                        tj3VarM4293v2.f16148c = a10Var.m39a(tj3VarM4290r.f16148c, tj3VarM4291s4.f16148c);
                        tj3VarM4290r = tj3VarM4293v2;
                    }
                }
                return tj3VarM4290r;
        }
    }

    /* JADX INFO: renamed from: t */
    public tj3 m4292t(int i) {
        tj3 tj3VarM4293v = m4293v(4);
        a10 a10Var = (a10) this.f6099b;
        int i2 = tj3VarM4293v.f16147b;
        ((kx1[]) a10Var.f24e)[i2].f9518c = i;
        tj3VarM4293v.f16148c = i2 << 1;
        return tj3VarM4293v;
    }

    /* JADX INFO: renamed from: v */
    public tj3 m4293v(int i) {
        a10 a10Var = (a10) this.f6099b;
        int i2 = a10Var.f21b;
        kx1[] kx1VarArr = (kx1[]) a10Var.f24e;
        if (i2 >= kx1VarArr.length) {
            a10Var.f24e = (kx1[]) Arrays.copyOf(kx1VarArr, kx1VarArr.length * 2);
        }
        kx1[] kx1VarArr2 = (kx1[]) a10Var.f24e;
        int i3 = a10Var.f21b;
        kx1 kx1Var = new kx1();
        kx1Var.f9516a = i;
        kx1VarArr2[i3] = kx1Var;
        a10Var.f21b = i3 + 1;
        return new tj3(i3, 0, 1);
    }

    /* JADX INFO: renamed from: w */
    public tj3 m4294w() {
        tj3 tj3VarM4293v = m4293v(7);
        tj3VarM4293v.f16148c = tj3VarM4293v.f16147b << 1;
        return tj3VarM4293v;
    }

    @Override // p000.uy1
    public void writeLong(long j) {
        mo4286i(String.valueOf(j));
    }

    /* JADX INFO: renamed from: x */
    public d04 m4295x(JSONObject jSONObject) throws JSONException {
        sn5 sn5Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            sn5Var = new sn5(13);
        } else {
            sn5Var = new sn5(27);
        }
        sn5 sn5Var2 = (sn5) this.f6099b;
        switch (sn5Var.f15612a) {
            case 13:
                return sn5.m9883k(sn5Var2);
            default:
                jSONObject.optInt("settings_version", 0);
                int iOptInt = jSONObject.optInt("cache_duration", 3600);
                double dOptDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
                double dOptDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
                int iOptInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
                int i2 = 2;
                xc2 xc2Var = jSONObject.has("session") ? new xc2(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8), i2) : new xc2(new JSONObject().optInt("max_custom_exception_events", 8), i2);
                JSONObject jSONObject2 = jSONObject.getJSONObject("features");
                return new d04(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : System.currentTimeMillis() + (((long) iOptInt) * 1000), xc2Var, new c04(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), dOptDouble, dOptDouble2, iOptInt2);
        }
    }

    /* JADX INFO: renamed from: y */
    public tj3 m4296y(int i, int[] iArr) {
        tj3 tj3VarM4293v = m4293v(8);
        a10 a10Var = (a10) this.f6099b;
        int i2 = tj3VarM4293v.f16147b;
        kx1 kx1Var = ((kx1[]) a10Var.f24e)[i2];
        kx1Var.f9519d = iArr;
        int i3 = i & 1;
        if (iArr.length != 1 || jd1.m6418Z(iArr[0]) == iArr[0]) {
            i3 = 0;
        }
        kx1Var.f9518c = i3;
        tj3VarM4293v.f16148c = i2 << 1;
        if (((i3 & 1) == 0 && iArr.length == 1) || (iArr.length == 2 && iArr[0] == iArr[1])) {
            kx1Var.f9516a = 9;
            return tj3VarM4293v;
        }
        if (iArr.length == 2 && iArr[0] == 0 && iArr[1] == 1114111) {
            kx1Var.f9516a = 10;
            return tj3VarM4293v;
        }
        if (iArr.length == 4 && iArr[0] == 0 && iArr[1] == 9 && iArr[2] == 11 && iArr[3] == 1114111) {
            kx1Var.f9516a = 11;
        }
        return tj3VarM4293v;
    }

    /* JADX INFO: renamed from: z */
    public tj3 m4297z(tj3 tj3Var, boolean z) {
        tj3 tj3VarM4293v = m4293v(1);
        a10 a10Var = (a10) this.f6099b;
        int i = tj3VarM4293v.f16147b;
        kx1 kx1Var = ((kx1[]) a10Var.f24e)[i];
        if (z) {
            kx1Var.f9518c = tj3Var.f16147b;
            tj3VarM4293v.f16148c = i << 1;
        } else {
            kx1Var.f9517b = tj3Var.f16147b;
            tj3VarM4293v.f16148c = (i << 1) | 1;
        }
        a10Var.m47e(tj3Var.f16148c, i);
        return tj3VarM4293v;
    }

    public /* synthetic */ gr3(Object obj, int i) {
        this.f6098a = i;
        this.f6099b = obj;
    }

    public gr3(int i) {
        this.f6098a = 22;
        this.f6099b = new ArrayList(i);
    }

    public gr3(boolean z) {
        this.f6098a = 5;
        this.f6099b = new AtomicBoolean(z);
    }

    public gr3(av4 av4Var) {
        this.f6098a = 25;
        int i = pw4.f13733a;
        this.f6099b = av4Var;
    }

    public /* synthetic */ gr3(char c, int i) {
        this.f6098a = i;
    }

    public gr3(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f6098a = 13;
        if (Build.VERSION.SDK_INT >= 25) {
            this.f6099b = new fx1(uri, clipDescription, uri2);
        } else {
            this.f6099b = new lx4(uri, clipDescription, uri2, 16);
        }
    }
}
