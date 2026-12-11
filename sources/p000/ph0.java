package p000;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ph0 {

    /* JADX INFO: renamed from: c */
    public static final d22 f13437c = new d22(String.valueOf(','));

    /* JADX INFO: renamed from: d */
    public static final ph0 f13438d = new ph0(v00.f17387b, false, new ph0(new v00(1), true, new ph0()));

    /* JADX INFO: renamed from: a */
    public final Map f13439a;

    /* JADX INFO: renamed from: b */
    public final byte[] f13440b;

    public ph0(v00 v00Var, boolean z, ph0 ph0Var) {
        String strM10552a = v00Var.m10552a();
        jd1.m6443o(!strM10552a.contains(","), "Comma is currently not allowed in message encoding");
        int size = ph0Var.f13439a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(ph0Var.f13439a.containsKey(v00Var.m10552a()) ? size : size + 1);
        for (oh0 oh0Var : ph0Var.f13439a.values()) {
            String strM10552a2 = oh0Var.f11829a.m10552a();
            if (!strM10552a2.equals(strM10552a)) {
                linkedHashMap.put(strM10552a2, new oh0(oh0Var.f11829a, oh0Var.f11830b));
            }
        }
        linkedHashMap.put(strM10552a, new oh0(v00Var, z));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.f13439a = mapUnmodifiableMap;
        HashSet hashSet = new HashSet(mapUnmodifiableMap.size());
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            if (((oh0) entry.getValue()).f11830b) {
                hashSet.add((String) entry.getKey());
            }
        }
        this.f13440b = f13437c.m2861b(Collections.unmodifiableSet(hashSet)).getBytes(Charset.forName("US-ASCII"));
    }

    public ph0() {
        this.f13439a = new LinkedHashMap(0);
        this.f13440b = new byte[0];
    }
}
