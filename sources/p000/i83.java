package p000;

import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class i83 {

    /* JADX INFO: renamed from: a */
    public l83 f7040a;

    /* JADX INFO: renamed from: d */
    public Long f7043d;

    /* JADX INFO: renamed from: e */
    public int f7044e;

    /* JADX INFO: renamed from: b */
    public volatile se3 f7041b = new se3(12);

    /* JADX INFO: renamed from: c */
    public se3 f7042c = new se3(12);

    /* JADX INFO: renamed from: f */
    public final HashSet f7045f = new HashSet();

    public i83(l83 l83Var) {
        this.f7040a = l83Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4856a(p83 p83Var) {
        if (m4859d() && !p83Var.f13251v) {
            p83Var.m8797X();
        } else if (!m4859d() && p83Var.f13251v) {
            p83Var.f13251v = false;
            y60 y60Var = p83Var.f13252w;
            if (y60Var != null) {
                p83Var.f13253x.mo1907a(y60Var);
                p83Var.f13254y.mo4752r("Subchannel unejected: {0}", new Object[]{p83Var}, 2);
            }
        }
        p83Var.f13250f = this;
        this.f7045f.add(p83Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m4857b(long j) {
        this.f7043d = Long.valueOf(j);
        this.f7044e++;
        Iterator it = this.f7045f.iterator();
        while (it.hasNext()) {
            ((p83) it.next()).m8797X();
        }
    }

    /* JADX INFO: renamed from: c */
    public final long m4858c() {
        return ((AtomicLong) this.f7042c.f15405c).get() + ((AtomicLong) this.f7042c.f15404b).get();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4859d() {
        return this.f7043d != null;
    }

    /* JADX INFO: renamed from: e */
    public final void m4860e() {
        jd1.m6401A(this.f7043d != null, "not currently ejected");
        this.f7043d = null;
        for (p83 p83Var : this.f7045f) {
            p83Var.f13251v = false;
            y60 y60Var = p83Var.f13252w;
            if (y60Var != null) {
                p83Var.f13253x.mo1907a(y60Var);
                p83Var.f13254y.mo4752r("Subchannel unejected: {0}", new Object[]{p83Var}, 2);
            }
        }
    }

    public final String toString() {
        return "AddressTracker{subchannels=" + this.f7045f + '}';
    }
}
