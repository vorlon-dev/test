package kotlinx.serialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import p000.C2465le;
import p000.be3;
import p000.cx3;
import p000.d42;
import p000.ep3;
import p000.fx3;
import p000.ix3;
import p000.j10;
import p000.jx3;
import p000.kx3;
import p000.lh0;
import p000.nz1;
import p000.r42;
import p000.rl5;
import p000.s42;
import p000.tx3;
import p000.v42;
import p000.xh2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class SerializersKt__SerializersKt {
    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static final r42 m6898a(kx3 kx3Var, s42 s42Var, boolean z) {
        r42 r42VarMo1548b;
        r42 r42VarM6891a;
        be3 be3Var;
        d42 d42VarM10188p = tx3.m10188p(s42Var);
        boolean zMo7533a = s42Var.mo7533a();
        List<v42> listMo7536d = s42Var.mo7536d();
        ArrayList arrayList = new ArrayList(j10.m6215t0(listMo7536d, 10));
        for (v42 v42Var : listMo7536d) {
            v42Var.getClass();
            s42 s42Var2 = v42Var.f17457b;
            if (s42Var2 == null) {
                xh2.m11309o(s42Var2, "Star projections in type arguments are not allowed, but had ");
                return null;
            }
            arrayList.add(s42Var2);
        }
        if (arrayList.isEmpty()) {
            if (lh0.m7202A(d42VarM10188p).isInterface()) {
                kx3.m6974b(kx3Var, d42VarM10188p);
            }
            ix3 ix3Var = jx3.f8774a;
            if (zMo7533a) {
                r42VarMo1548b = jx3.f8775b.mo1548b(d42VarM10188p);
            } else {
                r42VarMo1548b = jx3.f8774a.mo1548b(d42VarM10188p);
                if (r42VarMo1548b == null) {
                    r42VarMo1548b = null;
                }
            }
        } else {
            ((cx3) kx3Var).getClass();
            ix3 ix3Var2 = jx3.f8774a;
            Object objMo3982c = !zMo7533a ? jx3.f8776c.mo3982c(d42VarM10188p, arrayList) : jx3.f8777d.mo3982c(d42VarM10188p, arrayList);
            if (Result.m12279isFailureimpl(objMo3982c)) {
                objMo3982c = null;
            }
            r42VarMo1548b = (r42) objMo3982c;
        }
        if (r42VarMo1548b != null) {
            return r42VarMo1548b;
        }
        if (arrayList.isEmpty()) {
            r42VarM6891a = SerializersKt.m6892b(d42VarM10188p);
            if (r42VarM6891a == null) {
                kx3.m6974b(kx3Var, d42VarM10188p);
                if (lh0.m7202A(d42VarM10188p).isInterface()) {
                    be3Var = new be3(d42VarM10188p);
                    r42VarM6891a = be3Var;
                } else {
                    r42VarM6891a = null;
                }
            }
            if (r42VarM6891a != null) {
                if (zMo7533a) {
                    return BuiltinSerializersKt.m6900b(r42VarM6891a);
                }
                return r42VarM6891a;
            }
        } else {
            ArrayList arrayListM6894d = SerializersKt.m6894d(kx3Var, arrayList, z);
            if (arrayListM6894d != null) {
                r42VarM6891a = SerializersKt.m6891a(d42VarM10188p, arrayListM6894d, new C2465le(arrayList, 24));
                if (r42VarM6891a == null) {
                    if (lh0.m7202A(d42VarM10188p).isInterface()) {
                        be3Var = new be3(d42VarM10188p);
                        r42VarM6891a = be3Var;
                    } else {
                        r42VarM6891a = null;
                    }
                }
                if (r42VarM6891a != null) {
                    if (zMo7533a) {
                        return BuiltinSerializersKt.m6900b(r42VarM6891a);
                    }
                    return r42VarM6891a;
                }
            }
        }
        return null;
    }

    public static final r42 serializer(kx3 kx3Var, d42 d42Var, List<? extends r42> list, boolean z) {
        r42 r42VarM6892b;
        kx3Var.getClass();
        d42Var.getClass();
        list.getClass();
        r42 r42VarM6900b = null;
        if (list.isEmpty()) {
            r42VarM6892b = SerializersKt.m6892b(d42Var);
            if (r42VarM6892b == null) {
                kx3.m6974b(kx3Var, d42Var);
            }
        } else {
            try {
                r42 r42VarM6891a = SerializersKt.m6891a(d42Var, list, new ep3(9));
                r42VarM6892b = r42VarM6891a == null ? null : r42VarM6891a;
            } catch (IndexOutOfBoundsException e) {
                throw new fx3("Unable to retrieve a serializer, the number of passed type serializers differs from the actual number of generic parameters", e);
            }
        }
        if (r42VarM6892b != null) {
            r42VarM6900b = z ? BuiltinSerializersKt.m6900b(r42VarM6892b) : r42VarM6892b;
        }
        if (r42VarM6900b != null) {
            return r42VarM6900b;
        }
        throw new fx3(tx3.m10192t(d42Var));
    }

    public static final r42 serializer(s42 s42Var) {
        s42Var.getClass();
        return SerializersKt.serializer(rl5.f14869b, s42Var);
    }

    public static final r42 serializer(kx3 kx3Var, s42 s42Var) {
        kx3Var.getClass();
        s42Var.getClass();
        r42 r42VarM6898a = m6898a(kx3Var, s42Var, true);
        if (r42VarM6898a != null) {
            return r42VarM6898a;
        }
        throw new fx3(tx3.m10192t(tx3.m10188p(s42Var)));
    }

    public static final <T> r42 serializer() {
        nz1.m7895K();
        throw null;
    }

    public static final <T> r42 serializer(kx3 kx3Var) {
        kx3Var.getClass();
        nz1.m7895K();
        throw null;
    }

    public static final r42 serializer(d42 d42Var, List<? extends r42> list, boolean z) {
        d42Var.getClass();
        list.getClass();
        return SerializersKt.serializer(rl5.f14869b, d42Var, list, z);
    }

    public static final <T> r42 serializer(d42 d42Var) {
        d42Var.getClass();
        r42 r42VarM6892b = SerializersKt.m6892b(d42Var);
        if (r42VarM6892b != null) {
            return r42VarM6892b;
        }
        throw new fx3(tx3.m10192t(d42Var));
    }
}
