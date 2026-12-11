package okhttp3.internal.publicsuffix;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import p000.AbstractC3062yw;
import p000.C1545hu;
import p000.h44;
import p000.ll3;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BasePublicSuffixList implements PublicSuffixList {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f12659a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final CountDownLatch f12660b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c */
    public C1545hu f12661c;

    /* JADX INFO: renamed from: d */
    public C1545hu f12662d;

    /* JADX INFO: renamed from: a */
    public final C1545hu m8512a() {
        C1545hu c1545hu = this.f12661c;
        if (c1545hu != null) {
            return c1545hu;
        }
        nz1.m7896L("bytes");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public abstract h44 mo8511b();

    /* JADX INFO: renamed from: c */
    public final void m8513c() {
        try {
            h44 h44VarMo8511b = mo8511b();
            h44VarMo8511b.getClass();
            ll3 ll3Var = new ll3(h44VarMo8511b);
            try {
                C1545hu c1545huMo1218A = ll3Var.mo1218A(ll3Var.readInt());
                C1545hu c1545huMo1218A2 = ll3Var.mo1218A(ll3Var.readInt());
                Unit unit = Unit.INSTANCE;
                ll3Var.close();
                synchronized (this) {
                    c1545huMo1218A.getClass();
                    this.f12661c = c1545huMo1218A;
                    c1545huMo1218A2.getClass();
                    this.f12662d = c1545huMo1218A2;
                }
                this.f12660b.countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC3062yw.m11776e(ll3Var, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.f12660b.countDown();
            throw th3;
        }
    }
}
