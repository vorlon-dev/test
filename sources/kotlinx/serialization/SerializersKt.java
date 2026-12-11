package kotlinx.serialization;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000.C0020ae;
import p000.bg1;
import p000.c93;
import p000.d42;
import p000.em3;
import p000.fm3;
import p000.g36;
import p000.j10;
import p000.kx3;
import p000.l91;
import p000.lh0;
import p000.nl4;
import p000.nz1;
import p000.ol4;
import p000.r42;
import p000.s42;
import p000.uf3;
import p000.yg2;

/* JADX INFO: loaded from: classes3.dex */
public final class SerializersKt {
    /* JADX INFO: renamed from: a */
    public static final r42 m6891a(d42 d42Var, List list, l91 l91Var) {
        r42 c0020ae;
        r42 em3Var;
        r42 ol4Var;
        d42Var.getClass();
        if (d42Var.equals(fm3.m3701a(Collection.class)) || d42Var.equals(fm3.m3701a(List.class)) || d42Var.equals(fm3.m3701a(List.class)) || d42Var.equals(fm3.m3701a(ArrayList.class))) {
            c0020ae = new C0020ae((r42) list.get(0), 0);
        } else if (d42Var.equals(fm3.m3701a(HashSet.class))) {
            c0020ae = new C0020ae((r42) list.get(0), 1);
        } else if (d42Var.equals(fm3.m3701a(Set.class)) || d42Var.equals(fm3.m3701a(Set.class)) || d42Var.equals(fm3.m3701a(LinkedHashSet.class))) {
            c0020ae = new C0020ae((r42) list.get(0), 2);
        } else if (d42Var.equals(fm3.m3701a(HashMap.class))) {
            c0020ae = new bg1((r42) list.get(0), (r42) list.get(1), 0);
        } else if (d42Var.equals(fm3.m3701a(Map.class)) || d42Var.equals(fm3.m3701a(Map.class)) || d42Var.equals(fm3.m3701a(LinkedHashMap.class))) {
            c0020ae = new bg1((r42) list.get(0), (r42) list.get(1), 1);
        } else {
            if (d42Var.equals(fm3.m3701a(Map.Entry.class))) {
                r42 r42Var = (r42) list.get(0);
                r42 r42Var2 = (r42) list.get(1);
                r42Var.getClass();
                r42Var2.getClass();
                em3Var = new yg2(r42Var, r42Var2, 0);
            } else {
                if (d42Var.equals(fm3.m3701a(c93.class))) {
                    r42 r42Var3 = (r42) list.get(0);
                    r42 r42Var4 = (r42) list.get(1);
                    r42Var3.getClass();
                    r42Var4.getClass();
                    ol4Var = new yg2(r42Var3, r42Var4, 1);
                } else if (d42Var.equals(fm3.m3701a(nl4.class))) {
                    r42 r42Var5 = (r42) list.get(0);
                    r42 r42Var6 = (r42) list.get(1);
                    r42 r42Var7 = (r42) list.get(2);
                    r42Var5.getClass();
                    r42Var6.getClass();
                    r42Var7.getClass();
                    ol4Var = new ol4(r42Var5, r42Var6, r42Var7);
                } else if (lh0.m7202A(d42Var).isArray()) {
                    Object objInvoke = l91Var.invoke();
                    objInvoke.getClass();
                    r42 r42Var8 = (r42) list.get(0);
                    r42Var8.getClass();
                    em3Var = new em3((d42) objInvoke, r42Var8);
                } else {
                    c0020ae = null;
                }
                c0020ae = ol4Var;
            }
            c0020ae = em3Var;
        }
        if (c0020ae != null) {
            return c0020ae;
        }
        r42[] r42VarArr = (r42[]) list.toArray(new r42[0]);
        r42[] r42VarArr2 = (r42[]) Arrays.copyOf(r42VarArr, r42VarArr.length);
        return g36.m4018d(lh0.m7202A(d42Var), (r42[]) Arrays.copyOf(r42VarArr2, r42VarArr2.length));
    }

    /* JADX INFO: renamed from: b */
    public static final r42 m6892b(d42 d42Var) {
        d42Var.getClass();
        r42 r42VarM4018d = g36.m4018d(lh0.m7202A(d42Var), (r42[]) Arrays.copyOf(new r42[0], 0));
        return r42VarM4018d == null ? (r42) uf3.f16988a.get(d42Var) : r42VarM4018d;
    }

    /* JADX INFO: renamed from: c */
    public static final r42 m6893c(kx3 kx3Var, s42 s42Var) {
        kx3Var.getClass();
        s42Var.getClass();
        return SerializersKt__SerializersKt.m6898a(kx3Var, s42Var, false);
    }

    /* JADX INFO: renamed from: d */
    public static final ArrayList m6894d(kx3 kx3Var, List list, boolean z) {
        kx3Var.getClass();
        list.getClass();
        if (z) {
            ArrayList arrayList = new ArrayList(j10.m6215t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(serializer(kx3Var, (s42) it.next()));
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            r42 r42VarM6893c = m6893c(kx3Var, (s42) it2.next());
            if (r42VarM6893c == null) {
                return null;
            }
            arrayList2.add(r42VarM6893c);
        }
        return arrayList2;
    }

    public static final <T> r42 serializer(d42 d42Var) {
        return SerializersKt__SerializersKt.serializer(d42Var);
    }

    public static final r42 serializer(d42 d42Var, List<? extends r42> list, boolean z) {
        return SerializersKt__SerializersKt.serializer(d42Var, list, z);
    }

    public static final r42 serializer(s42 s42Var) {
        return SerializersKt__SerializersKt.serializer(s42Var);
    }

    public static final r42 serializer(kx3 kx3Var, d42 d42Var, List<? extends r42> list, boolean z) {
        return SerializersKt__SerializersKt.serializer(kx3Var, d42Var, list, z);
    }

    public static final r42 serializer(kx3 kx3Var, s42 s42Var) {
        return SerializersKt__SerializersKt.serializer(kx3Var, s42Var);
    }

    public static final r42 serializer(kx3 kx3Var, Type type) {
        return SerializersKt__SerializersJvmKt.serializer(kx3Var, type);
    }

    public static final r42 serializer(Type type) {
        return SerializersKt__SerializersJvmKt.serializer(type);
    }

    public static final <T> r42 serializer() {
        nz1.m7895K();
        throw null;
    }

    public static final <T> r42 serializer(kx3 kx3Var) {
        nz1.m7895K();
        throw null;
    }
}
