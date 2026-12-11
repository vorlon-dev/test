package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u80 implements e32 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f16829b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String[] f16830c;

    public /* synthetic */ u80(String[] strArr, int i) {
        this.f16829b = i;
        this.f16830c = strArr;
    }

    @Override // java.lang.annotation.Annotation
    public final /* synthetic */ Class annotationType() {
        switch (this.f16829b) {
        }
        return e32.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        int i = this.f16829b;
        String[] strArr = this.f16830c;
        switch (i) {
            case 0:
                return (obj instanceof e32) && Arrays.equals(strArr, ((e32) obj).names());
            case 1:
                return (obj instanceof e32) && Arrays.equals(strArr, ((e32) obj).names());
            case 2:
                return (obj instanceof e32) && Arrays.equals(strArr, ((e32) obj).names());
            default:
                return (obj instanceof e32) && Arrays.equals(strArr, ((e32) obj).names());
        }
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        int iHashCode;
        int i = this.f16829b;
        String[] strArr = this.f16830c;
        switch (i) {
            case 0:
                iHashCode = Arrays.hashCode(strArr);
                break;
            case 1:
                iHashCode = Arrays.hashCode(strArr);
                break;
            case 2:
                iHashCode = Arrays.hashCode(strArr);
                break;
            default:
                iHashCode = Arrays.hashCode(strArr);
                break;
        }
        return iHashCode ^ 397397176;
    }

    @Override // p000.e32
    public final /* synthetic */ String[] names() {
        int i = this.f16829b;
        return this.f16830c;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        int i = this.f16829b;
        String string = Arrays.toString(this.f16830c);
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return n32.m7633i("@kotlinx.serialization.json.JsonNames(names=", string, ")");
    }
}
