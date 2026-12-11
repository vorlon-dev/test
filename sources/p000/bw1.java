package p000;

import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bw1 {

    /* JADX INFO: renamed from: a */
    public final fr2 f1800a = new fr2();

    /* JADX INFO: renamed from: b */
    public e40 f1801b;

    /* JADX WARN: Code duplicated, block: B:52:0x00fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m1664a(Boolean bool, n91 n91Var, z80 z80Var) {
        zv1 zv1Var;
        fr2 fr2Var;
        Object obj;
        c93 c93Var;
        d40 d40Var;
        Throwable th;
        bw1 bw1Var;
        d40 d40Var2;
        Object obj2;
        Throwable th2;
        gu2 gu2Var;
        aw1 aw1Var;
        Object obj3;
        gu2 gu2Var2;
        aw1 aw1Var2;
        if (z80Var instanceof zv1) {
            zv1Var = (zv1) z80Var;
            int i = zv1Var.f20775v;
            if ((i & Integer.MIN_VALUE) != 0) {
                zv1Var.f20775v = i - Integer.MIN_VALUE;
            } else {
                zv1Var = new zv1(this, z80Var);
            }
        } else {
            zv1Var = new zv1(this, z80Var);
        }
        Object obj4 = zv1Var.f20773e;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zv1Var.f20775v;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj4);
                zv1Var.f20769a = this;
                zv1Var.f20770b = bool;
                zv1Var.f20771c = n91Var;
                fr2Var = this.f1800a;
                zv1Var.f20772d = fr2Var;
                zv1Var.f20775v = 1;
                if (fr2Var.m3855d(zv1Var) != coroutine_suspended) {
                }
                obj = bool;
                return coroutine_suspended;
            }
            if (i2 == 1) {
                fr2 fr2Var2 = zv1Var.f20772d;
                n91Var = (n91) zv1Var.f20771c;
                Object obj5 = zv1Var.f20770b;
                bw1 bw1Var2 = (bw1) zv1Var.f20769a;
                AbstractC2425a.m6890b(obj4);
                fr2Var = fr2Var2;
                this = bw1Var2;
                obj = obj5;
            } else {
                if (i2 == 2) {
                    AbstractC2425a.m6890b(obj4);
                    return obj4;
                }
                if (i2 != 3) {
                    if (i2 == 4) {
                        Object obj6 = zv1Var.f20769a;
                        AbstractC2425a.m6890b(obj4);
                        return obj6;
                    }
                    if (i2 != 5) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th3 = (Throwable) zv1Var.f20769a;
                    AbstractC2425a.m6890b(obj4);
                    throw th3;
                }
                d40Var2 = (d40) zv1Var.f20771c;
                obj3 = zv1Var.f20770b;
                bw1Var = (bw1) zv1Var.f20769a;
                try {
                    AbstractC2425a.m6890b(obj4);
                    obj3 = obj3;
                    ((e40) d40Var2).m1801z(obj4);
                    gu2Var2 = gu2.f6141a;
                    aw1Var2 = new aw1(d40Var2, obj3, bw1Var, null);
                    zv1Var.f20769a = obj4;
                    zv1Var.f20770b = null;
                    zv1Var.f20771c = null;
                    zv1Var.f20775v = 4;
                    if (ym4.m11678K(gu2Var2, aw1Var2, zv1Var) == coroutine_suspended) {
                        return obj4;
                    }
                    obj = bool;
                    return coroutine_suspended;
                } catch (Throwable th4) {
                    th = th4;
                    d40Var = d40Var2;
                    obj2 = obj3;
                    th2 = th;
                    gu2Var = gu2.f6141a;
                    aw1Var = new aw1(d40Var, obj2, bw1Var, null);
                    zv1Var.f20769a = th2;
                    zv1Var.f20770b = null;
                    zv1Var.f20771c = null;
                    zv1Var.f20772d = null;
                    zv1Var.f20775v = 5;
                    if (ym4.m11678K(gu2Var, aw1Var, zv1Var) == coroutine_suspended) {
                        throw th2;
                    }
                }
            }
            obj = bool;
            e40 e40Var = this.f1801b;
            if (e40Var != null) {
                c93Var = new c93(e40Var, Boolean.FALSE);
            } else {
                e40 e40VarM10176a = tx3.m10176a();
                this.f1801b = e40VarM10176a;
                c93Var = new c93(e40VarM10176a, Boolean.TRUE);
            }
            fr2Var.m3857f(null);
            d40Var = (d40) c93Var.f2126a;
            if (((Boolean) c93Var.f2127b).booleanValue()) {
                try {
                    zv1Var.f20769a = this;
                    zv1Var.f20770b = obj;
                    zv1Var.f20771c = d40Var;
                    zv1Var.f20772d = null;
                    zv1Var.f20775v = 3;
                    Object objInvoke = n91Var.invoke(zv1Var);
                    if (objInvoke != coroutine_suspended) {
                        bw1Var = this;
                        d40Var2 = d40Var;
                        obj4 = objInvoke;
                        obj3 = obj;
                        ((e40) d40Var2).m1801z(obj4);
                        gu2Var2 = gu2.f6141a;
                        aw1Var2 = new aw1(d40Var2, obj3, bw1Var, null);
                        zv1Var.f20769a = obj4;
                        zv1Var.f20770b = null;
                        zv1Var.f20771c = null;
                        zv1Var.f20775v = 4;
                        if (ym4.m11678K(gu2Var2, aw1Var2, zv1Var) == coroutine_suspended) {
                            return obj4;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    bw1Var = this;
                    obj2 = obj;
                    th2 = th;
                    gu2Var = gu2.f6141a;
                    aw1Var = new aw1(d40Var, obj2, bw1Var, null);
                    zv1Var.f20769a = th2;
                    zv1Var.f20770b = null;
                    zv1Var.f20771c = null;
                    zv1Var.f20772d = null;
                    zv1Var.f20775v = 5;
                    if (ym4.m11678K(gu2Var, aw1Var, zv1Var) == coroutine_suspended) {
                        throw th2;
                    }
                }
            } else {
                zv1Var.f20769a = null;
                zv1Var.f20770b = null;
                zv1Var.f20771c = null;
                zv1Var.f20772d = null;
                zv1Var.f20775v = 2;
                Object objAwait = ((e40) d40Var).await(zv1Var);
                if (objAwait != coroutine_suspended) {
                    return objAwait;
                }
            }
            obj = bool;
            return coroutine_suspended;
        } catch (Throwable th6) {
            fr2Var.m3857f(null);
            throw th6;
        }
    }
}
