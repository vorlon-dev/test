package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qf0 {
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0095  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:43:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0069->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0086 -> B:25:0x0069). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0089 -> B:25:0x0069). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    public static final Object m9192a(qf0 qf0Var, List list, ag0 ag0Var, z80 z80Var) throws Throwable {
        nf0 nf0Var;
        List list2;
        Iterator it;
        bm3 bm3Var;
        Throwable th;
        n91 n91Var;
        qf0Var.getClass();
        if (z80Var instanceof nf0) {
            nf0Var = (nf0) z80Var;
            int i = nf0Var.f11128e;
            if ((i & Integer.MIN_VALUE) != 0) {
                nf0Var.f11128e = i - Integer.MIN_VALUE;
            } else {
                nf0Var = new nf0(qf0Var, z80Var);
            }
        } else {
            nf0Var = new nf0(qf0Var, z80Var);
        }
        Object obj = nf0Var.f11126c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = nf0Var.f11128e;
        if (i2 != 0) {
            if (i2 == 1) {
                list2 = (List) nf0Var.f11124a;
                AbstractC2425a.m6890b(obj);
            } else {
                if (i2 != 2) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = nf0Var.f11125b;
                bm3Var = (bm3) nf0Var.f11124a;
                try {
                    AbstractC2425a.m6890b(obj);
                } catch (Throwable th2) {
                    Object obj2 = bm3Var.f1638a;
                    if (obj2 == null) {
                        bm3Var.f1638a = th2;
                    } else {
                        dc0.m2966G((Throwable) obj2, th2);
                    }
                }
            }
            while (it.hasNext()) {
                n91Var = (n91) it.next();
                nf0Var.f11124a = bm3Var;
                nf0Var.f11125b = it;
                nf0Var.f11128e = 2;
                if (n91Var.invoke(nf0Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            th = (Throwable) bm3Var.f1638a;
            if (th == null) {
                return Unit.INSTANCE;
            }
            throw th;
        }
        AbstractC2425a.m6890b(obj);
        ArrayList arrayList = new ArrayList();
        pf0 pf0Var = new pf0(list, arrayList, null);
        nf0Var.f11124a = arrayList;
        nf0Var.f11128e = 1;
        if (ag0Var.m349a(pf0Var, nf0Var) == coroutine_suspended) {
            return coroutine_suspended;
        }
        list2 = arrayList;
        bm3 bm3Var2 = new bm3();
        it = list2.iterator();
        bm3Var = bm3Var2;
        while (it.hasNext()) {
            n91Var = (n91) it.next();
            nf0Var.f11124a = bm3Var;
            nf0Var.f11125b = it;
            nf0Var.f11128e = 2;
            if (n91Var.invoke(nf0Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        th = (Throwable) bm3Var.f1638a;
        if (th == null) {
            return Unit.INSTANCE;
        }
        throw th;
    }
}
