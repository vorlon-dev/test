package p000;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: renamed from: kf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class C2412kf extends ze4 {
    private static final C1437ff Companion = new C1437ff();

    /* JADX INFO: renamed from: h */
    public static final ReentrantLock f9149h;

    /* JADX INFO: renamed from: i */
    public static final Condition f9150i;

    /* JADX INFO: renamed from: j */
    public static final long f9151j;

    /* JADX INFO: renamed from: k */
    public static final long f9152k;

    /* JADX INFO: renamed from: l */
    public static C2412kf f9153l;

    /* JADX INFO: renamed from: e */
    public int f9154e;

    /* JADX INFO: renamed from: f */
    public C2412kf f9155f;

    /* JADX INFO: renamed from: g */
    public long f9156g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f9149h = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        conditionNewCondition.getClass();
        f9150i = conditionNewCondition;
        f9151j = 60000L;
        f9152k = TimeUnit.MILLISECONDS.toNanos(60000L);
    }

    /* JADX INFO: renamed from: j */
    public final void m6751j() {
        long j = this.f20466c;
        boolean z = this.f20464a;
        if (j != 0 || z) {
            ReentrantLock reentrantLock = f9149h;
            reentrantLock.lock();
            try {
                if (this.f9154e != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f9154e = 1;
                C1437ff.m3606a(Companion, this, j, z);
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m6752k() {
        ReentrantLock reentrantLock = f9149h;
        reentrantLock.lock();
        try {
            int i = this.f9154e;
            this.f9154e = 0;
            if (i != 1) {
                boolean z = i == 2;
                reentrantLock.unlock();
                return z;
            }
            Companion.getClass();
            C2412kf c2412kf = f9153l;
            while (c2412kf != null) {
                C2412kf c2412kf2 = c2412kf.f9155f;
                if (c2412kf2 == this) {
                    c2412kf.f9155f = this.f9155f;
                    this.f9155f = null;
                    reentrantLock.unlock();
                    return false;
                }
                c2412kf = c2412kf2;
            }
            throw new IllegalStateException("node was not found in the queue");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public void mo3298l() {
    }
}
