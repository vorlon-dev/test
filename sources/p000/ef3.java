package p000;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ef3 extends kb1 {
    private static final ef3 DEFAULT_INSTANCE;
    private static volatile z93 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private zg2 preferences_ = zg2.f20507b;

    static {
        ef3 ef3Var = new ef3();
        DEFAULT_INSTANCE = ef3Var;
        kb1.m6710j(ef3.class, ef3Var);
    }

    /* JADX INFO: renamed from: l */
    public static zg2 m3377l(ef3 ef3Var) {
        zg2 zg2Var = ef3Var.preferences_;
        if (!zg2Var.f20508a) {
            ef3Var.preferences_ = zg2Var.m11994c();
        }
        return ef3Var.preferences_;
    }

    /* JADX INFO: renamed from: n */
    public static cf3 m3378n() {
        return (cf3) ((ib1) DEFAULT_INSTANCE.mo3380c(5));
    }

    /* JADX INFO: renamed from: o */
    public static ef3 m3379o(FileInputStream fileInputStream) {
        ef3 ef3Var = DEFAULT_INSTANCE;
        z00 z00Var = new z00(fileInputStream);
        dv0 dv0VarM3197a = dv0.m3197a();
        kb1 kb1VarM6715i = ef3Var.m6715i();
        try {
            nh3 nh3Var = nh3.f11159c;
            nh3Var.getClass();
            wt3 wt3VarM7734a = nh3Var.m7734a(kb1VarM6715i.getClass());
            a10 a10Var = (a10) z00Var.f9514c;
            if (a10Var == null) {
                a10Var = new a10(z00Var);
            }
            wt3VarM7734a.mo9543b(kb1VarM6715i, a10Var, dv0VarM3197a);
            wt3VarM7734a.makeImmutable(kb1VarM6715i);
            if (kb1.m6709f(kb1VarM6715i, true)) {
                return (ef3) kb1VarM6715i;
            }
            throw new yz1(new go4().getMessage());
        } catch (go4 e) {
            throw new yz1(e.getMessage());
        } catch (IOException e2) {
            if (e2.getCause() instanceof yz1) {
                throw ((yz1) e2.getCause());
            }
            throw new yz1(e2.getMessage(), e2);
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof yz1) {
                throw ((yz1) e3.getCause());
            }
            throw e3;
        } catch (yz1 e4) {
            if (e4.f20157a) {
                throw new yz1(e4.getMessage(), e4);
            }
            throw e4;
        }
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
                return new tk3(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", df3.f3645a});
            case 3:
                return new ef3();
            case 4:
                return new cf3(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                z93 z93Var = PARSER;
                if (z93Var != null) {
                    return z93Var;
                }
                synchronized (ef3.class) {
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

    /* JADX INFO: renamed from: m */
    public final Map m3381m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
