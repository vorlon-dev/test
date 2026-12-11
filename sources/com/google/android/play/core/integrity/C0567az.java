package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.az */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0567az implements StandardIntegrityManager {

    /* JADX INFO: renamed from: a */
    private final C0582bn f2557a;

    /* JADX INFO: renamed from: b */
    private final C0588bt f2558b;

    public C0567az(C0582bn c0582bn, C0588bt c0588bt) {
        this.f2557a = c0582bn;
        this.f2558b = c0588bt;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Task m2158a(StandardIntegrityManager.PrepareIntegrityTokenRequest prepareIntegrityTokenRequest, Long l) throws Exception {
        final long jMo2132b = prepareIntegrityTokenRequest.mo2132b();
        final long jLongValue = l.longValue();
        prepareIntegrityTokenRequest.mo2131a();
        final C0588bt c0588bt = this.f2558b;
        final int i = 0;
        return Tasks.forResult(new StandardIntegrityManager.StandardIntegrityTokenProvider(jMo2132b, jLongValue, i) { // from class: com.google.android.play.core.integrity.bs

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ long f2603b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ long f2604c;

            @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenProvider
            public final Task request(StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest) {
                return this.f2602a.m2179a(this.f2603b, this.f2604c, 0, standardIntegrityTokenRequest);
            }
        });
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager
    public final Task<StandardIntegrityManager.StandardIntegrityTokenProvider> prepareIntegrityToken(final StandardIntegrityManager.PrepareIntegrityTokenRequest prepareIntegrityTokenRequest) {
        long jMo2132b = prepareIntegrityTokenRequest.mo2132b();
        prepareIntegrityTokenRequest.mo2131a();
        return this.f2557a.m2178e(jMo2132b, 0).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.play.core.integrity.ay
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return this.f2555a.m2158a(prepareIntegrityTokenRequest, (Long) obj);
            }
        });
    }
}
