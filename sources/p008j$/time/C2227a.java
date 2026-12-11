package p008j$.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;

/* JADX INFO: renamed from: j$.time.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2227a extends AbstractC2148g implements Serializable {
    private static final long serialVersionUID = 6740630888130243051L;

    /* JADX INFO: renamed from: a */
    public final ZoneId f7825a;

    static {
        System.currentTimeMillis();
        ZoneOffset zoneOffset = ZoneOffset.UTC;
    }

    public C2227a(ZoneId zoneId) {
        this.f7825a = zoneId;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2227a) {
            return this.f7825a.equals(((C2227a) obj).f7825a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7825a.hashCode() + 1;
    }

    public final String toString() {
        return "SystemClock[" + this.f7825a + "]";
    }
}
