package p008j$.time.zone;

import com.google.firebase.firestore.local.SQLitePersistence;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.TimeZone;
import p008j$.nio.file.C2207k;
import p008j$.time.ZoneOffset;

/* JADX INFO: renamed from: j$.time.zone.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2333a implements Externalizable {
    private static final long serialVersionUID = -8885321777449118786L;

    /* JADX INFO: renamed from: a */
    public byte f8043a;

    /* JADX INFO: renamed from: b */
    public Object f8044b;

    public C2333a(byte b, Object obj) {
        this.f8043a = b;
        this.f8044b = obj;
    }

    /* JADX INFO: renamed from: a */
    public static long m6197a(DataInput dataInput) {
        int i = dataInput.readByte() & 255;
        if (i == 255) {
            return dataInput.readLong();
        }
        return (((long) (((i << 16) + ((dataInput.readByte() & 255) << 8)) + (dataInput.readByte() & 255))) * 900) - 4575744000L;
    }

    /* JADX INFO: renamed from: b */
    public static ZoneOffset m6198b(DataInput dataInput) throws IOException {
        byte b = dataInput.readByte();
        return b == 127 ? ZoneOffset.m5981f0(dataInput.readInt()) : ZoneOffset.m5981f0(b * 900);
    }

    /* JADX INFO: renamed from: c */
    public static void m6199c(long j, DataOutput dataOutput) throws IOException {
        if (j < -4575744000L || j >= 10413792000L || j % 900 != 0) {
            dataOutput.writeByte(255);
            dataOutput.writeLong(j);
        } else {
            int i = (int) ((j + 4575744000L) / 900);
            dataOutput.writeByte((i >>> 16) & 255);
            dataOutput.writeByte((i >>> 8) & 255);
            dataOutput.writeByte(i & 255);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m6200d(ZoneOffset zoneOffset, DataOutput dataOutput) throws IOException {
        int i = zoneOffset.f7820b;
        int i2 = i % SQLitePersistence.MAX_ARGS == 0 ? i / SQLitePersistence.MAX_ARGS : 127;
        dataOutput.writeByte(i2);
        if (i2 == 127) {
            dataOutput.writeInt(i);
        }
    }

    private Object readResolve() {
        return this.f8044b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object c2338f;
        byte b = objectInput.readByte();
        this.f8043a = b;
        if (b == 1) {
            long[] jArr = C2338f.f8061i;
            int i = objectInput.readInt();
            long[] jArr2 = i == 0 ? jArr : new long[i];
            for (int i2 = 0; i2 < i; i2++) {
                jArr2[i2] = m6197a(objectInput);
            }
            int i3 = i + 1;
            ZoneOffset[] zoneOffsetArr = new ZoneOffset[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                zoneOffsetArr[i4] = m6198b(objectInput);
            }
            int i5 = objectInput.readInt();
            if (i5 != 0) {
                jArr = new long[i5];
            }
            long[] jArr3 = jArr;
            for (int i6 = 0; i6 < i5; i6++) {
                jArr3[i6] = m6197a(objectInput);
            }
            int i7 = i5 + 1;
            ZoneOffset[] zoneOffsetArr2 = new ZoneOffset[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                zoneOffsetArr2[i8] = m6198b(objectInput);
            }
            int i9 = objectInput.readByte();
            C2337e[] c2337eArr = i9 == 0 ? C2338f.f8062j : new C2337e[i9];
            for (int i10 = 0; i10 < i9; i10++) {
                c2337eArr[i10] = C2337e.m6202a(objectInput);
            }
            c2338f = new C2338f(jArr2, zoneOffsetArr, jArr3, zoneOffsetArr2, c2337eArr);
        } else if (b == 2) {
            int i11 = C2334b.f8045e;
            long jM6197a = m6197a(objectInput);
            ZoneOffset zoneOffsetM6198b = m6198b(objectInput);
            ZoneOffset zoneOffsetM6198b2 = m6198b(objectInput);
            if (zoneOffsetM6198b.equals(zoneOffsetM6198b2)) {
                C2207k.m5927a("Offsets must not be equal");
                return;
            }
            c2338f = new C2334b(jM6197a, zoneOffsetM6198b, zoneOffsetM6198b2);
        } else if (b == 3) {
            c2338f = C2337e.m6202a(objectInput);
        } else {
            if (b != 100) {
                throw new StreamCorruptedException("Unknown serialized type");
            }
            c2338f = new C2338f(TimeZone.getTimeZone(objectInput.readUTF()));
        }
        this.f8044b = c2338f;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b = this.f8043a;
        Object obj = this.f8044b;
        objectOutput.writeByte(b);
        if (b != 1) {
            if (b == 2) {
                C2334b c2334b = (C2334b) obj;
                m6199c(c2334b.f8046a, objectOutput);
                m6200d(c2334b.f8048c, objectOutput);
                m6200d(c2334b.f8049d, objectOutput);
                return;
            }
            if (b == 3) {
                ((C2337e) obj).m6203b(objectOutput);
                return;
            } else {
                if (b != 100) {
                    throw new InvalidClassException("Unknown serialized type");
                }
                objectOutput.writeUTF(((C2338f) obj).f8071g.getID());
                return;
            }
        }
        C2338f c2338f = (C2338f) obj;
        objectOutput.writeInt(c2338f.f8065a.length);
        for (long j : c2338f.f8065a) {
            m6199c(j, objectOutput);
        }
        for (ZoneOffset zoneOffset : c2338f.f8066b) {
            m6200d(zoneOffset, objectOutput);
        }
        objectOutput.writeInt(c2338f.f8067c.length);
        for (long j2 : c2338f.f8067c) {
            m6199c(j2, objectOutput);
        }
        for (ZoneOffset zoneOffset2 : c2338f.f8069e) {
            m6200d(zoneOffset2, objectOutput);
        }
        objectOutput.writeByte(c2338f.f8070f.length);
        for (C2337e c2337e : c2338f.f8070f) {
            c2337e.m6203b(objectOutput);
        }
    }

    public C2333a() {
    }
}
