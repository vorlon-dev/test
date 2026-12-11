package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w25 extends AbstractRunnableC0521cf {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f18036c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ z25 f18037d;

    /* JADX INFO: renamed from: e */
    public final Object f18038e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w25(z25 z25Var, Object obj, int i) {
        super(z25Var, 3);
        this.f18036c = i;
        this.f18037d = z25Var;
        this.f18038e = obj;
    }

    @Override // p000.AbstractRunnableC0521cf
    /* JADX INFO: renamed from: e */
    public final void mo1941e() {
        t24 t24Var;
        Set set;
        int i = this.f18036c;
        int i2 = 0;
        Object obj = this.f18038e;
        z25 z25Var = this.f18037d;
        switch (i) {
            case 0:
                de1 de1Var = z25Var.f20250d;
                h35 h35Var = z25Var.f20247a;
                Context context = z25Var.f20249c;
                bm0 bm0Var = new bm0(de1Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap map = (HashMap) obj;
                for (od1 od1Var : map.keySet()) {
                    od1Var.getClass();
                    if (((u25) map.get(od1Var)).f16686c) {
                        arrayList2.add(od1Var);
                    } else {
                        arrayList.add(od1Var);
                    }
                }
                int iM1569y = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i2 < size) {
                        iM1569y = bm0Var.m1569y(context, (od1) arrayList2.get(i2));
                        i2++;
                        if (iM1569y == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i2 < size2) {
                        iM1569y = bm0Var.m1569y(context, (od1) arrayList.get(i2));
                        i2++;
                        if (iM1569y != 0) {
                        }
                    }
                }
                if (iM1569y != 0) {
                    v25 v25Var = new v25(this, z25Var, new n60(iM1569y, null, null));
                    a35 a35Var = h35Var.f6326e;
                    a35Var.sendMessage(a35Var.obtainMessage(1, v25Var));
                } else {
                    if (z25Var.f20238B && (t24Var = z25Var.f20257z) != null) {
                        t24Var.m11713b(new C3009xn(t24Var));
                    }
                    for (od1 od1Var2 : map.keySet()) {
                        InterfaceC2967wn interfaceC2967wn = (InterfaceC2967wn) map.get(od1Var2);
                        od1Var2.getClass();
                        if (bm0Var.m1569y(context, od1Var2) != 0) {
                            s25 s25Var = new s25(this, z25Var, interfaceC2967wn);
                            a35 a35Var2 = h35Var.f6326e;
                            a35Var2.sendMessage(a35Var2.obtainMessage(1, s25Var));
                        } else {
                            od1Var2.m11713b(interfaceC2967wn);
                        }
                    }
                }
                break;
            default:
                h35 h35Var2 = z25Var.f20247a;
                c35 c35Var = h35Var2.f6335y;
                kz0 kz0Var = z25Var.f20243G;
                if (kz0Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) kz0Var.f9545b);
                    Map map2 = (Map) kz0Var.f9547d;
                    for (C2826t9 c2826t9 : map2.keySet()) {
                        if (!h35Var2.f6328r.containsKey(c2826t9.f15953b)) {
                            map2.get(c2826t9).getClass();
                            xh2.m11303i();
                            break;
                        }
                    }
                    set = hashSet;
                }
                c35Var.f2010E = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i2 < size3) {
                    ((od1) arrayList3.get(i2)).m11716k(z25Var.f20240D, h35Var2.f6335y.f2010E);
                    i2++;
                }
                break;
        }
    }
}
