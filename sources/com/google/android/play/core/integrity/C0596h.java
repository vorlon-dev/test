package com.google.android.play.core.integrity;

import p000.vc4;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.h */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0596h extends StandardIntegrityManager.StandardIntegrityTokenRequest {

    /* JADX INFO: renamed from: a */
    private final String f2611a;

    public /* synthetic */ C0596h(String str, C0595g c0595g) {
        this.f2611a = str;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenRequest
    /* JADX INFO: renamed from: a */
    public final String mo2133a() {
        return this.f2611a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StandardIntegrityManager.StandardIntegrityTokenRequest)) {
            return false;
        }
        StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest = (StandardIntegrityManager.StandardIntegrityTokenRequest) obj;
        String str = this.f2611a;
        if (str == null) {
            return standardIntegrityTokenRequest.mo2133a() == null;
        }
        return str.equals(standardIntegrityTokenRequest.mo2133a());
    }

    public final int hashCode() {
        String str = this.f2611a;
        return (str == null ? 0 : str.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return vc4.m10665r(new StringBuilder("StandardIntegrityTokenRequest{requestHash="), this.f2611a, "}");
    }
}
