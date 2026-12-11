package p000;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o22 implements vr0 {

    /* JADX INFO: renamed from: f */
    public static final m22 f11548f;

    /* JADX INFO: renamed from: g */
    public static final m22 f11549g;

    /* JADX INFO: renamed from: a */
    public final HashMap f11551a;

    /* JADX INFO: renamed from: b */
    public final HashMap f11552b;

    /* JADX INFO: renamed from: c */
    public final l22 f11553c;

    /* JADX INFO: renamed from: d */
    public boolean f11554d;

    /* JADX INFO: renamed from: e */
    public static final l22 f11547e = new l22(0);

    /* JADX INFO: renamed from: h */
    public static final n22 f11550h = new n22();

    /* JADX WARN: Type inference failed for: r0v1, types: [m22] */
    /* JADX WARN: Type inference failed for: r0v2, types: [m22] */
    static {
        final int i = 0;
        f11548f = new qq4() { // from class: m22
            @Override // p000.ur0
            /* JADX INFO: renamed from: a */
            public final void mo368a(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        ((rq4) obj2).mo9216b((String) obj);
                        break;
                    default:
                        ((rq4) obj2).mo9217c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i2 = 1;
        f11549g = new qq4() { // from class: m22
            @Override // p000.ur0
            /* JADX INFO: renamed from: a */
            public final void mo368a(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        ((rq4) obj2).mo9216b((String) obj);
                        break;
                    default:
                        ((rq4) obj2).mo9217c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public o22() {
        HashMap map = new HashMap();
        this.f11551a = map;
        HashMap map2 = new HashMap();
        this.f11552b = map2;
        this.f11553c = f11547e;
        this.f11554d = false;
        map2.put(String.class, f11548f);
        map.remove(String.class);
        map2.put(Boolean.class, f11549g);
        map.remove(Boolean.class);
        map2.put(Date.class, f11550h);
        map.remove(Date.class);
    }

    /* JADX INFO: renamed from: a */
    public final vr0 m7944a(Class cls, m13 m13Var) {
        this.f11551a.put(cls, m13Var);
        this.f11552b.remove(cls);
        return this;
    }
}
