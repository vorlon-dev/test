package p008j$.time.zone;

import com.google.firebase.firestore.local.SQLitePersistence;
import io.ktor.sse.ServerSentEventKt;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import p008j$.nio.file.C2207k;
import p008j$.time.C2297k;
import p008j$.time.EnumC2266d;
import p008j$.time.EnumC2299m;
import p008j$.time.ZoneOffset;
import p008j$.time.temporal.EnumC2307a;

/* JADX INFO: renamed from: j$.time.zone.e */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2337e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;

    /* JADX INFO: renamed from: a */
    public final EnumC2299m f8052a;

    /* JADX INFO: renamed from: b */
    public final byte f8053b;

    /* JADX INFO: renamed from: c */
    public final EnumC2266d f8054c;

    /* JADX INFO: renamed from: d */
    public final C2297k f8055d;

    /* JADX INFO: renamed from: e */
    public final boolean f8056e;

    /* JADX INFO: renamed from: f */
    public final EnumC2336d f8057f;

    /* JADX INFO: renamed from: g */
    public final ZoneOffset f8058g;

    /* JADX INFO: renamed from: h */
    public final ZoneOffset f8059h;

    /* JADX INFO: renamed from: i */
    public final ZoneOffset f8060i;

    public C2337e(EnumC2299m enumC2299m, int i, EnumC2266d enumC2266d, C2297k c2297k, boolean z, EnumC2336d enumC2336d, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.f8052a = enumC2299m;
        this.f8053b = (byte) i;
        this.f8054c = enumC2266d;
        this.f8055d = c2297k;
        this.f8056e = z;
        this.f8057f = enumC2336d;
        this.f8058g = zoneOffset;
        this.f8059h = zoneOffset2;
        this.f8060i = zoneOffset3;
    }

    /* JADX INFO: renamed from: a */
    public static C2337e m6202a(DataInput dataInput) {
        C2337e c2337e;
        C2297k c2297kM6140F;
        ZoneOffset zoneOffsetM5981f0;
        int i;
        int i2 = dataInput.readInt();
        EnumC2299m enumC2299mM6157N = EnumC2299m.m6157N(i2 >>> 28);
        int i3 = ((264241152 & i2) >>> 22) - 32;
        int i4 = (3670016 & i2) >>> 19;
        EnumC2266d enumC2266dM6069s = i4 == 0 ? null : EnumC2266d.m6069s(i4);
        int i5 = (507904 & i2) >>> 14;
        EnumC2336d enumC2336d = EnumC2336d.values()[(i2 & 12288) >>> 12];
        int i6 = (i2 & 4080) >>> 4;
        int i7 = (i2 & 12) >>> 2;
        int i8 = i2 & 3;
        if (i5 == 31) {
            long j = dataInput.readInt();
            C2297k c2297k = C2297k.f7973e;
            EnumC2307a.SECOND_OF_DAY.m6170d0(j);
            int i9 = (int) (j / 3600);
            c2337e = null;
            long j2 = j - ((long) (i9 * 3600));
            int i10 = (int) (j2 / 60);
            c2297kM6140F = C2297k.m6140F(i9, i10, (int) (j2 - ((long) (i10 * 60))), 0);
        } else {
            c2337e = null;
            int i11 = i5 % 24;
            C2297k c2297k2 = C2297k.f7973e;
            EnumC2307a.HOUR_OF_DAY.m6170d0(i11);
            c2297kM6140F = C2297k.f7976h[i11];
        }
        ZoneOffset zoneOffsetM5981f1 = i6 == 255 ? ZoneOffset.m5981f0(dataInput.readInt()) : ZoneOffset.m5981f0((i6 - 128) * SQLitePersistence.MAX_ARGS);
        if (i7 == 3) {
            zoneOffsetM5981f0 = ZoneOffset.m5981f0(dataInput.readInt());
        } else {
            zoneOffsetM5981f0 = ZoneOffset.m5981f0((i7 * 1800) + zoneOffsetM5981f1.f7820b);
        }
        ZoneOffset zoneOffset = zoneOffsetM5981f0;
        if (i8 == 3) {
            i = dataInput.readInt();
        } else {
            i = (i8 * 1800) + zoneOffsetM5981f1.f7820b;
        }
        ZoneOffset zoneOffsetM5981f2 = ZoneOffset.m5981f0(i);
        boolean z = i5 == 24;
        Objects.requireNonNull(enumC2299mM6157N, "month");
        Objects.requireNonNull(c2297kM6140F, "time");
        Objects.requireNonNull(enumC2336d, "timeDefnition");
        if (i3 < -28 || i3 > 31 || i3 == 0) {
            C2207k.m5927a("Day of month indicator must be between -28 and 31 inclusive excluding zero");
            return c2337e;
        }
        if (z && !c2297kM6140F.equals(C2297k.f7975g)) {
            C2207k.m5927a("Time must be midnight when end of day flag is true");
            return c2337e;
        }
        if (c2297kM6140F.f7980d == 0) {
            return new C2337e(enumC2299mM6157N, i3, enumC2266dM6069s, c2297kM6140F, z, enumC2336d, zoneOffsetM5981f1, zoneOffset, zoneOffsetM5981f2);
        }
        C2207k.m5927a("Time's nano-of-second must be zero");
        return c2337e;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2333a((byte) 3, this);
    }

    /* JADX INFO: renamed from: b */
    public final void m6203b(DataOutput dataOutput) {
        byte b;
        int iM6152k0 = this.f8056e ? 86400 : this.f8055d.m6152k0();
        int i = this.f8058g.f7820b;
        int i2 = this.f8059h.f7820b - i;
        int i3 = this.f8060i.f7820b - i;
        if (iM6152k0 % 3600 == 0) {
            b = this.f8056e ? (byte) 24 : this.f8055d.f7977a;
        } else {
            b = 31;
        }
        int i4 = i % SQLitePersistence.MAX_ARGS == 0 ? (i / SQLitePersistence.MAX_ARGS) + 128 : 255;
        int i5 = (i2 == 0 || i2 == 1800 || i2 == 3600) ? i2 / 1800 : 3;
        int i6 = (i3 == 0 || i3 == 1800 || i3 == 3600) ? i3 / 1800 : 3;
        EnumC2266d enumC2266d = this.f8054c;
        dataOutput.writeInt((this.f8052a.getValue() << 28) + ((this.f8053b + 32) << 22) + ((enumC2266d == null ? 0 : enumC2266d.getValue()) << 19) + (b << 14) + (this.f8057f.ordinal() << 12) + (i4 << 4) + (i5 << 2) + i6);
        if (b == 31) {
            dataOutput.writeInt(iM6152k0);
        }
        if (i4 == 255) {
            dataOutput.writeInt(i);
        }
        if (i5 == 3) {
            dataOutput.writeInt(this.f8059h.f7820b);
        }
        if (i6 == 3) {
            dataOutput.writeInt(this.f8060i.f7820b);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2337e)) {
            return false;
        }
        C2337e c2337e = (C2337e) obj;
        return this.f8052a == c2337e.f8052a && this.f8053b == c2337e.f8053b && this.f8054c == c2337e.f8054c && this.f8057f == c2337e.f8057f && this.f8055d.equals(c2337e.f8055d) && this.f8056e == c2337e.f8056e && this.f8058g.equals(c2337e.f8058g) && this.f8059h.equals(c2337e.f8059h) && this.f8060i.equals(c2337e.f8060i);
    }

    public final int hashCode() {
        int iM6152k0 = ((this.f8055d.m6152k0() + (this.f8056e ? 1 : 0)) << 15) + (this.f8052a.ordinal() << 11) + ((this.f8053b + 32) << 5);
        EnumC2266d enumC2266d = this.f8054c;
        return this.f8060i.f7820b ^ ((this.f8058g.f7820b ^ (this.f8057f.ordinal() + (iM6152k0 + ((enumC2266d == null ? 7 : enumC2266d.ordinal()) << 2)))) ^ this.f8059h.f7820b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionRule[");
        sb.append(this.f8060i.f7820b - this.f8059h.f7820b > 0 ? "Gap " : "Overlap ");
        sb.append(this.f8059h);
        sb.append(" to ");
        sb.append(this.f8060i);
        sb.append(", ");
        EnumC2266d enumC2266d = this.f8054c;
        if (enumC2266d != null) {
            byte b = this.f8053b;
            if (b == -1) {
                sb.append(enumC2266d.name());
                sb.append(" on or before last day of ");
                sb.append(this.f8052a.name());
            } else if (b < 0) {
                sb.append(enumC2266d.name());
                sb.append(" on or before last day minus ");
                sb.append((-this.f8053b) - 1);
                sb.append(" of ");
                sb.append(this.f8052a.name());
            } else {
                sb.append(enumC2266d.name());
                sb.append(" on or after ");
                sb.append(this.f8052a.name());
                sb.append(' ');
                sb.append((int) this.f8053b);
            }
        } else {
            sb.append(this.f8052a.name());
            sb.append(' ');
            sb.append((int) this.f8053b);
        }
        sb.append(" at ");
        sb.append(this.f8056e ? "24:00" : this.f8055d.toString());
        sb.append(ServerSentEventKt.SPACE);
        sb.append(this.f8057f);
        sb.append(", standard offset ");
        sb.append(this.f8058g);
        sb.append(']');
        return sb.toString();
    }
}
