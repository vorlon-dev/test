package com.google.android.play.core.integrity;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.ao */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0556ao extends IntegrityTokenRequest {

    /* JADX INFO: renamed from: a */
    private final String f2538a;

    /* JADX INFO: renamed from: b */
    private final Long f2539b;

    /* JADX INFO: renamed from: c */
    private final Object f2540c = null;

    public /* synthetic */ C0556ao(String str, Long l, Object obj, C0555an c0555an) {
        this.f2538a = str;
        this.f2539b = l;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m2151a() {
        return true;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final Long cloudProjectNumber() {
        return this.f2539b;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public final boolean equals(Object obj) {
        boolean z;
        Long l;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityTokenRequest) {
            IntegrityTokenRequest integrityTokenRequest = (IntegrityTokenRequest) obj;
            if (!this.f2538a.equals(integrityTokenRequest.nonce()) || ((l = this.f2539b) != null ? !l.equals(integrityTokenRequest.cloudProjectNumber()) : integrityTokenRequest.cloudProjectNumber() != null)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if ((obj instanceof C0556ao) && m2151a()) {
            return z;
        }
        return z;
    }

    public final int hashCode() {
        int iHashCode = this.f2538a.hashCode() ^ 1000003;
        Long l = this.f2539b;
        int iHashCode2 = (l == null ? 0 : l.hashCode()) ^ (iHashCode * 1000003);
        return m2151a() ? iHashCode2 * 1000003 : iHashCode2;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final String nonce() {
        return this.f2538a;
    }

    public final String toString() {
        String strConcat = "IntegrityTokenRequest{nonce=" + this.f2538a + ", cloudProjectNumber=" + this.f2539b;
        if (m2151a()) {
            strConcat = strConcat.concat(", network=null");
        }
        return strConcat.concat("}");
    }
}
