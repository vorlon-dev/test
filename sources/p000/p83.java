package p000;

import java.lang.reflect.Array;
import java.net.SocketAddress;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class p83 extends i61 {

    /* JADX INFO: renamed from: e */
    public final rl5 f13249e;

    /* JADX INFO: renamed from: f */
    public i83 f13250f;

    /* JADX INFO: renamed from: v */
    public boolean f13251v;

    /* JADX INFO: renamed from: w */
    public y60 f13252w;

    /* JADX INFO: renamed from: x */
    public n92 f13253x;

    /* JADX INFO: renamed from: y */
    public final AbstractC3062yw f13254y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ q83 f13255z;

    public p83(q83 q83Var, j92 j92Var, ig1 ig1Var) {
        this.f13255z = q83Var;
        n92 n92Var = (n92) j92Var.m6368b();
        if (n92Var != null) {
            this.f13253x = n92Var;
            gg1 gg1Var = new gg1(1, this, n92Var);
            j92 j92VarM6366c = j92.m6366c();
            j92VarM6366c.m6369d(j92Var.f8281b);
            C3045yf c3045yf = j92Var.f8282c;
            jd1.m6448t(c3045yf, "attrs");
            j92VarM6366c.f8282c = c3045yf;
            Object[][] objArr = j92Var.f8283d;
            Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length, 2);
            j92VarM6366c.f8283d = objArr2;
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
            j92VarM6366c.m6367a(gg1Var);
            this.f13249e = ig1Var.mo1846h(new j92(j92VarM6366c.f8281b, j92VarM6366c.f8282c, j92VarM6366c.f8283d));
        } else {
            this.f13249e = ig1Var.mo1846h(j92Var);
        }
        this.f13254y = this.f13249e.mo3079m();
    }

    @Override // p000.i61, p000.rl5
    /* JADX INFO: renamed from: B */
    public final void mo3076B(List list) {
        q83 q83Var = this.f13255z;
        if (q83.m9166g(mo3077k()) && q83.m9166g(list)) {
            if (q83Var.f13986f.containsValue(this.f13250f)) {
                i83 i83Var = this.f13250f;
                i83Var.getClass();
                this.f13250f = null;
                i83Var.f7045f.remove(this);
            }
            SocketAddress socketAddress = (SocketAddress) ((ls0) list.get(0)).f10154a.get(0);
            if (q83Var.f13986f.containsKey(socketAddress)) {
                ((i83) q83Var.f13986f.get(socketAddress)).m4856a(this);
            }
        } else if (!q83.m9166g(mo3077k()) || q83.m9166g(list)) {
            if (!q83.m9166g(mo3077k()) && q83.m9166g(list)) {
                SocketAddress socketAddress2 = (SocketAddress) ((ls0) list.get(0)).f10154a.get(0);
                if (q83Var.f13986f.containsKey(socketAddress2)) {
                    ((i83) q83Var.f13986f.get(socketAddress2)).m4856a(this);
                }
            }
        } else if (q83Var.f13986f.containsKey(m9603j().f10154a.get(0))) {
            i83 i83Var2 = (i83) q83Var.f13986f.get(m9603j().f10154a.get(0));
            i83Var2.getClass();
            this.f13250f = null;
            i83Var2.f7045f.remove(this);
            se3 se3Var = i83Var2.f7041b;
            ((AtomicLong) se3Var.f15404b).set(0L);
            ((AtomicLong) se3Var.f15405c).set(0L);
            se3 se3Var2 = i83Var2.f7042c;
            ((AtomicLong) se3Var2.f15404b).set(0L);
            ((AtomicLong) se3Var2.f15405c).set(0L);
        }
        this.f13249e.mo3076B(list);
    }

    @Override // p000.i61
    /* JADX INFO: renamed from: W */
    public final rl5 mo4517W() {
        return this.f13249e;
    }

    /* JADX INFO: renamed from: X */
    public final void m8797X() {
        this.f13251v = true;
        n92 n92Var = this.f13253x;
        j64 j64Var = j64.f8227o;
        jd1.m6443o(true ^ j64Var.m6332f(), "The error status must not be OK");
        n92Var.mo1907a(new y60(x60.f18735c, j64Var));
        this.f13254y.mo4752r("Subchannel ejected: {0}", new Object[]{this}, 2);
    }

    @Override // p000.rl5
    /* JADX INFO: renamed from: l */
    public final C3045yf mo3078l() {
        i83 i83Var = this.f13250f;
        rl5 rl5Var = this.f13249e;
        if (i83Var == null) {
            return rl5Var.mo3078l();
        }
        C3045yf c3045yfMo3078l = rl5Var.mo3078l();
        c3045yfMo3078l.getClass();
        i83 i83Var2 = this.f13250f;
        IdentityHashMap identityHashMap = new IdentityHashMap(1);
        identityHashMap.put(q83.f13985n, i83Var2);
        for (Map.Entry entry : c3045yfMo3078l.f19636a.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey())) {
                identityHashMap.put((C2956wf) entry.getKey(), entry.getValue());
            }
        }
        return new C3045yf(identityHashMap);
    }

    @Override // p000.i61
    public final String toString() {
        return "OutlierDetectionSubchannel{addresses=" + this.f13249e.mo3077k() + '}';
    }

    @Override // p000.i61, p000.rl5
    /* JADX INFO: renamed from: w */
    public final void mo3082w() {
        i83 i83Var = this.f13250f;
        if (i83Var != null) {
            this.f13250f = null;
            i83Var.f7045f.remove(this);
        }
        super.mo3082w();
    }

    @Override // p000.rl5
    /* JADX INFO: renamed from: x */
    public final void mo3083x(n92 n92Var) {
        if (this.f13253x != null) {
            mo4517W().mo3083x(n92Var);
            return;
        }
        this.f13253x = n92Var;
        mo4517W().mo3083x(new gg1(1, this, n92Var));
    }
}
