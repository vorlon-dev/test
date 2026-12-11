package p000;

import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class cl2 {

    /* JADX INFO: renamed from: d */
    public static final BitSet f2350d;

    /* JADX INFO: renamed from: a */
    public final String f2351a;

    /* JADX INFO: renamed from: b */
    public final byte[] f2352b;

    /* JADX INFO: renamed from: c */
    public final Object f2353c;

    static {
        BitSet bitSet = new BitSet(127);
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        for (char c = '0'; c <= '9'; c = (char) (c + 1)) {
            bitSet.set(c);
        }
        for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
            bitSet.set(c2);
        }
        f2350d = bitSet;
    }

    public cl2(Object obj, String str, boolean z) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        jd1.m6448t(lowerCase, "name");
        jd1.m6443o(!lowerCase.isEmpty(), "token must have at least 1 tchar");
        if (lowerCase.equals("connection")) {
            fl2.f5119c.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
        }
        for (int i = 0; i < lowerCase.length(); i++) {
            char cCharAt = lowerCase.charAt(i);
            if ((!z || cCharAt != ':' || i != 0) && !f2350d.get(cCharAt)) {
                C0522cg.m1952l(AbstractC3062yw.m11787p("Invalid character '%s' in key name '%s'", Character.valueOf(cCharAt), lowerCase));
                throw null;
            }
        }
        this.f2351a = lowerCase;
        this.f2352b = lowerCase.getBytes(AbstractC2582ny.f11451a);
        this.f2353c = obj;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo398a(byte[] bArr);

    /* JADX INFO: renamed from: b */
    public abstract byte[] mo399b(Object obj);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f2351a.equals(((cl2) obj).f2351a);
    }

    public final int hashCode() {
        return this.f2351a.hashCode();
    }

    public final String toString() {
        return vc4.m10665r(new StringBuilder("Key{name='"), this.f2351a, "'}");
    }
}
