package p008j$.time.zone;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p008j$.time.LocalDateTime;
import p008j$.time.ZoneOffset;

/* JADX INFO: renamed from: j$.time.zone.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2334b implements Comparable, Serializable {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f8045e = 0;
    private static final long serialVersionUID = -6946044323557704546L;

    /* JADX INFO: renamed from: a */
    public final long f8046a;

    /* JADX INFO: renamed from: b */
    public final LocalDateTime f8047b;

    /* JADX INFO: renamed from: c */
    public final ZoneOffset f8048c;

    /* JADX INFO: renamed from: d */
    public final ZoneOffset f8049d;

    public C2334b(long j, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f8046a = j;
        this.f8047b = LocalDateTime.m5957V(j, 0, zoneOffset);
        this.f8048c = zoneOffset;
        this.f8049d = zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2333a((byte) 2, this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f8046a, ((C2334b) obj).f8046a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2334b) {
            C2334b c2334b = (C2334b) obj;
            if (this.f8046a == c2334b.f8046a && this.f8048c.equals(c2334b.f8048c) && this.f8049d.equals(c2334b.f8049d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f8049d.f7820b, 16) ^ (this.f8047b.hashCode() ^ this.f8048c.f7820b);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m6201s() {
        return this.f8049d.f7820b > this.f8048c.f7820b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Transition[");
        sb.append(m6201s() ? "Gap" : "Overlap");
        sb.append(" at ");
        sb.append(this.f8047b);
        sb.append(this.f8048c);
        sb.append(" to ");
        sb.append(this.f8049d);
        sb.append(']');
        return sb.toString();
    }

    public C2334b(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f8046a = localDateTime.m6033A(zoneOffset);
        this.f8047b = localDateTime;
        this.f8048c = zoneOffset;
        this.f8049d = zoneOffset2;
    }
}
