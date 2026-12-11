package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: el */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1392el extends su0 {

    /* JADX INFO: renamed from: a */
    public final byte[] f4457a;

    /* JADX INFO: renamed from: b */
    public final byte[] f4458b;

    public C1392el(byte[] bArr, byte[] bArr2) {
        this.f4457a = bArr;
        this.f4458b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof su0) {
            su0 su0Var = (su0) obj;
            boolean z = su0Var instanceof C1392el;
            C1392el c1392el = (C1392el) su0Var;
            if (Arrays.equals(this.f4457a, z ? c1392el.f4457a : c1392el.f4457a)) {
                C1392el c1392el2 = (C1392el) su0Var;
                if (Arrays.equals(this.f4458b, z ? c1392el2.f4458b : c1392el2.f4458b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f4458b) ^ ((Arrays.hashCode(this.f4457a) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f4457a) + ", encryptedBlob=" + Arrays.toString(this.f4458b) + "}";
    }
}
