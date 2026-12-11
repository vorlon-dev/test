package p000;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ct0 implements i84, gi3 {

    /* JADX INFO: renamed from: a */
    public final HashMap f3255a;

    /* JADX INFO: renamed from: b */
    public ArrayDeque f3256b;

    /* JADX INFO: renamed from: c */
    public final xn4 f3257c;

    public ct0() {
        xn4 xn4Var = xn4.f19083a;
        this.f3255a = new HashMap();
        this.f3256b = new ArrayDeque();
        this.f3257c = xn4Var;
    }

    @Override // p000.gi3
    /* JADX INFO: renamed from: a */
    public final void mo2787a(bt0 bt0Var) {
        Set<Map.Entry> setEntrySet;
        bt0Var.getClass();
        synchronized (this) {
            try {
                ArrayDeque arrayDeque = this.f3256b;
                if (arrayDeque != null) {
                    arrayDeque.add(bt0Var);
                    return;
                }
                synchronized (this) {
                    try {
                        Map map = (Map) this.f3255a.get(kf0.class);
                        setEntrySet = map == null ? Collections.EMPTY_SET : map.entrySet();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                for (Map.Entry entry : setEntrySet) {
                    ((Executor) entry.getValue()).execute(new RunnableC2780s6(29, entry, bt0Var));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m2788b(Executor executor, gt0 gt0Var) {
        try {
            executor.getClass();
            if (!this.f3255a.containsKey(kf0.class)) {
                this.f3255a.put(kf0.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f3255a.get(kf0.class)).put(gt0Var, executor);
        } catch (Throwable th) {
            throw th;
        }
    }
}
