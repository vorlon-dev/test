package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kn2 {
    /* JADX WARN: Can't wrap try/catch for region: R(4:31|17|18|33) */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        r1 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        if (r1 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        r11.f8575a = r12;
        r11.f8576b = r3;
        r11.f8579e = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        if (p000.t93.m9976k(r3, r11) == r13) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return r13;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0074 -> B:27:0x0077). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6883a(p000.kn2 r11, java.io.FileOutputStream r12, p000.z80 r13) throws java.io.IOException {
        /*
            r11.getClass()
            boolean r0 = r13 instanceof p000.jn2
            if (r0 == 0) goto L16
            r0 = r13
            jn2 r0 = (p000.jn2) r0
            int r1 = r0.f8579e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f8579e = r1
            goto L1b
        L16:
            jn2 r0 = new jn2
            r0.<init>(r11, r13)
        L1b:
            java.lang.Object r11 = r0.f8577c
            java.lang.Object r13 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r1 = r0.f8579e
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L31
            long r3 = r0.f8576b
            java.io.FileOutputStream r12 = r0.f8575a
            kotlin.AbstractC2425a.m6890b(r11)
            r11 = r0
            goto L77
        L31:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r11)
            r11 = 0
            return r11
        L38:
            kotlin.AbstractC2425a.m6890b(r11)
            r3 = 10
            r11 = r0
        L3e:
            r0 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L7c
            java.nio.channels.FileChannel r5 = r12.getChannel()     // Catch: java.io.IOException -> L5a
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = 0
            r6 = 0
            java.nio.channels.FileLock r0 = r5.lock(r6, r8, r10)     // Catch: java.io.IOException -> L5a
            r0.getClass()     // Catch: java.io.IOException -> L5a
            r13 = r0
            goto L8f
        L5a:
            r0 = move-exception
            java.lang.String r1 = r0.getMessage()
            if (r1 == 0) goto L7b
            java.lang.String r5 = "Resource deadlock would occur"
            r6 = 0
            boolean r1 = p000.o74.m7975V0(r1, r5, r6)
            if (r1 != r2) goto L7b
            r11.f8575a = r12
            r11.f8576b = r3
            r11.f8579e = r2
            java.lang.Object r0 = p000.t93.m9976k(r3, r11)
            if (r0 != r13) goto L77
            goto L8f
        L77:
            r0 = 2
            long r3 = r3 * r0
            goto L3e
        L7b:
            throw r0
        L7c:
            java.nio.channels.FileChannel r5 = r12.getChannel()
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = 0
            r6 = 0
            java.nio.channels.FileLock r13 = r5.lock(r6, r8, r10)
            r13.getClass()
        L8f:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.kn2.m6883a(kn2, java.io.FileOutputStream, z80):java.lang.Object");
    }
}
