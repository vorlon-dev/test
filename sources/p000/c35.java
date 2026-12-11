package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.zabs;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c35 extends GoogleApiClient implements q35 {

    /* JADX INFO: renamed from: A */
    public final a35 f2006A;

    /* JADX INFO: renamed from: B */
    public final ce1 f2007B;

    /* JADX INFO: renamed from: C */
    public zabs f2008C;

    /* JADX INFO: renamed from: D */
    public final C1478ge f2009D;

    /* JADX INFO: renamed from: E */
    public Set f2010E;

    /* JADX INFO: renamed from: F */
    public final kz0 f2011F;

    /* JADX INFO: renamed from: G */
    public final C1478ge f2012G;

    /* JADX INFO: renamed from: H */
    public final p25 f2013H;

    /* JADX INFO: renamed from: I */
    public final kl5 f2014I;

    /* JADX INFO: renamed from: J */
    public final ArrayList f2015J;

    /* JADX INFO: renamed from: K */
    public Integer f2016K;

    /* JADX INFO: renamed from: L */
    public final bm0 f2017L;

    /* JADX INFO: renamed from: b */
    public final ReentrantLock f2018b;

    /* JADX INFO: renamed from: c */
    public final r45 f2019c;

    /* JADX INFO: renamed from: d */
    public r35 f2020d;

    /* JADX INFO: renamed from: e */
    public final int f2021e;

    /* JADX INFO: renamed from: f */
    public final Context f2022f;

    /* JADX INFO: renamed from: v */
    public final Looper f2023v;

    /* JADX INFO: renamed from: w */
    public final LinkedList f2024w;

    /* JADX INFO: renamed from: x */
    public volatile boolean f2025x;

    /* JADX INFO: renamed from: y */
    public final long f2026y;

    /* JADX INFO: renamed from: z */
    public final long f2027z;

    public c35(Context context, ReentrantLock reentrantLock, Looper looper, kz0 kz0Var, C1478ge c1478ge, ArrayList arrayList, ArrayList arrayList2, C1478ge c1478ge2, int i, ArrayList arrayList3) {
        ce1 ce1Var = ce1.f2196e;
        p25 p25Var = d45.f3435a;
        this.f2020d = null;
        this.f2024w = new LinkedList();
        this.f2026y = 120000L;
        this.f2027z = 5000L;
        this.f2010E = new HashSet();
        this.f2014I = new kl5(17);
        this.f2016K = null;
        gr3 gr3Var = new gr3(this, 26);
        this.f2022f = context;
        this.f2018b = reentrantLock;
        this.f2019c = new r45(looper, gr3Var);
        this.f2023v = looper;
        this.f2006A = new a35(this, looper, 0);
        this.f2007B = ce1Var;
        this.f2021e = -1;
        this.f2012G = c1478ge;
        this.f2009D = c1478ge2;
        this.f2015J = arrayList3;
        this.f2017L = new bm0(2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ee1 ee1Var = (ee1) it.next();
            r45 r45Var = this.f2019c;
            r45Var.getClass();
            lh0.m7228k(ee1Var);
            synchronized (r45Var.f14578x) {
                try {
                    ArrayList arrayList4 = r45Var.f14571b;
                    if (arrayList4.contains(ee1Var)) {
                        String strValueOf = String.valueOf(ee1Var);
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 62);
                        sb.append("registerConnectionCallbacks(): listener ");
                        sb.append(strValueOf);
                        sb.append(" is already registered");
                        Log.w("GmsClientEvents", sb.toString());
                    } else {
                        arrayList4.add(ee1Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (((c35) r45Var.f14570a.f6099b).mo1816b()) {
                pm2 pm2Var = r45Var.f14577w;
                pm2Var.sendMessage(pm2Var.obtainMessage(1, ee1Var));
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            fe1 fe1Var = (fe1) it2.next();
            r45 r45Var2 = this.f2019c;
            r45Var2.getClass();
            lh0.m7228k(fe1Var);
            synchronized (r45Var2.f14578x) {
                try {
                    ArrayList arrayList5 = r45Var2.f14573d;
                    if (arrayList5.contains(fe1Var)) {
                        String strValueOf2 = String.valueOf(fe1Var);
                        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 67);
                        sb2.append("registerConnectionFailedListener(): listener ");
                        sb2.append(strValueOf2);
                        sb2.append(" is already registered");
                        Log.w("GmsClientEvents", sb2.toString());
                    } else {
                        arrayList5.add(fe1Var);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f2011F = kz0Var;
        this.f2013H = p25Var;
    }

    /* JADX INFO: renamed from: g */
    public static int m1814g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean zMo9928t = false;
        boolean z2 = false;
        while (it.hasNext()) {
            od1 od1Var = (od1) it.next();
            zMo9928t |= od1Var.mo9928t();
            z2 |= od1Var instanceof l55;
        }
        if (zMo9928t) {
            return (z2 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: a */
    public final Looper mo1815a() {
        return this.f2023v;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: b */
    public final boolean mo1816b() {
        r35 r35Var = this.f2020d;
        return r35Var != null && r35Var.mo4415i();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final n60 blockingConnect() {
        lh0.m7231n(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        ReentrantLock reentrantLock = this.f2018b;
        reentrantLock.lock();
        try {
            int i = this.f2021e;
            Integer num = this.f2016K;
            if (i >= 0) {
                lh0.m7231n(num != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (num == null) {
                this.f2016K = Integer.valueOf(m1814g(this.f2009D.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.f2016K;
            lh0.m7228k(num2);
            m1822i(num2.intValue());
            this.f2019c.f14574e = true;
            r35 r35Var = this.f2020d;
            lh0.m7228k(r35Var);
            n60 n60VarMo4413g = r35Var.mo4413g();
            reentrantLock.unlock();
            return n60VarMo4413g;
        } catch (Throwable th) {
            this.f2018b.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: c */
    public final boolean mo1817c(j55 j55Var) {
        r35 r35Var = this.f2020d;
        return r35Var != null && r35Var.mo4411e(j55Var);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void connect() {
        ReentrantLock reentrantLock = this.f2018b;
        reentrantLock.lock();
        try {
            int i = this.f2021e;
            Integer num = this.f2016K;
            int i2 = 2;
            boolean z = false;
            if (i >= 0) {
                lh0.m7231n(num != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (num == null) {
                this.f2016K = Integer.valueOf(m1814g(this.f2009D.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.f2016K;
            lh0.m7228k(num2);
            int iIntValue = num2.intValue();
            reentrantLock.lock();
            try {
                if (iIntValue != 3 && iIntValue != 1) {
                    if (iIntValue != 2) {
                        i2 = iIntValue;
                    }
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i2);
                    lh0.m7222e(sb.toString(), z);
                    m1822i(i2);
                    m1824k();
                    reentrantLock.unlock();
                    return;
                }
                i2 = iIntValue;
                StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
                sb2.append("Illegal sign-in mode: ");
                sb2.append(i2);
                lh0.m7222e(sb2.toString(), z);
                m1822i(i2);
                m1824k();
                reentrantLock.unlock();
                return;
            } finally {
                reentrantLock.unlock();
            }
            z = true;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: d */
    public final void mo1818d() {
        r35 r35Var = this.f2020d;
        if (r35Var != null) {
            r35Var.mo4414h();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void disconnect() {
        this.f2018b.lock();
        try {
            this.f2017L.m1570z();
            r35 r35Var = this.f2020d;
            if (r35Var != null) {
                r35Var.mo4412f();
            }
            Set set = (Set) this.f2014I.f9339b;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((x82) it.next()).f18791b = null;
            }
            set.clear();
            LinkedList<o55> linkedList = this.f2024w;
            for (o55 o55Var : linkedList) {
                o55Var.f2433e.set(null);
                o55Var.m2036b();
            }
            linkedList.clear();
            if (this.f2020d != null) {
                m1820f();
                r45 r45Var = this.f2019c;
                r45Var.f14574e = false;
                r45Var.f14575f.incrementAndGet();
            }
        } finally {
            this.f2018b.unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1819e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.f2022f);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.f2025x);
        printWriter.append(" mWorkQueue.size()=").print(this.f2024w.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(((Set) this.f2017L.f1636b).size());
        r35 r35Var = this.f2020d;
        if (r35Var != null) {
            r35Var.mo4410d(str, fileDescriptor, printWriter, strArr);
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1820f() {
        if (!this.f2025x) {
            return false;
        }
        this.f2025x = false;
        a35 a35Var = this.f2006A;
        a35Var.removeMessages(2);
        a35Var.removeMessages(1);
        zabs zabsVar = this.f2008C;
        if (zabsVar != null) {
            zabsVar.zab();
            this.f2008C = null;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m1821h() {
        this.f2018b.lock();
        try {
            if (this.f2025x) {
                m1824k();
            }
        } finally {
            this.f2018b.unlock();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m1822i(int i) {
        String str;
        Integer num = this.f2016K;
        if (num == null) {
            this.f2016K = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            int iIntValue = this.f2016K.intValue();
            String str2 = "SIGN_IN_MODE_REQUIRED";
            if (iIntValue == 1) {
                str = "SIGN_IN_MODE_REQUIRED";
            } else if (iIntValue != 2) {
                str = iIntValue != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE";
            } else {
                str = "SIGN_IN_MODE_OPTIONAL";
            }
            if (i != 1) {
                str2 = i != 2 ? i != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL";
            }
            throw new IllegalStateException(ba0.m1380s(new StringBuilder(str.length() + str2.length() + 51), "Cannot use sign-in mode: ", str2, ". Mode was already set to ", str));
        }
        if (this.f2020d != null) {
            return;
        }
        C1478ge c1478ge = this.f2009D;
        boolean zMo9928t = false;
        boolean z = false;
        for (od1 od1Var : (C1436fe) c1478ge.values()) {
            zMo9928t |= od1Var.mo9928t();
            z |= od1Var instanceof l55;
        }
        int iIntValue2 = this.f2016K.intValue();
        ArrayList arrayList = this.f2015J;
        ReentrantLock reentrantLock = this.f2018b;
        if (iIntValue2 != 1) {
            if (iIntValue2 == 2 && zMo9928t) {
                C1478ge c1478ge2 = new C1478ge(0);
                C1478ge c1478ge3 = new C1478ge(0);
                od1 od1Var2 = null;
                for (Map.Entry entry : (C0474be) c1478ge.entrySet()) {
                    od1 od1Var3 = (od1) entry.getValue();
                    od1 od1Var4 = od1Var3;
                    od1Var4.getClass();
                    if (true == (od1Var4 instanceof l55)) {
                        od1Var2 = od1Var3;
                    }
                    if (od1Var3.mo9928t()) {
                        c1478ge2.put((C2647p9) entry.getKey(), od1Var3);
                    } else {
                        c1478ge3.put((C2647p9) entry.getKey(), od1Var3);
                    }
                }
                lh0.m7231n(!c1478ge2.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
                C1478ge c1478ge4 = new C1478ge(0);
                C1478ge c1478ge5 = new C1478ge(0);
                C1478ge c1478ge6 = this.f2012G;
                for (C2826t9 c2826t9 : (C1312de) c1478ge6.keySet()) {
                    C2647p9 c2647p9 = c2826t9.f15953b;
                    if (c1478ge2.containsKey(c2647p9)) {
                        c1478ge4.put(c2826t9, (Boolean) c1478ge6.get(c2826t9));
                    } else {
                        if (!c1478ge3.containsKey(c2647p9)) {
                            C0522cg.m1953m("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        c1478ge5.put(c2826t9, (Boolean) c1478ge6.get(c2826t9));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    w45 w45Var = (w45) arrayList.get(i2);
                    C2826t9 c2826t10 = w45Var.f18060a;
                    if (c1478ge4.containsKey(c2826t10)) {
                        arrayList2.add(w45Var);
                    } else {
                        if (!c1478ge5.containsKey(c2826t10)) {
                            C0522cg.m1953m("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(w45Var);
                    }
                }
                this.f2020d = new z45(this.f2022f, this, reentrantLock, this.f2023v, this.f2007B, c1478ge2, c1478ge3, this.f2011F, this.f2013H, od1Var2, arrayList2, arrayList3, c1478ge4, c1478ge5);
                return;
            }
        } else if (!zMo9928t) {
            C0522cg.m1953m("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
            return;
        } else {
            if (z) {
                C0522cg.m1953m("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                return;
            }
            c1478ge = c1478ge;
        }
        this.f2020d = new h35(this.f2022f, this, reentrantLock, this.f2023v, this.f2007B, c1478ge, this.f2011F, this.f2012G, this.f2013H, arrayList, this);
    }

    @Override // p000.q35
    /* JADX INFO: renamed from: j */
    public final void mo1823j(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.f2024w;
            if (linkedList.isEmpty()) {
                r45 r45Var = this.f2019c;
                pm2 pm2Var = r45Var.f14577w;
                if (Looper.myLooper() != pm2Var.getLooper()) {
                    C0522cg.m1953m("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (r45Var.f14578x) {
                    try {
                        lh0.m7230m(!r45Var.f14576v);
                        pm2Var.removeMessages(1);
                        r45Var.f14576v = true;
                        ArrayList arrayList = r45Var.f14572c;
                        lh0.m7230m(arrayList.isEmpty());
                        ArrayList<ee1> arrayList2 = new ArrayList(r45Var.f14571b);
                        AtomicInteger atomicInteger = r45Var.f14575f;
                        int i = atomicInteger.get();
                        for (ee1 ee1Var : arrayList2) {
                            if (!r45Var.f14574e || !((c35) r45Var.f14570a.f6099b).mo1816b() || atomicInteger.get() != i) {
                                break;
                                break;
                                break;
                            } else if (!arrayList.contains(ee1Var)) {
                                ee1Var.mo3372u(bundle);
                            }
                        }
                        arrayList.clear();
                        r45Var.f14576v = false;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            o55 o55Var = (o55) linkedList.remove();
            C1478ge c1478ge = this.f2009D;
            C2826t9 c2826t9 = o55Var.f11630n;
            boolean zContainsKey = c1478ge.containsKey(o55Var.f11629m);
            String str = c2826t9 != null ? c2826t9.f15954c : "the API";
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            lh0.m7222e(sb.toString(), zContainsKey);
            ReentrantLock reentrantLock = this.f2018b;
            reentrantLock.lock();
            try {
                r35 r35Var = this.f2020d;
                if (r35Var == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.f2025x) {
                    LinkedList linkedList2 = this.f2024w;
                    linkedList2.add(o55Var);
                    while (!linkedList2.isEmpty()) {
                        o55 o55Var2 = (o55) linkedList2.remove();
                        bm0 bm0Var = this.f2017L;
                        ((Set) bm0Var.f1636b).add(o55Var2);
                        o55Var2.f2433e.set((a45) bm0Var.f1637c);
                        o55Var2.m7963j(Status.f2421v);
                    }
                    reentrantLock.unlock();
                } else {
                    r35Var.mo4409b(o55Var);
                    this.f2018b.unlock();
                }
            } catch (Throwable th2) {
                this.f2018b.unlock();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1824k() {
        this.f2019c.f14574e = true;
        r35 r35Var = this.f2020d;
        lh0.m7228k(r35Var);
        r35Var.mo4408a();
    }

    @Override // p000.q35
    /* JADX INFO: renamed from: n */
    public final void mo1825n(n60 n60Var) {
        ce1 ce1Var = this.f2007B;
        Context context = this.f2022f;
        int i = n60Var.f10988b;
        ce1Var.getClass();
        int i2 = oe1.f11779e;
        if (!(i == 18 ? true : i == 1 ? oe1.m8112b(context) : false)) {
            m1820f();
        }
        if (this.f2025x) {
            return;
        }
        r45 r45Var = this.f2019c;
        pm2 pm2Var = r45Var.f14577w;
        if (Looper.myLooper() != pm2Var.getLooper()) {
            C0522cg.m1953m("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        pm2Var.removeMessages(1);
        synchronized (r45Var.f14578x) {
            try {
                ArrayList arrayList = r45Var.f14573d;
                ArrayList<fe1> arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = r45Var.f14575f;
                int i3 = atomicInteger.get();
                for (fe1 fe1Var : arrayList2) {
                    if (r45Var.f14574e && atomicInteger.get() == i3) {
                        if (arrayList.contains(fe1Var)) {
                            fe1Var.mo3602b(n60Var);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        r45Var.f14574e = false;
        r45Var.f14575f.incrementAndGet();
    }

    @Override // p000.q35
    /* JADX INFO: renamed from: o */
    public final void mo1826o(int i) {
        if (i == 1) {
            if (!this.f2025x) {
                this.f2025x = true;
                if (this.f2008C == null) {
                    try {
                        ce1 ce1Var = this.f2007B;
                        Context applicationContext = this.f2022f.getApplicationContext();
                        b35 b35Var = new b35(this);
                        ce1Var.getClass();
                        this.f2008C = ce1.m1924i(applicationContext, b35Var);
                    } catch (SecurityException unused) {
                    }
                }
                a35 a35Var = this.f2006A;
                a35Var.sendMessageDelayed(a35Var.obtainMessage(1), this.f2026y);
                a35Var.sendMessageDelayed(a35Var.obtainMessage(2), this.f2027z);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.f2017L.f1636b).toArray(new BasePendingResult[0])) {
            basePendingResult.m2037d(bm0.f1634e);
        }
        r45 r45Var = this.f2019c;
        pm2 pm2Var = r45Var.f14577w;
        if (Looper.myLooper() != pm2Var.getLooper()) {
            C0522cg.m1953m("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        pm2Var.removeMessages(1);
        synchronized (r45Var.f14578x) {
            try {
                r45Var.f14576v = true;
                ArrayList arrayList = r45Var.f14571b;
                ArrayList<ee1> arrayList2 = new ArrayList(arrayList);
                AtomicInteger atomicInteger = r45Var.f14575f;
                int i2 = atomicInteger.get();
                for (ee1 ee1Var : arrayList2) {
                    if (!r45Var.f14574e || atomicInteger.get() != i2) {
                        break;
                        break;
                    } else if (arrayList.contains(ee1Var)) {
                        ee1Var.mo3371c(i);
                    }
                }
                r45Var.f14572c.clear();
                r45Var.f14576v = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        r45Var.f14574e = false;
        r45Var.f14575f.incrementAndGet();
        if (i == 2) {
            m1824k();
        }
    }
}
