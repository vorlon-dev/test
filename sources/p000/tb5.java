package p000;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tb5 {

    /* JADX INFO: renamed from: c */
    public static final tb5 f16027c = new tb5();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f16029b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final gr3 f16028a = new gr3(2, (byte) 0);

    /* JADX INFO: renamed from: a */
    public final yb5 m10008a(Class cls) {
        yb5 nb5Var;
        ConcurrentHashMap concurrentHashMap = this.f16029b;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (yb5) obj;
        }
        gr3 gr3Var = this.f16028a;
        gr3Var.getClass();
        xp0 xp0Var = zb5.f20423a;
        if (!aa5.class.isAssignableFrom(cls)) {
            int i = q85.f13994a;
        }
        wb5 wb5VarZzc = ((v45) gr3Var.f6099b).zzc(cls);
        if ((wb5VarZzc.f18210d & 2) == 2) {
            int i2 = q85.f13994a;
            xp0 xp0Var2 = zb5.f20423a;
            dl4 dl4Var = r95.f14664a;
            nb5Var = new nb5(xp0Var2, wb5VarZzc.f18207a);
        } else {
            int i3 = q85.f13994a;
            int i4 = ob5.f11714a;
            int i5 = ra5.f14677a;
            xp0 xp0Var3 = zb5.f20423a;
            dl4 dl4Var2 = wb5VarZzc.m10975a() + (-1) != 1 ? r95.f14664a : null;
            int i6 = bb5.f1435a;
            nb5Var = lb5.m7147x(wb5VarZzc, xp0Var3, dl4Var2);
        }
        yb5 yb5Var = (yb5) concurrentHashMap.putIfAbsent(cls, nb5Var);
        return yb5Var != null ? yb5Var : nb5Var;
    }
}
