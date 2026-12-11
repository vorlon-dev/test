package p000;

import java.security.spec.EncodedKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z06 extends EncodedKeySpec {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20206a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z06(byte[] bArr, int i) {
        super(bArr);
        this.f20206a = i;
    }

    @Override // java.security.spec.EncodedKeySpec
    public final String getFormat() {
        switch (this.f20206a) {
        }
        return "raw";
    }
}
