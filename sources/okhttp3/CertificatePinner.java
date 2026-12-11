package okhttp3;

import java.util.ArrayList;
import java.util.Set;
import okhttp3.internal.tls.CertificateChainCleaner;
import p000.h10;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CertificatePinner {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: c */
    public static final CertificatePinner f11955c = new CertificatePinner(h10.m4391g1(new Builder().f11958a), null);

    /* JADX INFO: renamed from: a */
    public final Set f11956a;

    /* JADX INFO: renamed from: b */
    public final CertificateChainCleaner f11957b;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        public final ArrayList f11958a = new ArrayList();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Pin {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Pin);
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            throw null;
        }
    }

    public CertificatePinner(Set set, CertificateChainCleaner certificateChainCleaner) {
        this.f11956a = set;
        this.f11957b = certificateChainCleaner;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CertificatePinner)) {
            return false;
        }
        CertificatePinner certificatePinner = (CertificatePinner) obj;
        return certificatePinner.f11956a.equals(this.f11956a) && nz1.m7903b(certificatePinner.f11957b, this.f11957b);
    }

    public final int hashCode() {
        int iHashCode = (this.f11956a.hashCode() + 1517) * 41;
        CertificateChainCleaner certificateChainCleaner = this.f11957b;
        return iHashCode + (certificateChainCleaner != null ? certificateChainCleaner.hashCode() : 0);
    }
}
