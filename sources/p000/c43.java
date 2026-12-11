package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.AbstractC2429d;
import kotlinx.serialization.json.C2426a;
import kotlinx.serialization.json.C2428c;
import kotlinx.serialization.json.JsonNull;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class c43 {
    public static final C0507b Companion = new C0507b(null);

    /* JADX INFO: renamed from: b */
    public static final z22 f2035b = AbstractC2606oe.m8072a(C0506a.f2037a);

    /* JADX INFO: renamed from: a */
    public final List f2036a;

    /* JADX INFO: renamed from: c43$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0506a extends o52 implements n91 {

        /* JADX INFO: renamed from: a */
        public static final C0506a f2037a = new C0506a();

        public C0506a() {
            super(1);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            i22 i22Var = (i22) obj;
            i22Var.getClass();
            i22Var.f6932c = true;
            i22Var.f6933d = false;
            return Unit.INSTANCE;
        }
    }

    private c43(List<C0508c> list, Throwable th) {
        List listUnmodifiableList = Collections.unmodifiableList(h10.m4386b1(list));
        listUnmodifiableList.getClass();
        this.f2036a = listUnmodifiableList;
        if (listUnmodifiableList.isEmpty()) {
            C0522cg.m1952l("OneSignalError requires at least one Detail.");
            throw null;
        }
    }

    public final String toString() {
        return "OneSignalError(details=" + this.f2036a + ')';
    }

    /* JADX INFO: renamed from: c43$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0508c {
        public static final a Companion = new a(null);

        /* JADX INFO: renamed from: a */
        public final ns0 f2038a;

        /* JADX INFO: renamed from: b */
        public final String f2039b;

        /* JADX INFO: renamed from: c */
        public final Integer f2040c;

        /* JADX INFO: renamed from: d */
        public final String f2041d;

        /* JADX INFO: renamed from: e */
        public final ps0 f2042e;

        /* JADX INFO: renamed from: f */
        public final Map f2043f;

        private C0508c(ns0 ns0Var, String str, Integer num, String str2, ps0 ps0Var, Map<String, ? extends Object> map) {
            this.f2038a = ns0Var;
            this.f2039b = str;
            this.f2040c = num;
            this.f2041d = str2;
            this.f2042e = ps0Var;
            this.f2043f = map;
        }

        public final String toString() {
            return "Detail(code=" + this.f2038a + ", source=" + this.f2042e + ", backendCode=" + this.f2039b + ", httpStatus=" + this.f2040c + ", message=" + this.f2041d + ", meta=" + this.f2043f + ')';
        }

        /* JADX INFO: renamed from: c43$c$a */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class a {
            public /* synthetic */ a(si0 si0Var) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public static C0508c m1831a(a aVar, ns0 ns0Var, String str, String str2, LinkedHashMap linkedHashMap) {
                int i = 409;
                ps0 ps0VarM7824a = ns0Var.m7824a();
                aVar.getClass();
                ns0Var.getClass();
                ps0VarM7824a.getClass();
                return new C0508c(ns0Var, str, i, str2, ps0VarM7824a, linkedHashMap != null ? Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap)) : null, null);
            }

            private a() {
            }
        }

        public /* synthetic */ C0508c(ns0 ns0Var, String str, Integer num, String str2, ps0 ps0Var, Map map, si0 si0Var) {
            this(ns0Var, str, num, str2, ps0Var, map);
        }
    }

    /* JADX INFO: renamed from: c43$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0507b {
        public /* synthetic */ C0507b(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static String m1828a(C2428c c2428c, String str) {
            String strMo1807a;
            Object obj = c2428c.get(str);
            AbstractC2429d abstractC2429d = obj instanceof AbstractC2429d ? (AbstractC2429d) obj : null;
            if (abstractC2429d != null) {
                if (abstractC2429d instanceof JsonNull) {
                    abstractC2429d = null;
                }
                if (abstractC2429d != null && (strMo1807a = abstractC2429d.mo1807a()) != null && strMo1807a.length() > 0) {
                    return strMo1807a;
                }
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static Object m1829b(AbstractC2427b abstractC2427b) {
            if (abstractC2427b instanceof JsonNull) {
                return null;
            }
            if (abstractC2427b instanceof AbstractC2429d) {
                AbstractC2429d abstractC2429d = (AbstractC2429d) abstractC2427b;
                if (abstractC2429d.mo1808b()) {
                    return abstractC2429d.mo1807a();
                }
                if (v74.m10599M0(abstractC2429d.mo1807a(), "true", true)) {
                    return Boolean.TRUE;
                }
                if (v74.m10599M0(abstractC2429d.mo1807a(), "false", true)) {
                    return Boolean.FALSE;
                }
                Object objM10607U0 = v74.m10607U0(abstractC2429d.mo1807a());
                return (objM10607U0 == null && (objM10607U0 = u74.m10333G0(abstractC2429d.mo1807a())) == null) ? abstractC2429d.mo1807a() : objM10607U0;
            }
            if (abstractC2427b instanceof C2428c) {
                return m1830c((C2428c) abstractC2427b);
            }
            if (!(abstractC2427b instanceof C2426a)) {
                C0522cg.m1945e();
                return null;
            }
            Iterable<AbstractC2427b> iterable = (Iterable) abstractC2427b;
            ArrayList arrayList = new ArrayList(j10.m6215t0(iterable, 10));
            for (AbstractC2427b abstractC2427b2 : iterable) {
                c43.Companion.getClass();
                arrayList.add(m1829b(abstractC2427b2));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: c */
        public static LinkedHashMap m1830c(C2428c c2428c) {
            Set<Map.Entry> setEntrySet = c2428c.f9378a.entrySet();
            int iM6505K = jh2.m6505K(j10.m6215t0(setEntrySet, 10));
            if (iM6505K < 16) {
                iM6505K = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM6505K);
            for (Map.Entry entry : setEntrySet) {
                Object key = entry.getKey();
                C0507b c0507b = c43.Companion;
                AbstractC2427b abstractC2427b = (AbstractC2427b) entry.getValue();
                c0507b.getClass();
                linkedHashMap.put(key, m1829b(abstractC2427b));
            }
            return linkedHashMap;
        }

        private C0507b() {
        }
    }

    public /* synthetic */ c43(List list, Throwable th, si0 si0Var) {
        this(list, th);
    }
}
