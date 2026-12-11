package p000;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bg0 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public Object f1503a;

    /* JADX INFO: renamed from: b */
    public Serializable f1504b;

    /* JADX INFO: renamed from: c */
    public Object f1505c;

    /* JADX INFO: renamed from: d */
    public Object f1506d;

    /* JADX INFO: renamed from: e */
    public Iterator f1507e;

    /* JADX INFO: renamed from: f */
    public int f1508f;

    /* JADX INFO: renamed from: v */
    public int f1509v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ tg0 f1510w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ by3 f1511x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg0(tg0 tg0Var, by3 by3Var, Continuation continuation) {
        super(1, continuation);
        this.f1510w = tg0Var;
        this.f1511x = by3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new bg0(this.f1510w, this.f1511x, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((bg0) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00db  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:39:0x0105  */
    /* JADX WARN: Code duplicated, block: B:48:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00a1->B:50:?, LOOP_END, SYNTHETIC] */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        dr2 fr2Var;
        yl3 yl3Var;
        bm3 bm3Var;
        bm3 bm3Var2;
        Iterator it;
        dr2 dr2Var;
        yl3 yl3Var2;
        bm3 bm3Var3;
        ag0 ag0Var;
        fr2 fr2Var2;
        bm3 bm3Var4;
        yl3 yl3Var3;
        ba1 ba1Var;
        dr2 dr2Var2;
        Object obj2;
        int iHashCode;
        Object objMo6643d;
        Object obj3;
        int i;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = this.f1509v;
        by3 by3Var = this.f1511x;
        tg0 tg0Var = this.f1510w;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            fr2Var = new fr2();
            yl3Var = new yl3();
            bm3Var = new bm3();
            this.f1503a = fr2Var;
            this.f1504b = yl3Var;
            this.f1505c = bm3Var;
            this.f1506d = bm3Var;
            this.f1509v = 1;
            obj = tg0.m10019g(tg0Var, true, this);
            if (obj != coroutine_suspended) {
                bm3Var2 = bm3Var;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            bm3Var = (bm3) this.f1506d;
            bm3Var2 = (bm3) this.f1505c;
            yl3Var = (yl3) this.f1504b;
            fr2Var = (dr2) this.f1503a;
            AbstractC2425a.m6890b(obj);
        } else {
            if (i2 == 2) {
                it = this.f1507e;
                ag0Var = (ag0) this.f1506d;
                bm3Var3 = (bm3) this.f1505c;
                yl3Var2 = (yl3) this.f1504b;
                dr2Var = (dr2) this.f1503a;
                AbstractC2425a.m6890b(obj);
                while (it.hasNext()) {
                    ba1Var = (ba1) it.next();
                    this.f1503a = dr2Var;
                    this.f1504b = yl3Var2;
                    this.f1505c = bm3Var3;
                    this.f1506d = ag0Var;
                    this.f1507e = it;
                    this.f1509v = 2;
                    if (ba1Var.invoke(ag0Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                bm3Var2 = bm3Var3;
                yl3Var = yl3Var2;
                fr2Var = dr2Var;
                by3Var.f1865c = null;
                this.f1503a = yl3Var;
                this.f1504b = bm3Var2;
                this.f1505c = fr2Var;
                this.f1506d = null;
                this.f1507e = null;
                this.f1509v = 3;
                fr2Var2 = (fr2) fr2Var;
                if (fr2Var2.m3855d(this) != coroutine_suspended) {
                    bm3Var4 = bm3Var2;
                    yl3Var3 = yl3Var;
                    dr2Var2 = fr2Var2;
                    yl3Var3.f19827a = true;
                    Unit unit = Unit.INSTANCE;
                    ((fr2) dr2Var2).m3857f(null);
                    obj2 = bm3Var4.f1638a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    jy1 jy1VarM10021h = tg0Var.m10021h();
                    this.f1503a = obj2;
                    this.f1504b = null;
                    this.f1505c = null;
                    this.f1508f = iHashCode;
                    this.f1509v = 4;
                    objMo6643d = jy1VarM10021h.mo6643d(this);
                    if (objMo6643d != coroutine_suspended) {
                        obj = objMo6643d;
                        obj3 = obj2;
                        i = iHashCode;
                    }
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                dr2 dr2Var3 = (dr2) this.f1505c;
                bm3Var4 = (bm3) this.f1504b;
                yl3Var3 = (yl3) this.f1503a;
                AbstractC2425a.m6890b(obj);
                dr2Var2 = dr2Var3;
                try {
                    yl3Var3.f19827a = true;
                    Unit unit2 = Unit.INSTANCE;
                    ((fr2) dr2Var2).m3857f(null);
                    obj2 = bm3Var4.f1638a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    jy1 jy1VarM10021h2 = tg0Var.m10021h();
                    this.f1503a = obj2;
                    this.f1504b = null;
                    this.f1505c = null;
                    this.f1508f = iHashCode;
                    this.f1509v = 4;
                    objMo6643d = jy1VarM10021h2.mo6643d(this);
                    if (objMo6643d != coroutine_suspended) {
                        obj = objMo6643d;
                        obj3 = obj2;
                        i = iHashCode;
                    }
                    return coroutine_suspended;
                } catch (Throwable th) {
                    ((fr2) dr2Var2).m3857f(null);
                    throw th;
                }
            }
            if (i2 != 4) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.f1508f;
            obj3 = this.f1503a;
            AbstractC2425a.m6890b(obj);
        }
        return new if0(obj3, i, ((Number) obj).intValue());
        bm3Var.f1638a = ((if0) obj).f7168b;
        ag0 ag0Var2 = new ag0(fr2Var, yl3Var, bm3Var2, tg0Var);
        List list = (List) by3Var.f1865c;
        if (list != null) {
            it = list.iterator();
            dr2Var = fr2Var;
            yl3Var2 = yl3Var;
            bm3Var3 = bm3Var2;
            ag0Var = ag0Var2;
            while (it.hasNext()) {
                ba1Var = (ba1) it.next();
                this.f1503a = dr2Var;
                this.f1504b = yl3Var2;
                this.f1505c = bm3Var3;
                this.f1506d = ag0Var;
                this.f1507e = it;
                this.f1509v = 2;
                if (ba1Var.invoke(ag0Var, this) == coroutine_suspended) {
                }
            }
            bm3Var2 = bm3Var3;
            yl3Var = yl3Var2;
            fr2Var = dr2Var;
            by3Var.f1865c = null;
            this.f1503a = yl3Var;
            this.f1504b = bm3Var2;
            this.f1505c = fr2Var;
            this.f1506d = null;
            this.f1507e = null;
            this.f1509v = 3;
            fr2Var2 = (fr2) fr2Var;
            if (fr2Var2.m3855d(this) != coroutine_suspended) {
                bm3Var4 = bm3Var2;
                yl3Var3 = yl3Var;
                dr2Var2 = fr2Var2;
                yl3Var3.f19827a = true;
                Unit unit3 = Unit.INSTANCE;
                ((fr2) dr2Var2).m3857f(null);
                obj2 = bm3Var4.f1638a;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                jy1 jy1VarM10021h3 = tg0Var.m10021h();
                this.f1503a = obj2;
                this.f1504b = null;
                this.f1505c = null;
                this.f1508f = iHashCode;
                this.f1509v = 4;
                objMo6643d = jy1VarM10021h3.mo6643d(this);
                if (objMo6643d != coroutine_suspended) {
                    obj = objMo6643d;
                    obj3 = obj2;
                    i = iHashCode;
                    return new if0(obj3, i, ((Number) obj).intValue());
                }
            }
        } else {
            by3Var.f1865c = null;
            this.f1503a = yl3Var;
            this.f1504b = bm3Var2;
            this.f1505c = fr2Var;
            this.f1506d = null;
            this.f1507e = null;
            this.f1509v = 3;
            fr2Var2 = (fr2) fr2Var;
            if (fr2Var2.m3855d(this) != coroutine_suspended) {
                bm3Var4 = bm3Var2;
                yl3Var3 = yl3Var;
                dr2Var2 = fr2Var2;
                yl3Var3.f19827a = true;
                Unit unit4 = Unit.INSTANCE;
                ((fr2) dr2Var2).m3857f(null);
                obj2 = bm3Var4.f1638a;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                jy1 jy1VarM10021h4 = tg0Var.m10021h();
                this.f1503a = obj2;
                this.f1504b = null;
                this.f1505c = null;
                this.f1508f = iHashCode;
                this.f1509v = 4;
                objMo6643d = jy1VarM10021h4.mo6643d(this);
                if (objMo6643d != coroutine_suspended) {
                    obj = objMo6643d;
                    obj3 = obj2;
                    i = iHashCode;
                    return new if0(obj3, i, ((Number) obj).intValue());
                }
            }
        }
        return coroutine_suspended;
    }
}
