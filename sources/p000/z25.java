package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z25 implements f35 {

    /* JADX INFO: renamed from: A */
    public boolean f20237A;

    /* JADX INFO: renamed from: B */
    public boolean f20238B;

    /* JADX INFO: renamed from: C */
    public boolean f20239C;

    /* JADX INFO: renamed from: D */
    public xj1 f20240D;

    /* JADX INFO: renamed from: E */
    public boolean f20241E;

    /* JADX INFO: renamed from: F */
    public boolean f20242F;

    /* JADX INFO: renamed from: G */
    public final kz0 f20243G;

    /* JADX INFO: renamed from: H */
    public final Map f20244H;

    /* JADX INFO: renamed from: I */
    public final gk5 f20245I;

    /* JADX INFO: renamed from: a */
    public final h35 f20247a;

    /* JADX INFO: renamed from: b */
    public final Lock f20248b;

    /* JADX INFO: renamed from: c */
    public final Context f20249c;

    /* JADX INFO: renamed from: d */
    public final de1 f20250d;

    /* JADX INFO: renamed from: e */
    public n60 f20251e;

    /* JADX INFO: renamed from: f */
    public int f20252f;

    /* JADX INFO: renamed from: w */
    public int f20254w;

    /* JADX INFO: renamed from: z */
    public t24 f20257z;

    /* JADX INFO: renamed from: v */
    public int f20253v = 0;

    /* JADX INFO: renamed from: x */
    public final Bundle f20255x = new Bundle();

    /* JADX INFO: renamed from: y */
    public final HashSet f20256y = new HashSet();

    /* JADX INFO: renamed from: J */
    public final ArrayList f20246J = new ArrayList();

    public z25(h35 h35Var, kz0 kz0Var, Map map, de1 de1Var, gk5 gk5Var, Lock lock, Context context) {
        this.f20247a = h35Var;
        this.f20243G = kz0Var;
        this.f20244H = map;
        this.f20250d = de1Var;
        this.f20245I = gk5Var;
        this.f20248b = lock;
        this.f20249c = context;
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: b */
    public final o55 mo3520b(o55 o55Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    /* JADX INFO: renamed from: c */
    public final void m11870c() {
        if (this.f20254w != 0) {
            return;
        }
        if (!this.f20238B || this.f20239C) {
            ArrayList arrayList = new ArrayList();
            this.f20253v = 1;
            h35 h35Var = this.f20247a;
            Map map = h35Var.f6327f;
            this.f20254w = map.size();
            for (C2647p9 c2647p9 : map.keySet()) {
                if (!h35Var.f6328r.containsKey(c2647p9)) {
                    arrayList.add((od1) map.get(c2647p9));
                } else if (m11877m()) {
                    m11871e();
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.f20246J.add(i35.f6947a.submit(new w25(this, arrayList, 1)));
        }
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: d */
    public final void mo3521d(Bundle bundle) {
        if (m11876j(1)) {
            if (bundle != null) {
                this.f20255x.putAll(bundle);
            }
            if (m11877m()) {
                m11871e();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final void m11871e() {
        h35 h35Var = this.f20247a;
        h35Var.f6322a.lock();
        try {
            h35Var.f6335y.m1820f();
            h35Var.f6332v = new t25(h35Var);
            h35Var.f6332v.mo3523l();
            h35Var.f6323b.signalAll();
            h35Var.f6322a.unlock();
            i35.f6947a.execute(new RunnableC0022af(this, 28));
            t24 t24Var = this.f20257z;
            if (t24Var != null) {
                if (this.f20241E) {
                    xj1 xj1Var = this.f20240D;
                    lh0.m7228k(xj1Var);
                    boolean z = this.f20242F;
                    try {
                        g45 g45Var = (g45) t24Var.m11717m();
                        Integer num = t24Var.f15813I;
                        lh0.m7228k(num);
                        int iIntValue = num.intValue();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.writeInterfaceToken(g45Var.f9617c);
                        int i = v35.f17451a;
                        parcelObtain.writeStrongBinder(((l15) xj1Var).asBinder());
                        parcelObtain.writeInt(iIntValue);
                        parcelObtain.writeInt(z ? 1 : 0);
                        g45Var.m7049c(parcelObtain, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                m11875i(false);
            }
            Iterator it = h35Var.f6328r.keySet().iterator();
            while (it.hasNext()) {
                od1 od1Var = (od1) h35Var.f6327f.get((C2647p9) it.next());
                lh0.m7228k(od1Var);
                od1Var.m11714d();
            }
            Bundle bundle = this.f20255x;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            h35Var.f6336z.mo1823j(bundle);
        } catch (Throwable th) {
            h35Var.f6322a.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX INFO: renamed from: f */
    public final void m11872f(n60 n60Var, C2826t9 c2826t9, boolean z) {
        c2826t9.f15952a.getClass();
        if (z && !n60Var.m7671i()) {
            if (this.f20250d.m3057a(n60Var.f10988b, null, null) != null) {
                if (this.f20251e != null) {
                    this.f20251e = n60Var;
                    this.f20252f = Integer.MAX_VALUE;
                } else {
                    this.f20251e = n60Var;
                    this.f20252f = Integer.MAX_VALUE;
                }
            }
        } else if (this.f20251e != null || Integer.MAX_VALUE < this.f20252f) {
            this.f20251e = n60Var;
            this.f20252f = Integer.MAX_VALUE;
        }
        this.f20247a.f6328r.put(c2826t9.f15953b, n60Var);
    }

    /* JADX INFO: renamed from: g */
    public final void m11873g() {
        this.f20238B = false;
        h35 h35Var = this.f20247a;
        h35Var.f6335y.f2010E = Collections.EMPTY_SET;
        for (C2647p9 c2647p9 : this.f20256y) {
            HashMap map = h35Var.f6328r;
            if (!map.containsKey(c2647p9)) {
                map.put(c2647p9, new n60(17, null, null));
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m11874h(n60 n60Var) {
        ArrayList arrayList = this.f20246J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        m11875i(!n60Var.m7671i());
        h35 h35Var = this.f20247a;
        h35Var.m4416j(n60Var);
        h35Var.f6336z.mo1825n(n60Var);
    }

    /* JADX INFO: renamed from: i */
    public final void m11875i(boolean z) {
        t24 t24Var = this.f20257z;
        if (t24Var != null) {
            if (t24Var.m11718r() && z) {
                try {
                    g45 g45Var = (g45) t24Var.m11717m();
                    Integer num = t24Var.f15813I;
                    lh0.m7228k(num);
                    int iIntValue = num.intValue();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken(g45Var.f9617c);
                    parcelObtain.writeInt(iIntValue);
                    g45Var.m7049c(parcelObtain, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            t24Var.m11714d();
            lh0.m7228k(this.f20243G);
            this.f20240D = null;
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m11876j(int i) {
        if (this.f20253v == i) {
            return true;
        }
        c35 c35Var = this.f20247a.f6335y;
        c35Var.getClass();
        StringWriter stringWriter = new StringWriter();
        c35Var.m1819e("", null, new PrintWriter(stringWriter), null);
        Log.w("GACConnecting", stringWriter.toString());
        Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
        int i2 = this.f20254w;
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
        sb.append("mRemainingConnections=");
        sb.append(i2);
        Log.w("GACConnecting", sb.toString());
        String str = this.f20253v != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
        String str2 = i != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
        Log.e("GACConnecting", ba0.m1380s(new StringBuilder(str2.length() + str.length() + 70), "GoogleApiClient connecting is in step ", str, " but received callback for step ", str2), new Exception());
        m11874h(new n60(8, null, null));
        return false;
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: k */
    public final boolean mo3522k() {
        ArrayList arrayList = this.f20246J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        m11875i(true);
        this.f20247a.m4416j(null);
        return true;
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: l */
    public final void mo3523l() {
        h35 h35Var = this.f20247a;
        HashMap map = h35Var.f6328r;
        Map map2 = h35Var.f6327f;
        map.clear();
        this.f20238B = false;
        this.f20251e = null;
        this.f20253v = 0;
        this.f20237A = true;
        this.f20239C = false;
        this.f20241E = false;
        HashMap map3 = new HashMap();
        Map map4 = this.f20244H;
        for (C2826t9 c2826t9 : map4.keySet()) {
            od1 od1Var = (od1) map2.get(c2826t9.f15953b);
            lh0.m7228k(od1Var);
            c2826t9.f15952a.getClass();
            boolean zBooleanValue = ((Boolean) map4.get(c2826t9)).booleanValue();
            if (od1Var.mo9928t()) {
                this.f20238B = true;
                if (zBooleanValue) {
                    this.f20256y.add(c2826t9.f15953b);
                } else {
                    this.f20237A = false;
                }
            }
            map3.put(od1Var, new u25(this, c2826t9, zBooleanValue));
        }
        if (this.f20238B) {
            kz0 kz0Var = this.f20243G;
            lh0.m7228k(kz0Var);
            gk5 gk5Var = this.f20245I;
            lh0.m7228k(gk5Var);
            c35 c35Var = h35Var.f6335y;
            kz0Var.f9550v = Integer.valueOf(System.identityHashCode(c35Var));
            y25 y25Var = new y25(this);
            this.f20257z = (t24) gk5Var.mo4223b(this.f20249c, c35Var.f2023v, kz0Var, (u24) kz0Var.f9549f, y25Var, y25Var);
        }
        this.f20254w = map2.size();
        this.f20246J.add(i35.f6947a.submit(new w25(this, map3, 0)));
    }

    /* JADX INFO: renamed from: m */
    public final boolean m11877m() {
        int i = this.f20254w - 1;
        this.f20254w = i;
        if (i > 0) {
            return false;
        }
        h35 h35Var = this.f20247a;
        if (i >= 0) {
            n60 n60Var = this.f20251e;
            if (n60Var == null) {
                return true;
            }
            h35Var.f6334x = this.f20252f;
            m11874h(n60Var);
            return false;
        }
        c35 c35Var = h35Var.f6335y;
        c35Var.getClass();
        StringWriter stringWriter = new StringWriter();
        c35Var.m1819e("", null, new PrintWriter(stringWriter), null);
        Log.w("GACConnecting", stringWriter.toString());
        Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
        m11874h(new n60(8, null, null));
        return false;
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: p */
    public final void mo3524p(int i) {
        m11874h(new n60(8, null, null));
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: q */
    public final void mo3525q(n60 n60Var, C2826t9 c2826t9, boolean z) {
        if (m11876j(1)) {
            m11872f(n60Var, c2826t9, z);
            if (m11877m()) {
                m11871e();
            }
        }
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: a */
    public final void mo3519a() {
    }
}
