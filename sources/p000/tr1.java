package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tr1 extends ar1 {

    /* JADX INFO: renamed from: a */
    public l13 f16460a;

    /* JADX INFO: renamed from: b */
    public boolean f16461b;

    @Override // p000.ar1
    /* JADX INFO: renamed from: a */
    public final ar1 mo1211a(Object obj) {
        m10121c(1, obj);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:18:0x003f A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003c -> B:9:0x001e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:7:0x000d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public final void m10121c(int r8, java.lang.Object r9) {
        /*
            r7 = this;
            l13 r0 = r7.f16460a
            java.util.Objects.requireNonNull(r0)
            if (r8 != 0) goto L8
            return
        L8:
            boolean r0 = r7.f16461b
            r1 = 0
            if (r0 == 0) goto L41
            l13 r0 = new l13
            l13 r2 = r7.f16460a
            r0.<init>()
            int r3 = r2.f9608c
            r0.m7039d(r3)
            int r3 = r2.f9608c
            r4 = -1
            if (r3 != 0) goto L20
        L1e:
            r3 = r4
            goto L21
        L20:
            r3 = r1
        L21:
            if (r3 == r4) goto L3f
            int r5 = r2.f9608c
            p000.jd1.m6446r(r3, r5)
            java.lang.Object[] r5 = r2.f9606a
            r5 = r5[r3]
            int r6 = r2.f9608c
            p000.jd1.m6446r(r3, r6)
            int[] r6 = r2.f9607b
            r6 = r6[r3]
            r0.m7040e(r6, r5)
            int r3 = r3 + 1
            int r5 = r2.f9608c
            if (r3 >= r5) goto L1e
            goto L21
        L3f:
            r7.f16460a = r0
        L41:
            r7.f16461b = r1
            r9.getClass()
            l13 r7 = r7.f16460a
            int r0 = r7.m7037b(r9)
            int r0 = r0 + r8
            r7.m7040e(r0, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.tr1.m10121c(int, java.lang.Object):void");
    }
}
