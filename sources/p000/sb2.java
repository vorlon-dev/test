package p000;

import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sb2 {

    /* JADX INFO: renamed from: a */
    public final nm1 f15323a;

    /* JADX INFO: renamed from: b */
    public final km1 f15324b;

    /* JADX INFO: renamed from: c */
    public final gm1 f15325c;

    /* JADX INFO: renamed from: d */
    public final lm1 f15326d;

    public sb2(nm1 nm1Var, km1 km1Var, gm1 gm1Var, lm1 lm1Var) {
        nm1Var.getClass();
        km1Var.getClass();
        gm1Var.getClass();
        lm1Var.getClass();
        this.f15323a = nm1Var;
        this.f15324b = km1Var;
        this.f15325c = gm1Var;
        this.f15326d = lm1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        if (r8.m9801c(r0) == r1) goto L26;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m9799a(p000.z80 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof p000.nb2
            if (r0 == 0) goto L13
            r0 = r9
            nb2 r0 = (p000.nb2) r0
            int r1 = r0.f11084d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11084d = r1
            goto L18
        L13:
            nb2 r0 = new nb2
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f11082b
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f11084d
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L42
            if (r2 == r6) goto L3c
            if (r2 == r5) goto L36
            if (r2 != r4) goto L30
            kotlin.AbstractC2425a.m6890b(r9)
            goto L6c
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            return r3
        L36:
            sb2 r8 = r0.f11081a
            kotlin.AbstractC2425a.m6890b(r9)
            goto L61
        L3c:
            sb2 r8 = r0.f11081a
            kotlin.AbstractC2425a.m6890b(r9)
            goto L50
        L42:
            kotlin.AbstractC2425a.m6890b(r9)
            r0.f11081a = r8
            r0.f11084d = r6
            java.lang.Object r9 = r8.m9801c(r0)
            if (r9 != r1) goto L50
            goto L6b
        L50:
            nm1 r9 = r8.f15323a
            ld2 r9 = (p000.ld2) r9
            long r6 = r9.f9827v
            r0.f11081a = r8
            r0.f11084d = r5
            java.lang.Object r9 = p000.t93.m9976k(r6, r0)
            if (r9 != r1) goto L61
            goto L6b
        L61:
            r0.f11081a = r3
            r0.f11084d = r4
            java.lang.Object r8 = r8.m9801c(r0)
            if (r8 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sb2.m9799a(z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m9800b(z80 z80Var) throws Throwable {
        ob2 ob2Var;
        if (z80Var instanceof ob2) {
            ob2Var = (ob2) z80Var;
            int i = ob2Var.f11713d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ob2Var.f11713d = i - Integer.MIN_VALUE;
            } else {
                ob2Var = new ob2(this, z80Var);
            }
        } else {
            ob2Var = new ob2(this, z80Var);
        }
        Object objM11678K = ob2Var.f11711b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ob2Var.f11713d;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objM11678K);
                long j = ((ld2) this.f15323a).f9827v;
                gm1 gm1Var = this.f15325c;
                ob2Var.f11710a = this;
                ob2Var.f11713d = 1;
                kj0 kj0Var = in0.f7320a;
                objM11678K = ym4.m11678K(cj0.f2297b, new ly0((qy0) gm1Var, j, null), ob2Var);
                if (objM11678K == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = ob2Var.f11710a;
                AbstractC2425a.m6890b(objM11678K);
            }
            int iIntValue = ((Number) objM11678K).intValue();
            if (iIntValue > 0) {
                lm1 lm1Var = this.f15326d;
                String strM10662o = vc4.m10662o(iIntValue, "LogCrashUploader: purged ", " unrecognized/legacy crash file(s)");
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.INFO, strM10662o, null);
            } else {
                lm1 lm1Var2 = this.f15326d;
                qd2 qd2Var2 = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, "LogCrashUploader: no unrecognized/legacy crash files to purge", null);
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            lm1 lm1Var3 = this.f15326d;
            String str = "LogCrashUploader: failed to purge unrecognized files: " + e2.getMessage();
            qd2 qd2Var3 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, str, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:36:0x010b  */
    /* JADX WARN: Code duplicated, block: B:37:0x010d A[Catch: Exception -> 0x0054, CancellationException -> 0x018b, PHI: r0 r2 r8 r9 r10 r14
  0x010d: PHI (r0v27 java.lang.Object) = (r0v37 java.lang.Object), (r0v3 java.lang.Object) binds: [B:35:0x0109, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r2v11 u64) = (r2v13 u64), (r2v14 u64) binds: [B:35:0x0109, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r8v6 java.util.Iterator) = (r8v7 java.util.Iterator), (r8v9 java.util.Iterator) binds: [B:35:0x0109, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r9v9 java.util.List) = (r9v10 java.util.List), (r9v12 java.util.List) binds: [B:35:0x0109, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r10v7 sb2) = (r10v8 sb2), (r10v10 sb2) binds: [B:35:0x0109, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r14v10 int) = (r14v11 int), (r14v15 int) binds: [B:35:0x0109, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {CancellationException -> 0x018b, Exception -> 0x0054, blocks: (B:34:0x00f5, B:37:0x010d, B:18:0x004f), top: B:54:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:42:0x015d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0183  */
    /* JADX WARN: Code duplicated, block: B:46:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
    
        if (r0 == r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0185, code lost:
    
        if (kotlin.Unit.INSTANCE == r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0188, code lost:
    
        if (r0 != r1) goto L48;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m9801c(p000.z80 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sb2.m9801c(z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c8, code lost:
    
        if (r11 == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0102, code lost:
    
        if (m9800b(r0) == r1) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, sb2] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v5, types: [sb2] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v3, types: [sb2] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m9802d(p000.z80 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sb2.m9802d(z80):java.lang.Object");
    }
}
