package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class k60 extends C2972ws {

    /* JADX INFO: renamed from: z */
    public final EnumC2805ss f8969z;

    public k60(int i, EnumC2805ss enumC2805ss) {
        super(i);
        this.f8969z = enumC2805ss;
        if (enumC2805ss == EnumC2805ss.f15665a) {
            a34.m136i(fm3.m3701a(C2972ws.class).m3239f(), " instead", "This implementation does not support suspension for senders, use ");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        C0522cg.m1951k(vc4.m10662o(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    /* JADX INFO: renamed from: A */
    public final Object m6690A(Object obj, boolean z) {
        C1405ex c1405ex;
        if (this.f8969z == EnumC2805ss.f15667c) {
            Object objMo12216trySendJP2dKIU = super.mo12216trySendJP2dKIU(obj);
            if (!(objMo12216trySendJP2dKIU instanceof C1289cx) || (objMo12216trySendJP2dKIU instanceof C0449ax)) {
                return objMo12216trySendJP2dKIU;
            }
            C0497bx c0497bx = C1334dx.Companion;
            Unit unit = Unit.INSTANCE;
            c0497bx.getClass();
            return unit;
        }
        mb5 mb5Var = AbstractC3058ys.f19966d;
        C1405ex c1405ex2 = (C1405ex) C2972ws.f18521f.get(this);
        while (true) {
            long andIncrement = C2972ws.f18517b.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zM11076p = this.m11076p(andIncrement, false);
            int i = AbstractC3058ys.f19964b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (c1405ex2.f20778c != j3) {
                C1405ex c1405exM11061a = C2972ws.m11061a(this, j3, c1405ex2);
                if (c1405exM11061a != null) {
                    c1405ex = c1405exM11061a;
                } else if (zM11076p) {
                    C0497bx c0497bx2 = C1334dx.Companion;
                    Throwable thM11074m = this.m11074m();
                    c0497bx2.getClass();
                    return new C0449ax(thM11074m);
                }
            } else {
                c1405ex = c1405ex2;
            }
            int iM11063d = C2972ws.m11063d(this, c1405ex, i2, obj, j, mb5Var, zM11076p);
            c1405ex2 = c1405ex;
            if (iM11063d == 0) {
                c1405ex2.m1840b();
                C0497bx c0497bx3 = C1334dx.Companion;
                Unit unit2 = Unit.INSTANCE;
                c0497bx3.getClass();
                return unit2;
            }
            if (iM11063d == 1) {
                C0497bx c0497bx4 = C1334dx.Companion;
                Unit unit3 = Unit.INSTANCE;
                c0497bx4.getClass();
                return unit3;
            }
            if (iM11063d == 2) {
                if (zM11076p) {
                    c1405ex2.m12089i();
                    C0497bx c0497bx5 = C1334dx.Companion;
                    Throwable thM11074m2 = this.m11074m();
                    c0497bx5.getClass();
                    return new C0449ax(thM11074m2);
                }
                mt4 mt4Var = mb5Var instanceof mt4 ? (mt4) mb5Var : null;
                if (mt4Var != null) {
                    mt4Var.mo3440b(c1405ex2, i2 + i);
                }
                this.m11069h((c1405ex2.f20778c * j2) + ((long) i2));
                C0497bx c0497bx6 = C1334dx.Companion;
                Unit unit4 = Unit.INSTANCE;
                c0497bx6.getClass();
                return unit4;
            }
            if (iM11063d == 3) {
                C0522cg.m1953m("unexpected");
                return null;
            }
            if (iM11063d == 4) {
                if (j < C2972ws.f18518c.get(this)) {
                    c1405ex2.m1840b();
                }
                C0497bx c0497bx7 = C1334dx.Companion;
                Throwable thM11074m3 = this.m11074m();
                c0497bx7.getClass();
                return new C0449ax(thM11074m3);
            }
            if (iM11063d == 5) {
                c1405ex2.m1840b();
            }
            this = this;
            obj = obj;
        }
    }

    @Override // p000.C2972ws
    /* JADX INFO: renamed from: q */
    public final boolean mo6691q() {
        return this.f8969z == EnumC2805ss.f15666b;
    }

    @Override // p000.C2972ws, p000.nw3
    public final Object send(Object obj, Continuation continuation) throws Throwable {
        if (m6690A(obj, true) instanceof C0449ax) {
            throw m11074m();
        }
        return Unit.INSTANCE;
    }

    @Override // p000.C2972ws, p000.nw3
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public final Object mo12216trySendJP2dKIU(Object obj) {
        return m6690A(obj, false);
    }
}
