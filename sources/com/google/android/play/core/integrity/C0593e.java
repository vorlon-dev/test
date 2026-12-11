package com.google.android.play.core.integrity;

import p000.n32;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.e */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0593e extends StandardIntegrityManager.PrepareIntegrityTokenRequest {

    /* JADX INFO: renamed from: a */
    private final long f2609a;

    public /* synthetic */ C0593e(long j, int i, C0592d c0592d) {
        this.f2609a = j;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest
    /* JADX INFO: renamed from: a */
    public final int mo2131a() {
        return 0;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest
    /* JADX INFO: renamed from: b */
    public final long mo2132b() {
        return this.f2609a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof StandardIntegrityManager.PrepareIntegrityTokenRequest) {
            StandardIntegrityManager.PrepareIntegrityTokenRequest prepareIntegrityTokenRequest = (StandardIntegrityManager.PrepareIntegrityTokenRequest) obj;
            if (this.f2609a == prepareIntegrityTokenRequest.mo2132b()) {
                prepareIntegrityTokenRequest.mo2131a();
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f2609a;
        return (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
    }

    public final String toString() {
        return n32.m7635k(new StringBuilder("PrepareIntegrityTokenRequest{cloudProjectNumber="), this.f2609a, ", webViewRequestMode=0}");
    }
}
