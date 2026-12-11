package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lb3 extends p92 {

    /* JADX INFO: renamed from: a */
    public static final boolean f9766a;

    static {
        f9766a = !vx5.m10777r(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST")) && Boolean.parseBoolean(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST"));
    }

    @Override // p000.p92
    /* JADX INFO: renamed from: a */
    public final String mo4726a() {
        return "pick_first";
    }

    @Override // p000.p92
    /* JADX INFO: renamed from: b */
    public final o92 mo4727b(gk5 gk5Var) {
        return f9766a ? new hb3(gk5Var) : new kb3(gk5Var);
    }

    @Override // p000.p92
    /* JADX INFO: renamed from: c */
    public final jr2 mo4728c(Map map) {
        try {
            return new jr2(new ib3(dc0.m2979U("shuffleAddressList", map)));
        } catch (RuntimeException e) {
            return new jr2(j64.f8227o.m6333g(e).m6334h("Failed parsing configuration for pick_first"));
        }
    }
}
