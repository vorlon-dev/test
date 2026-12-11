package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.AbstractC2429d;
import kotlinx.serialization.json.C2426a;
import kotlinx.serialization.json.C2428c;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dx0 {

    /* JADX INFO: renamed from: a */
    public static final dx0 f3941a = new dx0();

    /* JADX INFO: renamed from: b */
    public static final z22 f3942b = AbstractC2606oe.m8072a(C1335a.f3943a);

    /* JADX INFO: renamed from: dx0$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1335a extends o52 implements n91 {

        /* JADX INFO: renamed from: a */
        public static final C1335a f3943a = new C1335a();

        public C1335a() {
            super(1);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            i22 i22Var = (i22) obj;
            i22Var.getClass();
            i22Var.f6932c = true;
            i22Var.f6933d = false;
            i22Var.f6934e = false;
            return Unit.INSTANCE;
        }
    }

    private dx0() {
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX INFO: renamed from: a */
    public static in3 m3231a(C2428c c2428c) {
        C2428c c2428c2;
        c93 c93Var;
        String strMo1807a;
        String string;
        AbstractC2427b abstractC2427b = (AbstractC2427b) c2428c.get("features");
        if (abstractC2427b != null) {
            C2426a c2426a = abstractC2427b instanceof C2426a ? (C2426a) abstractC2427b : null;
            if (c2426a != null) {
                List<AbstractC2427b> list = c2426a.f9377a;
                ArrayList arrayList = new ArrayList();
                for (AbstractC2427b abstractC2427b2 : list) {
                    AbstractC2429d abstractC2429d = abstractC2427b2 instanceof AbstractC2429d ? (AbstractC2429d) abstractC2427b2 : null;
                    if (abstractC2429d == null) {
                        c93Var = null;
                    } else {
                        if (!abstractC2429d.mo1808b()) {
                            abstractC2429d = null;
                        }
                        if (abstractC2429d == null || (strMo1807a = abstractC2429d.mo1807a()) == null || (string = o74.m7974G1(strMo1807a).toString()) == null) {
                            c93Var = null;
                        } else {
                            if (string.length() <= 0) {
                                string = null;
                            }
                            if (string != null) {
                                c93Var = new c93(string, nz1.m7904c(string));
                            } else {
                                c93Var = null;
                            }
                        }
                    }
                    if (c93Var != null) {
                        arrayList.add(c93Var);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList<c93> arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (hashSet.add((String) ((c93) obj).f2127b)) {
                        arrayList2.add(obj);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList(j10.m6215t0(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add((String) ((c93) it.next()).f2127b);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (c93 c93Var2 : arrayList2) {
                        String str = (String) c93Var2.f2126a;
                        String str2 = (String) c93Var2.f2127b;
                        f3941a.getClass();
                        Iterator it2 = i10.m4763p0(str, str2).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                Iterator it3 = c2428c.f9378a.entrySet().iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        c2428c2 = null;
                                        break;
                                    }
                                    Map.Entry entry = (Map.Entry) it3.next();
                                    String str3 = (String) entry.getKey();
                                    AbstractC2427b abstractC2427b3 = (AbstractC2427b) entry.getValue();
                                    if (!nz1.m7903b(str3, "features") && v74.m10599M0(str3, str, true) && (abstractC2427b3 instanceof C2428c)) {
                                        c2428c2 = (C2428c) abstractC2427b3;
                                        break;
                                    }
                                }
                            } else {
                                String str4 = (String) it2.next();
                                if (!nz1.m7903b(str4, "features")) {
                                    AbstractC2427b abstractC2427b4 = (AbstractC2427b) c2428c.get(str4);
                                    if (abstractC2427b4 instanceof C2428c) {
                                        c2428c2 = (C2428c) abstractC2427b4;
                                        break;
                                    }
                                }
                            }
                        }
                        if (c2428c2 != null) {
                            str2.getClass();
                        }
                    }
                    return new in3(arrayList3, linkedHashMap.isEmpty() ? null : f3942b.m3517b(AbstractC2427b.Companion.serializer(), new C2428c(linkedHashMap)));
                }
                if (list.isEmpty()) {
                    return new in3(mr0.f10746a, null);
                }
            }
        }
        return null;
    }
}
