package p000;

/* JADX INFO: renamed from: zx */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3113zx extends AbstractC3019xx {

    /* JADX INFO: renamed from: b */
    public static final int f20801b = Integer.numberOfLeadingZeros(31);

    /* JADX INFO: renamed from: c */
    public static final C3113zx f20802c = new C3113zx("CharMatcher.whitespace()");

    @Override // p000.AbstractC0450ay
    /* JADX INFO: renamed from: c */
    public final boolean mo1288c(char c) {
        return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c) >>> f20801b) == c;
    }
}
