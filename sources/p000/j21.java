package p000;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j21 {

    /* JADX INFO: renamed from: a */
    public static final j21 f8122a = new j21();

    /* JADX INFO: renamed from: b */
    public static final Map f8123b = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: renamed from: a */
    public static h21 m6228a(lz3 lz3Var) {
        Map map = f8123b;
        map.getClass();
        Object obj = map.get(lz3Var);
        if (obj != null) {
            return (h21) obj;
        }
        a73.m195f(lz3Var, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0096 -> B:21:0x0097). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m6229b(p000.z80 r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof p000.i21
            if (r0 == 0) goto L13
            r0 = r10
            i21 r0 = (p000.i21) r0
            int r1 = r0.f6929w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6929w = r1
            goto L18
        L13:
            i21 r0 = new i21
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r9 = r0.f6927f
            java.lang.Object r10 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r0.f6929w
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 != r3) goto L34
            java.lang.Object r1 = r0.f6926e
            java.util.Map r4 = r0.f6925d
            lz3 r5 = r0.f6924c
            java.util.Iterator r6 = r0.f6923b
            java.util.Map r7 = r0.f6922a
            kotlin.AbstractC2425a.m6890b(r9)
            goto L97
        L34:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r9)
            return r2
        L3a:
            kotlin.AbstractC2425a.m6890b(r9)
            java.util.Map r9 = p000.j21.f8123b
            r9.getClass()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            int r4 = r9.size()
            int r4 = p000.jh2.m6505K(r4)
            r1.<init>(r4)
            java.util.Set r9 = r9.entrySet()
            java.util.Iterator r9 = r9.iterator()
            r6 = r9
            r4 = r1
        L59:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto Laf
            java.lang.Object r9 = r6.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r1 = r9.getKey()
            java.lang.Object r5 = r9.getKey()
            lz3 r5 = (p000.lz3) r5
            java.lang.Object r9 = r9.getValue()
            h21 r9 = (p000.h21) r9
            le r7 = new le
            r8 = 4
            r7.<init>(r9, r8)
            r0.f6922a = r4
            r0.f6923b = r6
            r0.f6924c = r5
            r0.f6925d = r4
            r0.f6926e = r1
            r0.f6929w = r3
            eg0 r9 = new eg0
            r8 = 2
            r9.<init>(r7, r2, r8)
            jr0 r7 = p000.jr0.f8629a
            java.lang.Object r9 = p000.ym4.m11678K(r7, r9, r0)
            if (r9 != r10) goto L96
            return r10
        L96:
            r7 = r4
        L97:
            r5.getClass()
            h21 r9 = m6228a(r5)
            gb0 r9 = r9.f6298b
            if (r9 == 0) goto La7
            r4.put(r1, r9)
            r4 = r7
            goto L59
        La7:
            java.lang.String r9 = "Subscriber "
            java.lang.String r10 = " has not been registered."
            p000.a73.m195f(r5, r10, r9)
            return r2
        Laf:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.j21.m6229b(z80):java.lang.Object");
    }
}
