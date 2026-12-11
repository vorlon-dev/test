package p000;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: yn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3053yn {

    /* JADX INFO: renamed from: D */
    public static final sw0[] f19849D = new sw0[0];

    /* JADX INFO: renamed from: a */
    public int f19853a;

    /* JADX INFO: renamed from: b */
    public long f19854b;

    /* JADX INFO: renamed from: c */
    public long f19855c;

    /* JADX INFO: renamed from: d */
    public int f19856d;

    /* JADX INFO: renamed from: e */
    public long f19857e;

    /* JADX INFO: renamed from: g */
    public C1469g7 f19859g;

    /* JADX INFO: renamed from: h */
    public final Context f19860h;

    /* JADX INFO: renamed from: i */
    public final q46 f19861i;

    /* JADX INFO: renamed from: j */
    public final de1 f19862j;

    /* JADX INFO: renamed from: k */
    public final ek5 f19863k;

    /* JADX INFO: renamed from: n */
    public h65 f19866n;

    /* JADX INFO: renamed from: o */
    public InterfaceC2967wn f19867o;

    /* JADX INFO: renamed from: p */
    public IInterface f19868p;

    /* JADX INFO: renamed from: r */
    public to5 f19870r;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2879un f19872t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2925vn f19873u;

    /* JADX INFO: renamed from: v */
    public final int f19874v;

    /* JADX INFO: renamed from: w */
    public final String f19875w;

    /* JADX INFO: renamed from: x */
    public volatile String f19876x;

    /* JADX INFO: renamed from: y */
    public volatile gr3 f19877y;

    /* JADX INFO: renamed from: f */
    public volatile String f19858f = null;

    /* JADX INFO: renamed from: l */
    public final Object f19864l = new Object();

    /* JADX INFO: renamed from: m */
    public final Object f19865m = new Object();

    /* JADX INFO: renamed from: q */
    public final ArrayList f19869q = new ArrayList();

    /* JADX INFO: renamed from: s */
    public int f19871s = 1;

    /* JADX INFO: renamed from: z */
    public n60 f19878z = null;

    /* JADX INFO: renamed from: A */
    public boolean f19850A = false;

    /* JADX INFO: renamed from: B */
    public volatile ev5 f19851B = null;

    /* JADX INFO: renamed from: C */
    public final AtomicInteger f19852C = new AtomicInteger(0);

    public AbstractC3053yn(Context context, Looper looper, q46 q46Var, de1 de1Var, int i, InterfaceC2879un interfaceC2879un, InterfaceC2925vn interfaceC2925vn, String str) {
        lh0.m7229l(context, "Context must not be null");
        this.f19860h = context;
        lh0.m7229l(looper, "Looper must not be null");
        lh0.m7229l(q46Var, "Supervisor must not be null");
        this.f19861i = q46Var;
        lh0.m7229l(de1Var, "API availability must not be null");
        this.f19862j = de1Var;
        this.f19863k = new ek5(this, looper);
        this.f19874v = i;
        this.f19872t = interfaceC2879un;
        this.f19873u = interfaceC2925vn;
        this.f19875w = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m11712a() {
        int iM3058c = this.f19862j.m3058c(this.f19860h, mo3293j());
        if (iM3058c == 0) {
            m11713b(new C3009xn(this));
            return;
        }
        m11721w(1, null);
        this.f19867o = new C3009xn(this);
        int i = this.f19852C.get();
        ek5 ek5Var = this.f19863k;
        ek5Var.sendMessage(ek5Var.obtainMessage(3, i, iM3058c, null));
    }

    /* JADX INFO: renamed from: b */
    public final void m11713b(InterfaceC2967wn interfaceC2967wn) {
        lh0.m7229l(interfaceC2967wn, "Connection progress callbacks cannot be null.");
        this.f19867o = interfaceC2967wn;
        m11721w(2, null);
    }

    /* JADX INFO: renamed from: c */
    public abstract IInterface mo3291c(IBinder iBinder);

    /* JADX INFO: renamed from: d */
    public final void m11714d() {
        this.f19852C.incrementAndGet();
        ArrayList arrayList = this.f19869q;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    f65 f65Var = (f65) arrayList.get(i);
                    synchronized (f65Var) {
                        f65Var.f4852a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f19865m) {
            this.f19866n = null;
        }
        m11721w(1, null);
    }

    /* JADX INFO: renamed from: e */
    public final void m11715e(String str) {
        this.f19858f = str;
        m11714d();
    }

    /* JADX INFO: renamed from: f */
    public Account mo8033f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public sw0[] mo3292g() {
        return f19849D;
    }

    /* JADX INFO: renamed from: h */
    public Executor mo8034h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public Bundle mo4430i() {
        return new Bundle();
    }

    /* JADX INFO: renamed from: j */
    public abstract int mo3293j();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final void m11716k(xj1 xj1Var, Set set) {
        AttributionSource attributionSource;
        Bundle bundleMo4430i = mo4430i();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.f19877y == null || (attributionSource = (AttributionSource) this.f19877y.f6099b) == null || attributionSource.getAttributionTag() == null) ? this.f19876x : attributionSource.getAttributionTag();
        String str = attributionTag;
        int i = this.f19874v;
        int i2 = de1.f3608a;
        Scope[] scopeArr = ec1.f4231D;
        Bundle bundle = new Bundle();
        sw0[] sw0VarArr = ec1.f4232E;
        ec1 ec1Var = new ec1(6, i, i2, null, null, scopeArr, bundle, null, sw0VarArr, sw0VarArr, true, 0, false, str);
        ec1Var.f4239d = this.f19860h.getPackageName();
        ec1Var.f4242v = bundleMo4430i;
        if (set != null) {
            ec1Var.f4241f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (mo9928t()) {
            Account accountMo8033f = mo8033f();
            if (accountMo8033f == null) {
                accountMo8033f = new Account("<<default account>>", "com.google");
            }
            ec1Var.f4243w = accountMo8033f;
            if (xj1Var != 0) {
                ec1Var.f4240e = ((l15) xj1Var).f9616b;
            }
        }
        ec1Var.f4244x = f19849D;
        ec1Var.f4245y = mo3292g();
        if (mo4431u()) {
            ec1Var.f4234B = true;
        }
        try {
            synchronized (this.f19865m) {
                try {
                    h65 h65Var = this.f19866n;
                    if (h65Var != null) {
                        h65Var.m4434b(new jn5(this, this.f19852C.get()), ec1Var);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i3 = this.f19852C.get();
            ek5 ek5Var = this.f19863k;
            ek5Var.sendMessage(ek5Var.obtainMessage(6, i3, 3));
        } catch (RemoteException e2) {
            e = e2;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i4 = this.f19852C.get();
            rp5 rp5Var = new rp5(this, 8, null, null);
            ek5 ek5Var2 = this.f19863k;
            ek5Var2.sendMessage(ek5Var2.obtainMessage(1, i4, -1, rp5Var));
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i5 = this.f19852C.get();
            rp5 rp5Var2 = new rp5(this, 8, null, null);
            ek5 ek5Var3 = this.f19863k;
            ek5Var3.sendMessage(ek5Var3.obtainMessage(1, i5, -1, rp5Var2));
        }
    }

    /* JADX INFO: renamed from: l */
    public Set mo8035l() {
        return Collections.EMPTY_SET;
    }

    /* JADX INFO: renamed from: m */
    public final IInterface m11717m() {
        IInterface iInterface;
        synchronized (this.f19864l) {
            try {
                if (this.f19871s == 5) {
                    throw new DeadObjectException();
                }
                if (!m11718r()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.f19868p;
                lh0.m7229l(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    /* JADX INFO: renamed from: n */
    public abstract String mo3294n();

    /* JADX INFO: renamed from: o */
    public Intent mo7104o() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    /* JADX INFO: renamed from: p */
    public abstract String mo3295p();

    /* JADX INFO: renamed from: q */
    public boolean mo3296q() {
        return mo3293j() >= 211700000;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m11718r() {
        boolean z;
        synchronized (this.f19864l) {
            z = this.f19871s == 4;
        }
        return z;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m11719s() {
        boolean z;
        synchronized (this.f19864l) {
            int i = this.f19871s;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: t */
    public boolean mo9928t() {
        return false;
    }

    /* JADX INFO: renamed from: u */
    public boolean mo4431u() {
        return this instanceof ib6;
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ boolean m11720v(int i, int i2, IInterface iInterface) {
        synchronized (this.f19864l) {
            try {
                if (this.f19871s != i) {
                    return false;
                }
                m11721w(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m11721w(int i, IInterface iInterface) {
        C1469g7 c1469g7;
        lh0.m7223f((i == 4) == (iInterface != null));
        synchronized (this.f19864l) {
            try {
                this.f19871s = i;
                this.f19868p = iInterface;
                Bundle bundle = null;
                if (i == 1) {
                    to5 to5Var = this.f19870r;
                    if (to5Var != null) {
                        q46 q46Var = this.f19861i;
                        String str = this.f19859g.f5666c;
                        lh0.m7228k(str);
                        this.f19859g.getClass();
                        if (this.f19875w == null) {
                            this.f19860h.getClass();
                        }
                        q46Var.m9035c(str, to5Var, this.f19859g.f5665b);
                        this.f19870r = null;
                    }
                } else if (i == 2 || i == 3) {
                    to5 to5Var2 = this.f19870r;
                    if (to5Var2 != null && (c1469g7 = this.f19859g) != null) {
                        String str2 = c1469g7.f5666c;
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 70 + "com.google.android.gms".length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str2);
                        sb.append(" on com.google.android.gms");
                        Log.e("GmsClient", sb.toString());
                        q46 q46Var2 = this.f19861i;
                        String str3 = this.f19859g.f5666c;
                        lh0.m7228k(str3);
                        this.f19859g.getClass();
                        if (this.f19875w == null) {
                            this.f19860h.getClass();
                        }
                        q46Var2.m9035c(str3, to5Var2, this.f19859g.f5665b);
                        this.f19852C.incrementAndGet();
                    }
                    to5 to5Var3 = new to5(this, this.f19852C.get());
                    this.f19870r = to5Var3;
                    String strMo3295p = mo3295p();
                    boolean zMo3296q = mo3296q();
                    this.f19859g = new C1469g7(2, strMo3295p, zMo3296q);
                    if (zMo3296q && mo3293j() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f19859g.f5666c)));
                    }
                    q46 q46Var3 = this.f19861i;
                    String str4 = this.f19859g.f5666c;
                    lh0.m7228k(str4);
                    this.f19859g.getClass();
                    String name = this.f19875w;
                    if (name == null) {
                        name = this.f19860h.getClass().getName();
                    }
                    n60 n60VarM9034b = q46Var3.m9034b(new i06(str4, this.f19859g.f5665b), to5Var3, name, mo8034h());
                    if (!n60VarM9034b.m7672j()) {
                        String str5 = this.f19859g.f5666c;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 34 + "com.google.android.gms".length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(str5);
                        sb2.append(" on com.google.android.gms");
                        Log.w("GmsClient", sb2.toString());
                        int i2 = n60VarM9034b.f10988b;
                        if (i2 == -1) {
                            i2 = 16;
                        }
                        if (n60VarM9034b.f10989c != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", n60VarM9034b.f10989c);
                        }
                        int i3 = this.f19852C.get();
                        vq5 vq5Var = new vq5(this, i2, bundle);
                        ek5 ek5Var = this.f19863k;
                        ek5Var.sendMessage(ek5Var.obtainMessage(7, i3, -1, vq5Var));
                    }
                } else if (i == 4) {
                    lh0.m7228k(iInterface);
                    this.f19855c = System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
