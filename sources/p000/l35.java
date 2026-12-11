package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l35 implements ee1, fe1 {

    /* JADX INFO: renamed from: b */
    public final od1 f9651b;

    /* JADX INFO: renamed from: c */
    public final C2910v9 f9652c;

    /* JADX INFO: renamed from: d */
    public final wx4 f9653d;

    /* JADX INFO: renamed from: r */
    public final int f9656r;

    /* JADX INFO: renamed from: s */
    public final z35 f9657s;

    /* JADX INFO: renamed from: t */
    public boolean f9658t;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ he1 f9662x;

    /* JADX INFO: renamed from: a */
    public final LinkedList f9650a = new LinkedList();

    /* JADX INFO: renamed from: e */
    public final HashSet f9654e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final HashMap f9655f = new HashMap();

    /* JADX INFO: renamed from: u */
    public final ArrayList f9659u = new ArrayList();

    /* JADX INFO: renamed from: v */
    public n60 f9660v = null;

    /* JADX INFO: renamed from: w */
    public int f9661w = 0;

    public l35(he1 he1Var, be1 be1Var) {
        this.f9662x = he1Var;
        Looper looper = he1Var.f6556C.getLooper();
        lx4 lx4VarM1431a = be1Var.m1431a();
        C1567ie c1567ie = (C1567ie) lx4VarM1431a.f10255b;
        String str = (String) lx4VarM1431a.f10256c;
        String str2 = (String) lx4VarM1431a.f10257d;
        u24 u24Var = u24.f16683a;
        kz0 kz0Var = new kz0(c1567ie, null, str, str2, u24Var);
        gk5 gk5Var = be1Var.f1476d.f15952a;
        lh0.m7228k(gk5Var);
        od1 od1VarMo4223b = gk5Var.mo4223b(be1Var.f1473a, looper, kz0Var, be1Var.f1477e, this, this);
        gr3 gr3Var = be1Var.f1475c;
        if (gr3Var == null || !(od1VarMo4223b instanceof AbstractC3053yn)) {
            String str3 = be1Var.f1474b;
            if (str3 != null && (od1VarMo4223b instanceof AbstractC3053yn)) {
                od1VarMo4223b.f19876x = str3;
            }
        } else {
            od1VarMo4223b.f19877y = gr3Var;
        }
        this.f9651b = od1VarMo4223b;
        this.f9652c = be1Var.f1478f;
        this.f9653d = new wx4(17);
        this.f9656r = be1Var.f1480h;
        if (!od1VarMo4223b.mo9928t()) {
            this.f9657s = null;
            return;
        }
        Context context = he1Var.f6562e;
        pm2 pm2Var = he1Var.f6556C;
        lx4 lx4VarM1431a2 = be1Var.m1431a();
        this.f9657s = new z35(context, pm2Var, new kz0((C1567ie) lx4VarM1431a2.f10255b, null, (String) lx4VarM1431a2.f10256c, (String) lx4VarM1431a2.f10257d, u24Var));
    }

    /* JADX INFO: renamed from: a */
    public final void m7074a() {
        od1 od1Var = this.f9651b;
        he1 he1Var = this.f9662x;
        lh0.m7224g(he1Var.f6556C);
        this.f9660v = null;
        m7082k(n60.f10986f);
        if (this.f9658t) {
            pm2 pm2Var = he1Var.f6556C;
            C2910v9 c2910v9 = this.f9652c;
            pm2Var.removeMessages(11, c2910v9);
            he1Var.f6556C.removeMessages(9, c2910v9);
            this.f9658t = false;
        }
        Iterator it = this.f9655f.values().iterator();
        while (it.hasNext()) {
            u11 u11Var = ((y35) it.next()).f19366a;
            if (m7083l((sw0[]) u11Var.f16668d) != null) {
                it.remove();
            } else {
                try {
                    ((jf4) ((C2635p) u11Var.f16669e).f13039b).accept(od1Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    mo3371c(3);
                    od1Var.m11715e("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException e) {
                    e = e;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                } catch (RuntimeException e2) {
                    e = e2;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                }
            }
        }
        m7077f();
        m7081j();
    }

    @Override // p000.fe1
    /* JADX INFO: renamed from: b */
    public final void mo3602b(n60 n60Var) {
        m7085n(n60Var, null);
    }

    @Override // p000.ee1
    /* JADX INFO: renamed from: c */
    public final void mo3371c(int i) {
        he1 he1Var = this.f9662x;
        if (Looper.myLooper() == he1Var.f6556C.getLooper()) {
            m7075d(i);
        } else {
            he1Var.f6556C.post(new RunnableC2350j2(this, i, 3));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7075d(int i) {
        lh0.m7224g(this.f9662x.f6556C);
        this.f9660v = null;
        this.f9658t = true;
        String str = this.f9651b.f19858f;
        wx4 wx4Var = this.f9653d;
        wx4Var.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        wx4Var.m11110A(true, new Status(20, sb.toString(), null, null));
        C2910v9 c2910v9 = this.f9652c;
        he1 he1Var = this.f9662x;
        pm2 pm2Var = he1Var.f6556C;
        pm2Var.sendMessageDelayed(Message.obtain(pm2Var, 9, c2910v9), 5000L);
        pm2 pm2Var2 = he1Var.f6556C;
        pm2Var2.sendMessageDelayed(Message.obtain(pm2Var2, 11, c2910v9), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) he1Var.f6564v.f1636b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f9655f.values().iterator();
        while (it.hasNext()) {
            ((y35) it.next()).getClass();
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7076e(n60 n60Var) {
        synchronized (he1.f6552G) {
            try {
                he1 he1Var = this.f9662x;
                int i = 0;
                if (he1Var.f6568z == null || !he1Var.f6554A.contains(this.f9652c)) {
                    return false;
                }
                r25 r25Var = he1Var.f6568z;
                int i2 = this.f9656r;
                r25Var.getClass();
                q45 q45Var = new q45(n60Var, i2);
                AtomicReference atomicReference = r25Var.f14536b;
                do {
                    if (atomicReference.compareAndSet(null, q45Var)) {
                        r25Var.f14537c.post(new t45(i, r25Var, q45Var));
                        break;
                    }
                } while (atomicReference.get() == null);
                he1Var.f6563f.m1930h(he1Var.f6562e, n60Var, true);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7077f() {
        LinkedList linkedList = this.f9650a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            l45 l45Var = (l45) arrayList.get(i);
            if (!this.f9651b.m11718r()) {
                return;
            }
            if (m7078g(l45Var)) {
                linkedList.remove(l45Var);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m7078g(l45 l45Var) {
        if (!(l45Var instanceof u35)) {
            wx4 wx4Var = this.f9653d;
            od1 od1Var = this.f9651b;
            l45Var.mo3302c(wx4Var, od1Var.mo9928t());
            try {
                l45Var.mo3303d(this);
                return true;
            } catch (DeadObjectException unused) {
                mo3371c(1);
                od1Var.m11715e("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        u35 u35Var = (u35) l45Var;
        sw0 sw0VarM7083l = m7083l(u35Var.mo4422f(this));
        if (sw0VarM7083l == null) {
            wx4 wx4Var2 = this.f9653d;
            od1 od1Var2 = this.f9651b;
            l45Var.mo3302c(wx4Var2, od1Var2.mo9928t());
            try {
                l45Var.mo3303d(this);
                return true;
            } catch (DeadObjectException unused2) {
                mo3371c(1);
                od1Var2.m11715e("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.f9651b.getClass().getName();
        String str = sw0VarM7083l.f15716a;
        long jM9918i = sw0VarM7083l.m9918i();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(jM9918i).length() + 2);
        ba0.m1356B(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(jM9918i);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        he1 he1Var = this.f9662x;
        if (!he1Var.f6557D || !u35Var.mo4423g(this)) {
            u35Var.mo3301b(new vo4(sw0VarM7083l));
            return true;
        }
        int iMo4424h = u35Var.mo4424h(this);
        m35 m35Var = new m35(this.f9652c, sw0VarM7083l);
        ArrayList arrayList = this.f9659u;
        int iIndexOf = arrayList.indexOf(m35Var);
        if (iIndexOf >= 0) {
            m35 m35Var2 = (m35) arrayList.get(iIndexOf);
            he1Var.f6556C.removeMessages(15, m35Var2);
            he1Var.f6556C.sendMessageDelayed(Message.obtain(he1Var.f6556C, 15, m35Var2), 5000L);
            return false;
        }
        arrayList.add(m35Var);
        he1Var.f6556C.sendMessageDelayed(Message.obtain(he1Var.f6556C, 15, m35Var), 5000L);
        he1Var.f6556C.sendMessageDelayed(Message.obtain(he1Var.f6556C, 16, m35Var), 120000L);
        n60 n60Var = new n60(1, 2, null, null, Integer.valueOf(iMo4424h));
        if (m7076e(n60Var)) {
            String str2 = sw0VarM7083l.f15716a;
            long jM9918i2 = sw0VarM7083l.m9918i();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(jM9918i2).length());
            sb2.append("A dialog should be displayed for missing feature: ");
            sb2.append(str2);
            sb2.append(", version: ");
            sb2.append(jM9918i2);
            Log.w("GoogleApiManager", sb2.toString());
            return false;
        }
        if (!he1Var.m4504g(n60Var, this.f9656r)) {
            return false;
        }
        String str3 = sw0VarM7083l.f15716a;
        long jM9918i3 = sw0VarM7083l.m9918i();
        StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(jM9918i3).length());
        sb3.append("Notification displayed for missing feature: ");
        sb3.append(str3);
        sb3.append(", version: ");
        sb3.append(jM9918i3);
        Log.w("GoogleApiManager", sb3.toString());
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final void m7079h(Status status, Exception exc, boolean z) {
        lh0.m7224g(this.f9662x.f6556C);
        if ((status == null) == (exc == null)) {
            C0522cg.m1952l("Status XOR exception should be null");
            return;
        }
        Iterator it = this.f9650a.iterator();
        while (it.hasNext()) {
            l45 l45Var = (l45) it.next();
            if (!z || l45Var.f9676a == 2) {
                if (status != null) {
                    l45Var.mo3300a(status);
                } else {
                    l45Var.mo3301b(exc);
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m7080i(Status status) {
        lh0.m7224g(this.f9662x.f6556C);
        m7079h(status, null, false);
    }

    /* JADX INFO: renamed from: j */
    public final void m7081j() {
        he1 he1Var = this.f9662x;
        pm2 pm2Var = he1Var.f6556C;
        C2910v9 c2910v9 = this.f9652c;
        pm2Var.removeMessages(12, c2910v9);
        pm2 pm2Var2 = he1Var.f6556C;
        pm2Var2.sendMessageDelayed(pm2Var2.obtainMessage(12, c2910v9), he1Var.f6558a);
    }

    /* JADX INFO: renamed from: k */
    public final void m7082k(n60 n60Var) {
        HashSet hashSet = this.f9654e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        if (it.next() != null) {
            xh2.m11303i();
            return;
        }
        if (im4.m4992k(n60Var, n60.f10986f)) {
            od1 od1Var = this.f9651b;
            if (!od1Var.m11718r() || od1Var.f19859g == null) {
                gu0.m4315f("Failed to connect when checking package");
                return;
            }
        }
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public final sw0 m7083l(sw0[] sw0VarArr) {
        if (sw0VarArr != null && sw0VarArr.length != 0) {
            ev5 ev5Var = this.f9651b.f19851B;
            sw0[] sw0VarArr2 = ev5Var == null ? null : ev5Var.f4617b;
            if (sw0VarArr2 == null) {
                sw0VarArr2 = new sw0[0];
            }
            C1478ge c1478ge = new C1478ge(sw0VarArr2.length);
            for (sw0 sw0Var : sw0VarArr2) {
                c1478ge.put(sw0Var.f15716a, Long.valueOf(sw0Var.m9918i()));
            }
            for (sw0 sw0Var2 : sw0VarArr) {
                Long l = (Long) c1478ge.get(sw0Var2.f15716a);
                if (l == null || l.longValue() < sw0Var2.m9918i()) {
                    return sw0Var2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final void m7084m(n60 n60Var) {
        lh0.m7224g(this.f9662x.f6556C);
        od1 od1Var = this.f9651b;
        String name = od1Var.getClass().getName();
        String strValueOf = String.valueOf(n60Var);
        od1 od1Var2 = od1Var;
        od1Var2.m11715e(ba0.m1380s(new StringBuilder(name.length() + 25 + strValueOf.length()), "onSignInFailed for ", name, " with ", strValueOf));
        m7085n(n60Var, null);
    }

    /* JADX INFO: renamed from: n */
    public final void m7085n(n60 n60Var, RuntimeException runtimeException) {
        t24 t24Var;
        he1 he1Var = this.f9662x;
        lh0.m7224g(he1Var.f6556C);
        z35 z35Var = this.f9657s;
        if (z35Var != null && (t24Var = z35Var.f20277r) != null) {
            t24Var.m11714d();
        }
        lh0.m7224g(this.f9662x.f6556C);
        this.f9660v = null;
        SparseIntArray sparseIntArray = (SparseIntArray) he1Var.f6564v.f1636b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        m7082k(n60Var);
        if ((this.f9651b instanceof x45) && n60Var.f10988b != 24) {
            he1Var.f6559b = true;
            pm2 pm2Var = he1Var.f6556C;
            pm2Var.sendMessageDelayed(pm2Var.obtainMessage(19), 300000L);
        }
        int i = n60Var.f10988b;
        if (i == 4) {
            m7080i(he1.f6551F);
            return;
        }
        if (i == 25) {
            m7080i(he1.m4498c(this.f9652c, n60Var));
            return;
        }
        LinkedList linkedList = this.f9650a;
        if (linkedList.isEmpty()) {
            this.f9660v = n60Var;
            return;
        }
        if (runtimeException != null) {
            lh0.m7224g(he1Var.f6556C);
            m7079h(null, runtimeException, false);
            return;
        }
        boolean z = he1Var.f6557D;
        C2910v9 c2910v9 = this.f9652c;
        if (!z) {
            m7080i(he1.m4498c(c2910v9, n60Var));
            return;
        }
        m7079h(he1.m4498c(c2910v9, n60Var), null, true);
        if (linkedList.isEmpty() || m7076e(n60Var) || he1Var.m4504g(n60Var, this.f9656r)) {
            return;
        }
        if (n60Var.f10988b == 18) {
            this.f9658t = true;
        }
        if (!this.f9658t) {
            m7080i(he1.m4498c(c2910v9, n60Var));
        } else {
            pm2 pm2Var2 = he1Var.f6556C;
            pm2Var2.sendMessageDelayed(Message.obtain(pm2Var2, 9, c2910v9), 5000L);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m7086o(l45 l45Var) {
        lh0.m7224g(this.f9662x.f6556C);
        boolean zM11718r = this.f9651b.m11718r();
        LinkedList linkedList = this.f9650a;
        if (zM11718r) {
            if (m7078g(l45Var)) {
                m7081j();
                return;
            } else {
                linkedList.add(l45Var);
                return;
            }
        }
        linkedList.add(l45Var);
        n60 n60Var = this.f9660v;
        if (n60Var == null || !n60Var.m7671i()) {
            m7088q();
        } else {
            m7085n(this.f9660v, null);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m7087p() {
        he1 he1Var = this.f9662x;
        lh0.m7224g(he1Var.f6556C);
        Status status = he1.f6550E;
        m7080i(status);
        int i = 0;
        this.f9653d.m11110A(false, status);
        for (w82 w82Var : (w82[]) this.f9655f.keySet().toArray(new w82[0])) {
            m7086o(new h45(w82Var, new TaskCompletionSource()));
        }
        m7082k(new n60(4, null, null));
        if (this.f9651b.m11718r()) {
            he1Var.f6556C.post(new k35(new kd1(this, 25), i));
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m7088q() {
        he1 he1Var = this.f9662x;
        lh0.m7224g(he1Var.f6556C);
        od1 od1Var = this.f9651b;
        if (od1Var.m11718r()) {
            return;
        }
        od1 od1Var2 = od1Var;
        if (od1Var2.m11719s()) {
            return;
        }
        try {
            int iM1569y = he1Var.f6564v.m1569y(he1Var.f6562e, od1Var);
            if (iM1569y != 0) {
                n60 n60Var = new n60(iM1569y, null, null);
                String name = od1Var.getClass().getName();
                String string = n60Var.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + string.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(string);
                Log.w("GoogleApiManager", sb.toString());
                m7085n(n60Var, null);
                return;
            }
            n35 n35Var = new n35(he1Var, od1Var, this.f9652c);
            if (od1Var.mo9928t()) {
                z35 z35Var = this.f9657s;
                lh0.m7228k(z35Var);
                t24 t24Var = z35Var.f20277r;
                if (t24Var != null) {
                    t24Var.m11714d();
                }
                kz0 kz0Var = z35Var.f20276f;
                kz0Var.f9550v = Integer.valueOf(System.identityHashCode(z35Var));
                p25 p25Var = z35Var.f20274d;
                Context context = z35Var.f20272b;
                Handler handler = z35Var.f20273c;
                z35Var.f20277r = (t24) p25Var.mo4223b(context, handler.getLooper(), kz0Var, (u24) kz0Var.f9549f, z35Var, z35Var);
                z35Var.f20278s = n35Var;
                Set set = z35Var.f20275e;
                if (set == null || set.isEmpty()) {
                    handler.post(new k35(z35Var));
                } else {
                    t24 t24Var2 = z35Var.f20277r;
                    t24Var2.getClass();
                    t24Var2.m11713b(new C3009xn(t24Var2));
                }
            }
            try {
                od1Var2.m11713b(n35Var);
            } catch (SecurityException e) {
                m7085n(new n60(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            m7085n(new n60(10, null, null), e2);
        }
    }

    @Override // p000.ee1
    /* JADX INFO: renamed from: u */
    public final void mo3372u(Bundle bundle) {
        he1 he1Var = this.f9662x;
        if (Looper.myLooper() == he1Var.f6556C.getLooper()) {
            m7074a();
        } else {
            he1Var.f6556C.post(new RunnableC0022af(this, 29));
        }
    }
}
