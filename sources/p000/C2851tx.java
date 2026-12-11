package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: tx */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C2851tx extends AbstractC0450ay {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16538a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f16539b;

    public C2851tx(String str) {
        char[] charArray = str.toString().toCharArray();
        this.f16539b = charArray;
        Arrays.sort(charArray);
    }

    @Override // p000.je3
    public final boolean apply(Object obj) {
        switch (this.f16538a) {
            case 0:
                break;
        }
        return mo1288c(((Character) obj).charValue());
    }

    @Override // p000.AbstractC0450ay
    /* JADX INFO: renamed from: c */
    public final boolean mo1288c(char c) {
        switch (this.f16538a) {
            case 0:
                return Arrays.binarySearch((char[]) this.f16539b, c) >= 0;
            default:
                return !((AbstractC0450ay) this.f16539b).mo1288c(c);
        }
    }

    @Override // p000.AbstractC0450ay
    /* JADX INFO: renamed from: d */
    public AbstractC0450ay mo1289d() {
        switch (this.f16538a) {
            case 1:
                return (AbstractC0450ay) this.f16539b;
            default:
                return super.mo1289d();
        }
    }

    public final String toString() {
        int i = this.f16538a;
        Object obj = this.f16539b;
        switch (i) {
            case 0:
                StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
                for (char c : (char[]) obj) {
                    sb.append(AbstractC0450ay.m1286a(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((AbstractC0450ay) obj) + ".negate()";
        }
    }

    public C2851tx(AbstractC0450ay abstractC0450ay) {
        abstractC0450ay.getClass();
        this.f16539b = abstractC0450ay;
    }
}
