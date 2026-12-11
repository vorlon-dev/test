package p000;

import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ag0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ dr2 f275a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yl3 f276b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ bm3 f277c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ tg0 f278d;

    public ag0(dr2 dr2Var, yl3 yl3Var, bm3 bm3Var, tg0 tg0Var) {
        this.f275a = dr2Var;
        this.f276b = yl3Var;
        this.f277c = bm3Var;
        this.f278d = tg0Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b4 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:21:0x0050, B:35:0x00ac, B:37:0x00b4), top: B:53:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m349a(pf0 pf0Var, z80 z80Var) throws Throwable {
        zf0 zf0Var;
        yl3 yl3Var;
        bm3 bm3Var;
        tg0 tg0Var;
        fr2 fr2Var;
        dr2 dr2Var;
        ba1 ba1Var;
        dr2 dr2Var2;
        dr2 dr2Var3;
        bm3 bm3Var2;
        Object obj;
        dr2 dr2Var4;
        if (z80Var instanceof zf0) {
            zf0Var = (zf0) z80Var;
            int i = zf0Var.f20479w;
            if ((i & Integer.MIN_VALUE) != 0) {
                zf0Var.f20479w = i - Integer.MIN_VALUE;
            } else {
                zf0Var = new zf0(this, z80Var);
            }
        } else {
            zf0Var = new zf0(this, z80Var);
        }
        Object obj2 = zf0Var.f20477f;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zf0Var.f20479w;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj2);
                zf0Var.f20472a = pf0Var;
                dr2 dr2Var5 = this.f275a;
                zf0Var.f20473b = dr2Var5;
                yl3Var = this.f276b;
                zf0Var.f20474c = yl3Var;
                bm3Var = this.f277c;
                zf0Var.f20475d = bm3Var;
                tg0Var = this.f278d;
                zf0Var.f20476e = tg0Var;
                zf0Var.f20479w = 1;
                fr2Var = (fr2) dr2Var5;
                if (fr2Var.m3855d(zf0Var) != coroutine_suspended) {
                }
                ba1Var = pf0Var;
                dr2Var = fr2Var;
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = zf0Var.f20474c;
                    bm3Var2 = (bm3) zf0Var.f20473b;
                    dr2Var2 = (dr2) zf0Var.f20472a;
                    try {
                        AbstractC2425a.m6890b(obj2);
                        dr2Var4 = dr2Var2;
                        bm3Var2.f1638a = obj;
                        dr2Var2 = dr2Var4;
                        Object obj3 = bm3Var2.f1638a;
                        ((fr2) dr2Var2).m3857f(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        ((fr2) dr2Var2).m3857f(null);
                        throw th;
                    }
                }
                tg0Var = (tg0) zf0Var.f20474c;
                bm3Var2 = (bm3) zf0Var.f20473b;
                dr2Var3 = (dr2) zf0Var.f20472a;
                try {
                    AbstractC2425a.m6890b(obj2);
                    dr2Var3 = dr2Var3;
                    if (!nz1.m7903b(obj2, bm3Var2.f1638a)) {
                        zf0Var.f20472a = dr2Var3;
                        zf0Var.f20473b = bm3Var2;
                        zf0Var.f20474c = obj2;
                        zf0Var.f20479w = 3;
                        if (tg0Var.m10023j(obj2, false, zf0Var) != coroutine_suspended) {
                            obj = obj2;
                            dr2Var4 = dr2Var3;
                            bm3Var2.f1638a = obj;
                            dr2Var2 = dr2Var4;
                        }
                        ba1Var = pf0Var;
                        dr2Var = fr2Var;
                        return coroutine_suspended;
                    }
                    dr2Var2 = dr2Var3;
                    Object obj4 = bm3Var2.f1638a;
                    ((fr2) dr2Var2).m3857f(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    dr2Var2 = dr2Var3;
                    ((fr2) dr2Var2).m3857f(null);
                    throw th;
                }
            }
            tg0Var = zf0Var.f20476e;
            bm3 bm3Var3 = zf0Var.f20475d;
            yl3Var = (yl3) zf0Var.f20474c;
            dr2 dr2Var6 = (dr2) zf0Var.f20473b;
            ba1 ba1Var2 = (ba1) zf0Var.f20472a;
            AbstractC2425a.m6890b(obj2);
            bm3Var = bm3Var3;
            ba1Var = ba1Var2;
            dr2Var = dr2Var6;
            ba1Var = pf0Var;
            dr2Var = fr2Var;
            if (yl3Var.f19827a) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = bm3Var.f1638a;
            zf0Var.f20472a = dr2Var;
            zf0Var.f20473b = bm3Var;
            zf0Var.f20474c = tg0Var;
            zf0Var.f20475d = null;
            zf0Var.f20476e = null;
            zf0Var.f20479w = 2;
            Object objInvoke = ba1Var.invoke(obj5, zf0Var);
            if (objInvoke != coroutine_suspended) {
                dr2Var3 = dr2Var;
                obj2 = objInvoke;
                bm3Var2 = bm3Var;
                if (!nz1.m7903b(obj2, bm3Var2.f1638a)) {
                    zf0Var.f20472a = dr2Var3;
                    zf0Var.f20473b = bm3Var2;
                    zf0Var.f20474c = obj2;
                    zf0Var.f20479w = 3;
                    if (tg0Var.m10023j(obj2, false, zf0Var) != coroutine_suspended) {
                        obj = obj2;
                        dr2Var4 = dr2Var3;
                        bm3Var2.f1638a = obj;
                        dr2Var2 = dr2Var4;
                    }
                } else {
                    dr2Var2 = dr2Var3;
                }
                Object obj6 = bm3Var2.f1638a;
                ((fr2) dr2Var2).m3857f(null);
                return obj6;
            }
            ba1Var = pf0Var;
            dr2Var = fr2Var;
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            dr2Var2 = dr2Var;
            ((fr2) dr2Var2).m3857f(null);
            throw th;
        }
    }
}
