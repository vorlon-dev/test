package p000;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fi5 {

    /* JADX INFO: renamed from: c */
    public static final fi5 f5076c = new fi5();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f5078b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final v45 f5077a = new v45(6, (byte) 0);

    /* JADX INFO: renamed from: a */
    public final gi5 m3636a(Class cls) {
        gi5 gi5VarM11606p;
        ConcurrentHashMap concurrentHashMap = this.f5078b;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (gi5) obj;
        }
        v45 v45Var = this.f5077a;
        v45Var.getClass();
        jk4 jk4Var = i15.f6918k;
        mh5.class.isAssignableFrom(cls);
        ((jg1) v45Var.f17465b).getClass();
        if (!mh5.class.isAssignableFrom(cls)) {
            C0522cg.m1952l("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            hi5 hi5Var = (hi5) mh5.m7483f(cls.asSubclass(mh5.class)).mo1410d(3);
            if ((hi5Var.f6628d & 2) == 2) {
                gi5VarM11606p = new ci5(hi5Var.f6625a);
            } else {
                if (wh5.f18356a[ba0.m1357C(hi5Var.m4523a())] == 1) {
                    jk4Var = null;
                }
                gi5VarM11606p = yh5.m11606p(hi5Var, jk4Var);
            }
            byte[] bArr = oh5.f11836a;
            gi5 gi5Var = (gi5) concurrentHashMap.putIfAbsent(cls, gi5VarM11606p);
            return gi5Var != null ? gi5Var : gi5VarM11606p;
        } catch (Exception e) {
            xh2.m11308n("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }
}
