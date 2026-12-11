package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbq {
    public static final zzbq zza = new zzbq();

    private zzbq() {
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(2:4|(1:6)(1:7))(1:7)|8|(3:(1:(2:12|13)(2:14|15))(4:16|38|17|18)|28|(3:30|(1:32)|33)(1:37))(1:21)|40|22|(1:36)(1:25)) */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        r14 = r12;
        r12 = r1;
        r1 = r14;
        r14 = r10;
        r10 = r8;
        r8 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ac, code lost:
    
        if (p000.t93.m9976k(r6, r1) != r2) goto L13;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ac -> B:13:0x003d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zza(p000.n91 r17, long r18, long r20, double r22, p000.n91 r24, kotlin.coroutines.Continuation r25) throws java.lang.Exception {
        /*
            r16 = this;
            r0 = r25
            boolean r1 = r0 instanceof com.google.android.recaptcha.internal.zzbp
            if (r1 == 0) goto L15
            r1 = r0
            com.google.android.recaptcha.internal.zzbp r1 = (com.google.android.recaptcha.internal.zzbp) r1
            int r2 = r1.zzh
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.zzh = r2
            goto L1c
        L15:
            com.google.android.recaptcha.internal.zzbp r1 = new com.google.android.recaptcha.internal.zzbp
            r2 = r16
            r1.<init>(r2, r0)
        L1c:
            java.lang.Object r0 = r1.zzf
            java.lang.Object r2 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r3 = r1.zzh
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L5f
            if (r3 == r5) goto L4b
            if (r3 != r4) goto L44
            long r6 = r1.zzd
            double r8 = r1.zze
            long r10 = r1.zzc
            java.lang.Object r3 = r1.zzb
            n91 r3 = (p000.n91) r3
            java.lang.Object r12 = r1.zza
            n91 r12 = (p000.n91) r12
            kotlin.AbstractC2425a.m6890b(r0)
        L3d:
            r14 = r12
            r12 = r1
            r1 = r14
            r14 = r10
            r10 = r8
            r8 = r14
            goto L6d
        L44:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r0)
            r0 = 0
            return r0
        L4b:
            long r6 = r1.zzd
            double r8 = r1.zze
            long r10 = r1.zzc
            java.lang.Object r3 = r1.zzb
            n91 r3 = (p000.n91) r3
            java.lang.Object r12 = r1.zza
            n91 r12 = (p000.n91) r12
            kotlin.AbstractC2425a.m6890b(r0)     // Catch: java.lang.Exception -> L5d
            return r0
        L5d:
            r0 = move-exception
            goto L88
        L5f:
            kotlin.AbstractC2425a.m6890b(r0)
            r6 = r18
            r8 = r20
            r10 = r22
            r3 = r24
            r12 = r1
            r1 = r17
        L6d:
            r12.zza = r1     // Catch: java.lang.Exception -> L81
            r12.zzb = r3     // Catch: java.lang.Exception -> L81
            r12.zzc = r8     // Catch: java.lang.Exception -> L81
            r12.zze = r10     // Catch: java.lang.Exception -> L81
            r12.zzd = r6     // Catch: java.lang.Exception -> L81
            r12.zzh = r5     // Catch: java.lang.Exception -> L81
            java.lang.Object r0 = r3.invoke(r12)     // Catch: java.lang.Exception -> L81
            if (r0 != r2) goto L80
            goto Laf
        L80:
            return r0
        L81:
            r0 = move-exception
            r14 = r12
            r12 = r1
            r1 = r14
            r14 = r10
            r10 = r8
            r8 = r14
        L88:
            java.lang.Object r13 = r12.invoke(r0)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Lb0
            double r6 = (double) r6
            double r6 = r6 * r8
            long r6 = (long) r6
            int r0 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r0 <= 0) goto L9c
            r6 = r10
        L9c:
            r1.zza = r12
            r1.zzb = r3
            r1.zzc = r10
            r1.zze = r8
            r1.zzd = r6
            r1.zzh = r4
            java.lang.Object r0 = p000.t93.m9976k(r6, r1)
            if (r0 == r2) goto Laf
            goto L3d
        Laf:
            return r2
        Lb0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzbq.zza(n91, long, long, double, n91, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
