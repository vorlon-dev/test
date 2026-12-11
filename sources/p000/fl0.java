package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fl0 implements l00, mm1 {

    /* JADX INFO: renamed from: a */
    public volatile boolean f5116a;

    /* JADX INFO: renamed from: b */
    public final Object f5117b;

    /* JADX INFO: renamed from: c */
    public Collection f5118c;

    public fl0() {
        this.f5116a = false;
        this.f5117b = new ConcurrentHashMap();
        this.f5118c = new LinkedBlockingQueue();
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: a */
    public void mo1547a(fl2 fl2Var) {
        m3662d(new t45(19, this, fl2Var));
    }

    @Override // p000.mm1
    /* JADX INFO: renamed from: b */
    public synchronized yc2 mo3661b(String str) {
        q94 q94Var;
        q94Var = (q94) ((ConcurrentHashMap) this.f5117b).get(str);
        if (q94Var == null) {
            q94Var = new q94(str, (LinkedBlockingQueue) this.f5118c, this.f5116a);
            ((ConcurrentHashMap) this.f5117b).put(str, q94Var);
        }
        return q94Var;
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: c */
    public void mo1549c(kl5 kl5Var) {
        if (this.f5116a) {
            ((l00) this.f5117b).mo1549c(kl5Var);
        } else {
            m3662d(new t45(18, this, kl5Var));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m3662d(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f5116a) {
                    runnable.run();
                } else {
                    ((List) this.f5118c).add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: g */
    public void mo1552g() {
        if (this.f5116a) {
            ((l00) this.f5117b).mo1552g();
        } else {
            m3662d(new RunnableC0022af(this, 4));
        }
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: h */
    public void mo1553h(j64 j64Var, k00 k00Var, fl2 fl2Var) {
        m3662d(new RunnableC2679q(this, j64Var, k00Var, fl2Var, 2));
    }

    public fl0(l00 l00Var) {
        this.f5118c = new ArrayList();
        this.f5117b = l00Var;
    }
}
