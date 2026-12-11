package p000;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nh3 {

    /* JADX INFO: renamed from: c */
    public static final nh3 f11159c = new nh3();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f11161b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final r55 f11160a = new r55(1);

    /* JADX INFO: renamed from: a */
    public final wt3 m7734a(Class cls) {
        ev0 ev0Var;
        wt3 wt3VarM9531s;
        Class cls2;
        ly1.m7349a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f11161b;
        wt3 wt3Var = (wt3) concurrentHashMap.get(cls);
        if (wt3Var != null) {
            return wt3Var;
        }
        r55 r55Var = this.f11160a;
        r55Var.getClass();
        Class cls3 = zt3.f20741a;
        if (!kb1.class.isAssignableFrom(cls) && (cls2 = zt3.f20741a) != null && !cls2.isAssignableFrom(cls)) {
            C0522cg.m1952l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        tk3 tk3VarMessageInfoFor = ((og2) r55Var.f14600b).messageInfoFor(cls);
        if ((tk3VarMessageInfoFor.f16173d & 2) == 2) {
            if (kb1.class.isAssignableFrom(cls)) {
                wt3VarM9531s = new sk2(zt3.f20743c, fv0.f5417a, tk3VarMessageInfoFor.f16170a);
            } else {
                ko4 ko4Var = zt3.f20742b;
                ev0 ev0Var2 = fv0.f5418b;
                if (ev0Var2 == null) {
                    C0522cg.m1953m("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                wt3VarM9531s = new sk2(ko4Var, ev0Var2, tk3VarMessageInfoFor.f16170a);
            }
        } else if (kb1.class.isAssignableFrom(cls)) {
            ts2 ts2Var = us2.f17162b;
            c82 c82Var = d82.f3506b;
            ko4 ko4Var2 = zt3.f20743c;
            ev0 ev0Var3 = ba0.m1357C(tk3VarMessageInfoFor.m10068a()) != 1 ? fv0.f5417a : null;
            ah2 ah2Var = bh2.f1543b;
            if (!(tk3VarMessageInfoFor instanceof tk3)) {
                int[] iArr = rk2.f14832n;
                xh2.m11303i();
                return null;
            }
            wt3VarM9531s = rk2.m9531s(tk3VarMessageInfoFor, ts2Var, c82Var, ko4Var2, ev0Var3, ah2Var);
        } else {
            ts2 ts2Var2 = us2.f17161a;
            c82 c82Var2 = d82.f3505a;
            ko4 ko4Var3 = zt3.f20742b;
            if (ba0.m1357C(tk3VarMessageInfoFor.m10068a()) != 1) {
                ev0 ev0Var4 = fv0.f5418b;
                if (ev0Var4 == null) {
                    C0522cg.m1953m("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                ev0Var = ev0Var4;
            } else {
                ev0Var = null;
            }
            ah2 ah2Var2 = bh2.f1542a;
            if (!(tk3VarMessageInfoFor instanceof tk3)) {
                int[] iArr2 = rk2.f14832n;
                xh2.m11303i();
                return null;
            }
            wt3VarM9531s = rk2.m9531s(tk3VarMessageInfoFor, ts2Var2, c82Var2, ko4Var3, ev0Var, ah2Var2);
        }
        wt3 wt3Var2 = (wt3) concurrentHashMap.putIfAbsent(cls, wt3VarM9531s);
        return wt3Var2 != null ? wt3Var2 : wt3VarM9531s;
    }
}
