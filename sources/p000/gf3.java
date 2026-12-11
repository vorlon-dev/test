package p000;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gf3 extends kb1 {
    private static final gf3 DEFAULT_INSTANCE;
    private static volatile z93 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private ky1 strings_ = oh3.f11832d;

    static {
        gf3 gf3Var = new gf3();
        DEFAULT_INSTANCE = gf3Var;
        kb1.m6710j(gf3.class, gf3Var);
    }

    /* JADX INFO: renamed from: l */
    public static void m4150l(gf3 gf3Var, Set set) {
        ky1 ky1Var = gf3Var.strings_;
        if (!((oh3) ky1Var).f11833a) {
            oh3 oh3Var = (oh3) ky1Var;
            int i = oh3Var.f11835c;
            gf3Var.strings_ = oh3Var.m8138c(i == 0 ? 10 : i * 2);
        }
        RandomAccess randomAccess = gf3Var.strings_;
        Charset charset = ly1.f10266a;
        if (randomAccess instanceof ArrayList) {
            ((ArrayList) randomAccess).ensureCapacity(set.size() + ((oh3) randomAccess).f11835c);
        }
        oh3 oh3Var2 = (oh3) randomAccess;
        int i2 = oh3Var2.f11835c;
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (oh3Var2.f11835c - i2) + " is null.";
                for (int i3 = oh3Var2.f11835c - 1; i3 >= i2; i3--) {
                    oh3Var2.remove(i3);
                }
                C0522cg.m1954n(str);
                return;
            }
            oh3Var2.add(obj);
        }
    }

    /* JADX INFO: renamed from: m */
    public static gf3 m4151m() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: o */
    public static ff3 m4152o() {
        return (ff3) ((ib1) DEFAULT_INSTANCE.mo3380c(5));
    }

    @Override // p000.kb1
    /* JADX INFO: renamed from: c */
    public final Object mo3380c(int i) {
        z93 jb1Var;
        switch (ba0.m1357C(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new tk3(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new gf3();
            case 4:
                return new ff3(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                z93 z93Var = PARSER;
                if (z93Var != null) {
                    return z93Var;
                }
                synchronized (gf3.class) {
                    try {
                        jb1Var = PARSER;
                        if (jb1Var == null) {
                            jb1Var = new jb1();
                            PARSER = jb1Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return jb1Var;
            default:
                qg1.m9196d();
                return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public final ky1 m4153n() {
        return this.strings_;
    }
}
