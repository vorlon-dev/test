package p008j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p008j$.nio.file.C2207k;
import p008j$.time.C2294h;
import p008j$.time.temporal.C2326t;
import p008j$.time.temporal.EnumC2307a;
import p008j$.time.temporal.InterfaceC2323q;

/* JADX INFO: renamed from: j$.time.chrono.y */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2264y implements InterfaceC2252m, Serializable {

    /* JADX INFO: renamed from: d */
    public static final C2264y f7882d;

    /* JADX INFO: renamed from: e */
    public static final C2264y[] f7883e;
    private static final long serialVersionUID = 1466499369062886794L;

    /* JADX INFO: renamed from: a */
    public final transient int f7884a;

    /* JADX INFO: renamed from: b */
    public final transient C2294h f7885b;

    /* JADX INFO: renamed from: c */
    public final transient String f7886c;

    static {
        C2264y c2264y = new C2264y(-1, C2294h.m6121h0(1868, 1, 1), "Meiji");
        f7882d = c2264y;
        f7883e = new C2264y[]{c2264y, new C2264y(0, C2294h.m6121h0(1912, 7, 30), "Taisho"), new C2264y(1, C2294h.m6121h0(1926, 12, 25), "Showa"), new C2264y(2, C2294h.m6121h0(1989, 1, 8), "Heisei"), new C2264y(3, C2294h.m6121h0(2019, 5, 1), "Reiwa")};
    }

    public C2264y(int i, C2294h c2294h, String str) {
        this.f7884a = i;
        this.f7885b = c2294h;
        this.f7886c = str;
    }

    /* JADX INFO: renamed from: p */
    public static C2264y m6066p(C2294h c2294h) {
        if (c2294h.m6128d0(C2263x.f7878d)) {
            C2207k.m5933g("JapaneseDate before Meiji 6 are not supported");
            return null;
        }
        for (int length = f7883e.length - 1; length >= 0; length--) {
            C2264y c2264y = f7883e[length];
            if (c2294h.compareTo(c2264y.f7885b) >= 0) {
                return c2264y;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static C2264y m6067r(int i) {
        int i2 = i + 1;
        if (i2 >= 0) {
            C2264y[] c2264yArr = f7883e;
            if (i2 < c2264yArr.length) {
                return c2264yArr[i2];
            }
        }
        C2207k.m5928b("Invalid era: ", i);
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2239e0((byte) 5, this);
    }

    @Override // p008j$.time.chrono.InterfaceC2252m
    public final int getValue() {
        return this.f7884a;
    }

    @Override // p008j$.time.temporal.InterfaceC2319m
    /* JADX INFO: renamed from: l */
    public final C2326t mo5967l(InterfaceC2323q interfaceC2323q) {
        EnumC2307a enumC2307a = EnumC2307a.ERA;
        return interfaceC2323q == enumC2307a ? C2261v.f7876c.mo6008D(enumC2307a) : super.mo5967l(interfaceC2323q);
    }

    /* JADX INFO: renamed from: q */
    public final C2264y m6068q() {
        C2264y[] c2264yArr = f7883e;
        if (this == c2264yArr[c2264yArr.length - 1]) {
            return null;
        }
        return m6067r(this.f7884a + 1);
    }

    public final String toString() {
        return this.f7886c;
    }
}
