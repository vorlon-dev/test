package com.google.android.recaptcha.internal;

import android.content.Context;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.d40;
import p000.dr2;
import p000.fr2;
import p000.lk0;
import p000.qa0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzan {
    public d40 zza;
    private final qa0 zzb;
    private final zzek zzc;
    private final StandardIntegrityManager zzd;
    private long zzf;
    private boolean zzh;
    private zzao zze = zzao.zza;
    private final dr2 zzg = new fr2();

    public zzan(Context context, qa0 qa0Var, zzek zzekVar, StandardIntegrityManager standardIntegrityManager, long j) {
        this.zzb = qa0Var;
        this.zzc = zzekVar;
        this.zzd = standardIntegrityManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzi(Continuation continuation) throws Exception {
        zzag zzagVar;
        if (continuation instanceof zzag) {
            zzagVar = (zzag) continuation;
            int i = zzagVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzagVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzagVar = new zzag(this, continuation);
            }
        } else {
            zzagVar = new zzag(this, continuation);
        }
        Object obj = zzagVar.zza;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zzagVar.zzc;
        if (i2 != 0) {
            if (i2 == 1) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        lk0 lk0VarZza = zzbx.zza(this.zzd.prepareIntegrityToken(StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(this.zzf).build()));
        zzagVar.zzc = 1;
        Object objAwait = lk0VarZza.await(zzagVar);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        if (r8 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzj(java.lang.String r7, kotlin.coroutines.Continuation r8) throws java.lang.Exception {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.google.android.recaptcha.internal.zzah
            if (r0 == 0) goto L13
            r0 = r8
            com.google.android.recaptcha.internal.zzah r0 = (com.google.android.recaptcha.internal.zzah) r0
            int r1 = r0.zzc
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzc = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzah r0 = new com.google.android.recaptcha.internal.zzah
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.zza
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.zzc
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.AbstractC2425a.m6890b(r8)
            goto L6d
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            return r3
        L33:
            java.lang.String r7 = r0.zzd
            kotlin.AbstractC2425a.m6890b(r8)
            goto L4c
        L39:
            kotlin.AbstractC2425a.m6890b(r8)
            d40 r6 = r6.zzf()
            r0.zzd = r7
            r0.zzc = r5
            e40 r6 = (p000.e40) r6
            java.lang.Object r8 = r6.await(r0)
            if (r8 == r1) goto L74
        L4c:
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityTokenProvider r8 = (com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenProvider) r8
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityTokenRequest$Builder r6 = com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenRequest.builder()
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityTokenRequest$Builder r6 = r6.setRequestHash(r7)
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityTokenRequest r6 = r6.build()
            com.google.android.gms.tasks.Task r6 = r8.request(r6)
            lk0 r6 = com.google.android.recaptcha.internal.zzbx.zza(r6)
            r0.zzd = r3
            r0.zzc = r4
            java.lang.Object r8 = r6.await(r0)
            if (r8 != r1) goto L6d
            goto L74
        L6d:
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityToken r8 = (com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityToken) r8
            java.lang.String r6 = r8.token()
            return r6
        L74:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzan.zzj(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
    
        if (r10 != r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzc(java.lang.String r9, kotlin.coroutines.Continuation r10) throws java.lang.Exception {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.google.android.recaptcha.internal.zzaf
            if (r0 == 0) goto L13
            r0 = r10
            com.google.android.recaptcha.internal.zzaf r0 = (com.google.android.recaptcha.internal.zzaf) r0
            int r1 = r0.zzc
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzc = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzaf r0 = new com.google.android.recaptcha.internal.zzaf
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.zza
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.zzc
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L46
            if (r2 == r6) goto L3e
            if (r2 == r5) goto L36
            if (r2 != r4) goto L30
            kotlin.AbstractC2425a.m6890b(r10)
            goto L75
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            return r3
        L36:
            java.lang.String r8 = r0.zze
            com.google.android.recaptcha.internal.zzan r9 = r0.zzd
            kotlin.AbstractC2425a.m6890b(r10)
            goto L69
        L3e:
            java.lang.String r9 = r0.zze
            com.google.android.recaptcha.internal.zzan r8 = r0.zzd
            kotlin.AbstractC2425a.m6890b(r10)     // Catch: java.lang.Exception -> L59
            goto L56
        L46:
            kotlin.AbstractC2425a.m6890b(r10)
            r0.zzd = r8     // Catch: java.lang.Exception -> L59
            r0.zze = r9     // Catch: java.lang.Exception -> L59
            r0.zzc = r6     // Catch: java.lang.Exception -> L59
            java.lang.Object r10 = r8.zzj(r9, r0)     // Catch: java.lang.Exception -> L59
            if (r10 != r1) goto L56
            goto L78
        L56:
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Exception -> L59
            return r10
        L59:
            r0.zzd = r8
            r0.zze = r9
            r0.zzc = r5
            java.lang.Object r10 = r8.zze(r0)
            if (r10 != r1) goto L66
            goto L78
        L66:
            r7 = r9
            r9 = r8
            r8 = r7
        L69:
            r0.zzd = r3
            r0.zze = r3
            r0.zzc = r4
            java.lang.Object r10 = r9.zzj(r8, r0)
            if (r10 == r1) goto L78
        L75:
            java.lang.String r10 = (java.lang.String) r10
            return r10
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzan.zzc(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object zzd(long j, Continuation continuation) {
        this.zzf = j;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b5, code lost:
    
        if (kotlin.Unit.INSTANCE == r1) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zze(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.google.android.recaptcha.internal.zzak
            if (r0 == 0) goto L13
            r0 = r12
            com.google.android.recaptcha.internal.zzak r0 = (com.google.android.recaptcha.internal.zzak) r0
            int r1 = r0.zzd
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzd = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzak r0 = new com.google.android.recaptcha.internal.zzak
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.zzb
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.zzd
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L40
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2e
            kotlin.AbstractC2425a.m6890b(r12)
            goto Lb8
        L2e:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r11)
            return r5
        L34:
            java.lang.Object r11 = r0.zza
            dr2 r11 = (p000.dr2) r11
            com.google.android.recaptcha.internal.zzan r2 = r0.zze
            kotlin.AbstractC2425a.m6890b(r12)
            r12 = r11
            r11 = r2
            goto L53
        L40:
            kotlin.AbstractC2425a.m6890b(r12)
            dr2 r12 = r11.zzg
            r0.zze = r11
            r0.zza = r12
            r0.zzd = r4
            fr2 r12 = (p000.fr2) r12
            java.lang.Object r2 = r12.m3855d(r0)
            if (r2 == r1) goto Lc1
        L53:
            com.google.android.recaptcha.internal.zzao r2 = r11.zze     // Catch: java.lang.Throwable -> L65
            com.google.android.recaptcha.internal.zzao r6 = com.google.android.recaptcha.internal.zzao.zza     // Catch: java.lang.Throwable -> L65
            boolean r2 = p000.nz1.m7903b(r2, r6)     // Catch: java.lang.Throwable -> L65
            if (r2 != 0) goto L68
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L65
            fr2 r12 = (p000.fr2) r12
            r12.m3857f(r5)
            return r11
        L65:
            r0 = move-exception
            r11 = r0
            goto Lbb
        L68:
            com.google.android.recaptcha.internal.zzao r2 = com.google.android.recaptcha.internal.zzao.zzb     // Catch: java.lang.Throwable -> L65
            r11.zze = r2     // Catch: java.lang.Throwable -> L65
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L65
            fr2 r12 = (p000.fr2) r12
            r12.m3857f(r5)
            com.google.android.recaptcha.internal.zzek r12 = r11.zzc
            java.lang.String r2 = r12.zzd()
            r12.zzc(r2)
            r12.zzb(r3)
            r2 = 38
            com.google.android.recaptcha.internal.zzen r12 = r12.zzf(r2)
            e40 r2 = p000.tx3.m10176a()
            r11.zza = r2
            qa0 r2 = r11.zzb
            com.google.android.recaptcha.internal.zzam r6 = new com.google.android.recaptcha.internal.zzam
            r6.<init>(r11, r12, r5)
            r12 = 3
            p000.ym4.m11704s(r2, r5, r6, r12)
            r0.zze = r5
            r0.zza = r5
            r0.zzd = r3
            boolean r12 = r11.zzh
            if (r12 != 0) goto Lb3
            java.util.Timer r5 = new java.util.Timer
            r5.<init>()
            com.google.android.recaptcha.internal.zzai r6 = new com.google.android.recaptcha.internal.zzai
            r6.<init>(r11)
            r7 = 28800000(0x1b77400, double:1.42290906E-316)
            r9 = r7
            r5.schedule(r6, r7, r9)
            r11.zzh = r4
        Lb3:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            if (r11 != r1) goto Lb8
            goto Lc1
        Lb8:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        Lbb:
            fr2 r12 = (p000.fr2) r12
            r12.m3857f(r5)
            throw r11
        Lc1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzan.zze(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final d40 zzf() {
        d40 d40Var = this.zza;
        if (d40Var != null) {
            return d40Var;
        }
        return null;
    }
}
