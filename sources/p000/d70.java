package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class d70 implements lk1 {

    /* JADX INFO: renamed from: a */
    public final fr2 f3490a = new fr2();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f3491b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final ArrayList f3492c = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m2912a() {
        ArrayList arrayList = new ArrayList();
        ArrayList<c93> arrayList2 = this.f3492c;
        for (c93 c93Var : arrayList2) {
            jk1 jk1Var = (jk1) c93Var.f2126a;
            da0 da0Var = (d40) c93Var.f2127b;
            aq1 aq1Var = (aq1) jk1Var;
            aq1Var.getClass();
            LinkedHashMap linkedHashMap = this.f3491b;
            linkedHashMap.getClass();
            Map map = (Map) linkedHashMap.get(aq1Var.f1054a);
            if ((map == null || map.get(bq1.USER) == null) ? false : true) {
                Map map2 = (Map) linkedHashMap.get(((aq1) jk1Var).f1054a);
                Object next = null;
                if (map2 != null) {
                    Iterator it = AbstractC2606oe.m8108x(new yr3[]{map2.get(bq1.USER), map2.get(bq1.SUBSCRIPTION)}).iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            String str = ((yr3) next).f19954a;
                            do {
                                Object next2 = it.next();
                                String str2 = ((yr3) next2).f19954a;
                                if (str.compareTo(str2) < 0) {
                                    next = next2;
                                    str = str2;
                                }
                            } while (it.hasNext());
                        }
                    }
                    next = (yr3) next;
                }
                if (!((c22) da0Var).isCompleted()) {
                    ((e40) da0Var).m1801z(next);
                }
                arrayList.add(new c93(jk1Var, da0Var));
            }
        }
        arrayList2.removeAll(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m2913b(aq1 aq1Var, z80 z80Var) {
        b70 b70Var;
        fr2 fr2Var;
        if (z80Var instanceof b70) {
            b70Var = (b70) z80Var;
            int i = b70Var.f1366f;
            if ((i & Integer.MIN_VALUE) != 0) {
                b70Var.f1366f = i - Integer.MIN_VALUE;
            } else {
                b70Var = new b70(this, z80Var);
            }
        } else {
            b70Var = new b70(this, z80Var);
        }
        Object obj = b70Var.f1364d;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = b70Var.f1366f;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            b70Var.f1361a = this;
            b70Var.f1362b = aq1Var;
            fr2Var = this.f3490a;
            b70Var.f1363c = fr2Var;
            b70Var.f1366f = 1;
            if (fr2Var.m3855d(b70Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fr2 fr2Var2 = b70Var.f1363c;
            aq1Var = b70Var.f1362b;
            d70 d70Var = b70Var.f1361a;
            AbstractC2425a.m6890b(obj);
            fr2Var = fr2Var2;
            this = d70Var;
        }
        try {
            e40 e40VarM10176a = tx3.m10176a();
            this.f3492c.add(new c93(aq1Var, e40VarM10176a));
            this.m2912a();
            return e40VarM10176a;
        } finally {
            fr2Var.m3857f(null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final Unit m2914c() {
        ArrayList arrayList = new ArrayList();
        ArrayList<c93> arrayList2 = this.f3492c;
        for (c93 c93Var : arrayList2) {
            jk1 jk1Var = (jk1) c93Var.f2126a;
            da0 da0Var = (d40) c93Var.f2127b;
            jk1Var.getClass();
            if (!((c22) da0Var).isCompleted()) {
                ((e40) da0Var).m1801z(null);
            }
            arrayList.add(new c93(jk1Var, da0Var));
        }
        arrayList2.removeAll(arrayList);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m2915d(String str, bq1 bq1Var, yr3 yr3Var, z80 z80Var) {
        c70 c70Var;
        fr2 fr2Var;
        if (z80Var instanceof c70) {
            c70Var = (c70) z80Var;
            int i = c70Var.f2083w;
            if ((i & Integer.MIN_VALUE) != 0) {
                c70Var.f2083w = i - Integer.MIN_VALUE;
            } else {
                c70Var = new c70(this, z80Var);
            }
        } else {
            c70Var = new c70(this, z80Var);
        }
        Object obj = c70Var.f2081f;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c70Var.f2083w;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            c70Var.f2076a = this;
            c70Var.f2077b = str;
            c70Var.f2078c = bq1Var;
            c70Var.f2079d = yr3Var;
            fr2Var = this.f3490a;
            c70Var.f2080e = fr2Var;
            c70Var.f2083w = 1;
            if (fr2Var.m3855d(c70Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fr2 fr2Var2 = c70Var.f2080e;
            yr3Var = c70Var.f2079d;
            bq1Var = c70Var.f2078c;
            str = c70Var.f2077b;
            d70 d70Var = c70Var.f2076a;
            AbstractC2425a.m6890b(obj);
            fr2Var = fr2Var2;
            this = d70Var;
        }
        try {
            LinkedHashMap linkedHashMap = this.f3491b;
            Object linkedHashMap2 = linkedHashMap.get(str);
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                linkedHashMap.put(str, linkedHashMap2);
            }
            ((Map) linkedHashMap2).put(bq1Var, yr3Var);
            this.m2912a();
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            fr2Var.m3857f(null);
        }
    }
}
