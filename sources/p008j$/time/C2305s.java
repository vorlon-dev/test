package p008j$.time;

import androidx.media3.common.C0104C;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.Objects;
import p008j$.nio.file.C2207k;
import p008j$.time.temporal.EnumC2307a;

/* JADX INFO: renamed from: j$.time.s */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2305s implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;

    /* JADX INFO: renamed from: a */
    public byte f7996a;

    /* JADX INFO: renamed from: b */
    public Object f7997b;

    public C2305s(byte b, Object obj) {
        this.f7996a = b;
        this.f7997b = obj;
    }

    /* JADX INFO: renamed from: a */
    public static Object m6164a(byte b, ObjectInput objectInput) throws IOException {
        switch (b) {
            case 1:
                C2267e c2267e = C2267e.f7890c;
                long j = objectInput.readLong();
                long j2 = objectInput.readInt();
                return C2267e.m6070F(Math.addExact(j, Math.floorDiv(j2, C0104C.NANOS_PER_SECOND)), (int) Math.floorMod(j2, C0104C.NANOS_PER_SECOND));
            case 2:
                Instant instant = Instant.f7803c;
                return Instant.ofEpochSecond(objectInput.readLong(), objectInput.readInt());
            case 3:
                C2294h c2294h = C2294h.f7965d;
                return C2294h.m6121h0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return C2297k.m6144i0(objectInput);
            case 5:
                LocalDateTime localDateTime = LocalDateTime.f7808c;
                C2294h c2294h2 = C2294h.f7965d;
                return LocalDateTime.m5956N(C2294h.m6121h0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), C2297k.m6144i0(objectInput));
            case 6:
                LocalDateTime localDateTime2 = LocalDateTime.f7808c;
                C2294h c2294h3 = C2294h.f7965d;
                LocalDateTime localDateTimeM5956N = LocalDateTime.m5956N(C2294h.m6121h0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), C2297k.m6144i0(objectInput));
                ZoneOffset zoneOffsetM5983h0 = ZoneOffset.m5983h0(objectInput);
                ZoneId zoneId = (ZoneId) m6164a(objectInput.readByte(), objectInput);
                Objects.requireNonNull(zoneId, "zone");
                if (!(zoneId instanceof ZoneOffset) || zoneOffsetM5983h0.equals(zoneId)) {
                    return new ZonedDateTime(localDateTimeM5956N, zoneId, zoneOffsetM5983h0);
                }
                C2207k.m5927a("ZoneId must match ZoneOffset");
                return null;
            case 7:
                int i = C2330x.f8038d;
                return ZoneId.m5973K(objectInput.readUTF(), false);
            case 8:
                return ZoneOffset.m5983h0(objectInput);
            case 9:
                int i2 = C2303q.f7989c;
                return new C2303q(C2297k.m6144i0(objectInput), ZoneOffset.m5983h0(objectInput));
            case 10:
                int i3 = OffsetDateTime.f7812c;
                C2294h c2294h4 = C2294h.f7965d;
                return new OffsetDateTime(LocalDateTime.m5956N(C2294h.m6121h0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), C2297k.m6144i0(objectInput)), ZoneOffset.m5983h0(objectInput));
            case 11:
                int i4 = C2327u.f8031b;
                return C2327u.m6185s(objectInput.readInt());
            case 12:
                int i5 = C2329w.f8035c;
                int i6 = objectInput.readInt();
                byte b2 = objectInput.readByte();
                EnumC2307a.YEAR.m6170d0(i6);
                EnumC2307a.MONTH_OF_YEAR.m6170d0(b2);
                return new C2329w(i6, b2);
            case 13:
                int i7 = C2301o.f7985c;
                byte b3 = objectInput.readByte();
                byte b4 = objectInput.readByte();
                EnumC2299m enumC2299mM6157N = EnumC2299m.m6157N(b3);
                Objects.requireNonNull(enumC2299mM6157N, "month");
                EnumC2307a.DAY_OF_MONTH.m6170d0(b4);
                if (b4 <= enumC2299mM6157N.m6159K()) {
                    return new C2301o(enumC2299mM6157N.getValue(), b4);
                }
                throw new C2228b("Illegal value for DayOfMonth field, value " + ((int) b4) + " is not valid for month " + enumC2299mM6157N.name());
            case 14:
                C2304r c2304r = C2304r.f7992d;
                return C2304r.m6163a(objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.f7997b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        byte b = objectInput.readByte();
        this.f7996a = b;
        this.f7997b = m6164a(b, objectInput);
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b = this.f7996a;
        Object obj = this.f7997b;
        objectOutput.writeByte(b);
        switch (b) {
            case 1:
                C2267e c2267e = (C2267e) obj;
                objectOutput.writeLong(c2267e.f7891a);
                objectOutput.writeInt(c2267e.f7892b);
                return;
            case 2:
                Instant instant = (Instant) obj;
                objectOutput.writeLong(instant.f7806a);
                objectOutput.writeInt(instant.f7807b);
                return;
            case 3:
                C2294h c2294h = (C2294h) obj;
                objectOutput.writeInt(c2294h.f7967a);
                objectOutput.writeByte(c2294h.f7968b);
                objectOutput.writeByte(c2294h.f7969c);
                return;
            case 4:
                ((C2297k) obj).m6155n0(objectOutput);
                return;
            case 5:
                LocalDateTime localDateTime = (LocalDateTime) obj;
                C2294h c2294h2 = localDateTime.f7810a;
                objectOutput.writeInt(c2294h2.f7967a);
                objectOutput.writeByte(c2294h2.f7968b);
                objectOutput.writeByte(c2294h2.f7969c);
                localDateTime.f7811b.m6155n0(objectOutput);
                return;
            case 6:
                ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
                LocalDateTime localDateTime2 = zonedDateTime.f7822a;
                C2294h c2294h3 = localDateTime2.f7810a;
                objectOutput.writeInt(c2294h3.f7967a);
                objectOutput.writeByte(c2294h3.f7968b);
                objectOutput.writeByte(c2294h3.f7969c);
                localDateTime2.f7811b.m6155n0(objectOutput);
                zonedDateTime.f7823b.m5984i0(objectOutput);
                zonedDateTime.f7824c.mo5978b0(objectOutput);
                return;
            case 7:
                objectOutput.writeUTF(((C2330x) obj).f8039b);
                return;
            case 8:
                ((ZoneOffset) obj).m5984i0(objectOutput);
                return;
            case 9:
                C2303q c2303q = (C2303q) obj;
                c2303q.f7990a.m6155n0(objectOutput);
                c2303q.f7991b.m5984i0(objectOutput);
                return;
            case 10:
                OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
                LocalDateTime localDateTime3 = offsetDateTime.f7813a;
                C2294h c2294h4 = localDateTime3.f7810a;
                objectOutput.writeInt(c2294h4.f7967a);
                objectOutput.writeByte(c2294h4.f7968b);
                objectOutput.writeByte(c2294h4.f7969c);
                localDateTime3.f7811b.m6155n0(objectOutput);
                offsetDateTime.f7814b.m5984i0(objectOutput);
                return;
            case 11:
                objectOutput.writeInt(((C2327u) obj).f8032a);
                return;
            case 12:
                C2329w c2329w = (C2329w) obj;
                objectOutput.writeInt(c2329w.f8036a);
                objectOutput.writeByte(c2329w.f8037b);
                return;
            case 13:
                C2301o c2301o = (C2301o) obj;
                objectOutput.writeByte(c2301o.f7986a);
                objectOutput.writeByte(c2301o.f7987b);
                return;
            case 14:
                C2304r c2304r = (C2304r) obj;
                objectOutput.writeInt(c2304r.f7993a);
                objectOutput.writeInt(c2304r.f7994b);
                objectOutput.writeInt(c2304r.f7995c);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    public C2305s() {
    }
}
