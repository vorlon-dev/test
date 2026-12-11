package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class y93 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public final kh1 f19484a;

    /* JADX INFO: renamed from: b */
    public final u93 f19485b;

    /* JADX INFO: renamed from: c */
    public final v93 f19486c;

    /* JADX INFO: renamed from: d */
    public lc4 f19487d;

    /* JADX INFO: renamed from: e */
    public final int f19488e;

    public y93(y93 y93Var) {
        new ReentrantLock();
        y93Var.f19484a.getClass();
        this.f19484a = new kh1();
        y93Var.f19485b.getClass();
        this.f19485b = new u93(0);
        v93 v93Var = y93Var.f19486c;
        this.f19486c = new v93(v93Var.f17547a, v93Var.f17548b);
        this.f19488e = y93Var.f19488e;
        lc4 lc4VarM11540a = y93Var.m11540a();
        lc4 lc4Var = lc4VarM11540a.f9793b;
        HashMap map = lc4VarM11540a.f9792a;
        ArrayList arrayList = lc4VarM11540a.f9794c;
        lc4 lc4Var2 = new lc4(lc4Var, arrayList == null ? null : new ArrayList(arrayList));
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                HashMap map2 = new HashMap(((Map) entry.getValue()).size());
                for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                    map2.put((String) entry2.getKey(), ((ic4) entry2.getValue()).clone());
                }
                lc4Var2.f9792a.put((String) entry.getKey(), map2);
            }
        }
        this.f19487d = lc4Var2;
    }

    /* JADX INFO: renamed from: a */
    public final lc4 m11540a() {
        if (this.f19487d == null) {
            this.f19484a.getClass();
            this.f19487d = new lc4(lc4.f9791d, null);
        }
        return this.f19487d;
    }

    public final Object clone() {
        return new y93(this);
    }

    public y93(kh1 kh1Var) {
        new ReentrantLock();
        this.f19484a = kh1Var;
        this.f19486c = v93.f17545c;
        this.f19485b = new u93(0);
        this.f19488e = 512;
    }
}
