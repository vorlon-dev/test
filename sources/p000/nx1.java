package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nx1 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008a, code lost:
    
        if (r7 == r9) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [m11] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7886a(p000.m11 r8, p000.z80 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p000.mx1
            if (r0 == 0) goto L13
            r0 = r9
            mx1 r0 = (p000.mx1) r0
            int r1 = r0.f10859d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10859d = r1
            goto L18
        L13:
            mx1 r0 = new mx1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r7 = r0.f10857b
            java.lang.Object r9 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r0.f10859d
            java.lang.String r2 = "FirebaseSessions"
            r3 = 2
            r4 = 1
            java.lang.String r5 = ""
            if (r1 == 0) goto L48
            if (r1 == r4) goto L3e
            if (r1 != r3) goto L37
            java.lang.Object r8 = r0.f10856a
            java.lang.String r8 = (java.lang.String) r8
            kotlin.AbstractC2425a.m6890b(r7)     // Catch: java.lang.Exception -> L34
            goto L8d
        L34:
            r7 = move-exception
            goto L94
        L37:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r7)
            r7 = 0
            return r7
        L3e:
            java.lang.Object r8 = r0.f10856a
            m11 r8 = (p000.m11) r8
            kotlin.AbstractC2425a.m6890b(r7)     // Catch: java.lang.Exception -> L46
            goto L63
        L46:
            r7 = move-exception
            goto L72
        L48:
            kotlin.AbstractC2425a.m6890b(r7)
            r7 = r8
            l11 r7 = (p000.l11) r7     // Catch: java.lang.Exception -> L46
            com.google.android.gms.tasks.Task r8 = r7.m7029e()     // Catch: java.lang.Exception -> L46
            r8.getClass()     // Catch: java.lang.Exception -> L6e
            r0.f10856a = r7     // Catch: java.lang.Exception -> L6e
            r0.f10859d = r4     // Catch: java.lang.Exception -> L6e
            java.lang.Object r8 = p000.im4.m4986e(r8, r0)     // Catch: java.lang.Exception -> L6e
            if (r8 != r9) goto L60
            goto L8c
        L60:
            r6 = r8
            r8 = r7
            r7 = r6
        L63:
            kl r7 = (p000.C2419kl) r7     // Catch: java.lang.Exception -> L46
            java.lang.String r7 = r7.f9322a     // Catch: java.lang.Exception -> L46
            r7.getClass()     // Catch: java.lang.Exception -> L46
            r6 = r8
            r8 = r7
            r7 = r6
            goto L79
        L6e:
            r8 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L72:
            java.lang.String r1 = "Error getting authentication token."
            android.util.Log.w(r2, r1, r7)
            r7 = r8
            r8 = r5
        L79:
            l11 r7 = (p000.l11) r7     // Catch: java.lang.Exception -> L34
            com.google.android.gms.tasks.Task r7 = r7.m7028c()     // Catch: java.lang.Exception -> L34
            r7.getClass()     // Catch: java.lang.Exception -> L34
            r0.f10856a = r8     // Catch: java.lang.Exception -> L34
            r0.f10859d = r3     // Catch: java.lang.Exception -> L34
            java.lang.Object r7 = p000.im4.m4986e(r7, r0)     // Catch: java.lang.Exception -> L34
            if (r7 != r9) goto L8d
        L8c:
            return r9
        L8d:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L34
            if (r7 != 0) goto L92
            goto L99
        L92:
            r5 = r7
            goto L99
        L94:
            java.lang.String r9 = "Error getting Firebase installation id ."
            android.util.Log.w(r2, r9, r7)
        L99:
            ox1 r7 = new ox1
            r7.<init>(r5, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.nx1.m7886a(m11, z80):java.lang.Object");
    }
}
