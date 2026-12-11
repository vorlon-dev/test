package p008j$.time.chrono;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.concurrent.ConcurrentHashMap;
import p008j$.time.C2294h;
import p008j$.time.C2297k;
import p008j$.time.ZoneId;
import p008j$.time.ZoneOffset;
import p008j$.time.temporal.EnumC2307a;

/* JADX INFO: renamed from: j$.time.chrono.e0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2239e0 implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;

    /* JADX INFO: renamed from: a */
    public byte f7833a;

    /* JADX INFO: renamed from: b */
    public Object f7834b;

    public C2239e0(byte b, Object obj) {
        this.f7833a = b;
        this.f7834b = obj;
    }

    private Object readResolve() {
        return this.f7834b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object objM6047of;
        byte b = objectInput.readByte();
        this.f7833a = b;
        switch (b) {
            case 1:
                ConcurrentHashMap concurrentHashMap = AbstractC2230a.f7826a;
                objM6047of = InterfaceC2251l.m6047of(objectInput.readUTF());
                break;
            case 2:
                objM6047of = ((InterfaceC2232b) objectInput.readObject()).mo6020Q((C2297k) objectInput.readObject());
                break;
            case 3:
                objM6047of = ((InterfaceC2238e) objectInput.readObject()).mo5958J((ZoneOffset) objectInput.readObject()).mo5988I((ZoneId) objectInput.readObject());
                break;
            case 4:
                C2294h c2294h = C2263x.f7878d;
                int i = objectInput.readInt();
                byte b2 = objectInput.readByte();
                byte b3 = objectInput.readByte();
                C2261v.f7876c.getClass();
                objM6047of = new C2263x(C2294h.m6121h0(i, b2, b3));
                break;
            case 5:
                C2264y c2264y = C2264y.f7882d;
                objM6047of = C2264y.m6067r(objectInput.readByte());
                break;
            case 6:
                C2254o c2254o = (C2254o) objectInput.readObject();
                int i2 = objectInput.readInt();
                byte b4 = objectInput.readByte();
                byte b5 = objectInput.readByte();
                c2254o.getClass();
                objM6047of = new C2256q(c2254o, i2, b4, b5);
                break;
            case 7:
                int i3 = objectInput.readInt();
                byte b6 = objectInput.readByte();
                byte b7 = objectInput.readByte();
                C2231a0.f7828c.getClass();
                objM6047of = new C2235c0(C2294h.m6121h0(i3 + 1911, b6, b7));
                break;
            case 8:
                int i4 = objectInput.readInt();
                byte b8 = objectInput.readByte();
                byte b9 = objectInput.readByte();
                C2243g0.f7839c.getClass();
                objM6047of = new C2247i0(C2294h.m6121h0(i4 - 543, b8, b9));
                break;
            case 9:
                int i5 = C2244h.f7840e;
                objM6047of = new C2244h(InterfaceC2251l.m6047of(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.f7834b = objM6047of;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b = this.f7833a;
        Object obj = this.f7834b;
        objectOutput.writeByte(b);
        switch (b) {
            case 1:
                objectOutput.writeUTF(((AbstractC2230a) obj).getId());
                return;
            case 2:
                C2242g c2242g = (C2242g) obj;
                objectOutput.writeObject(c2242g.f7837a);
                objectOutput.writeObject(c2242g.f7838b);
                return;
            case 3:
                C2250k c2250k = (C2250k) obj;
                objectOutput.writeObject(c2250k.f7851a);
                objectOutput.writeObject(c2250k.f7852b);
                objectOutput.writeObject(c2250k.f7853c);
                return;
            case 4:
                C2263x c2263x = (C2263x) obj;
                c2263x.getClass();
                objectOutput.writeInt(c2263x.mo5951g(EnumC2307a.YEAR));
                objectOutput.writeByte(c2263x.mo5951g(EnumC2307a.MONTH_OF_YEAR));
                objectOutput.writeByte(c2263x.mo5951g(EnumC2307a.DAY_OF_MONTH));
                return;
            case 5:
                objectOutput.writeByte(((C2264y) obj).f7884a);
                return;
            case 6:
                C2256q c2256q = (C2256q) obj;
                objectOutput.writeObject(c2256q.f7866a);
                objectOutput.writeInt(c2256q.mo5951g(EnumC2307a.YEAR));
                objectOutput.writeByte(c2256q.mo5951g(EnumC2307a.MONTH_OF_YEAR));
                objectOutput.writeByte(c2256q.mo5951g(EnumC2307a.DAY_OF_MONTH));
                return;
            case 7:
                C2235c0 c2235c0 = (C2235c0) obj;
                c2235c0.getClass();
                objectOutput.writeInt(c2235c0.mo5951g(EnumC2307a.YEAR));
                objectOutput.writeByte(c2235c0.mo5951g(EnumC2307a.MONTH_OF_YEAR));
                objectOutput.writeByte(c2235c0.mo5951g(EnumC2307a.DAY_OF_MONTH));
                return;
            case 8:
                C2247i0 c2247i0 = (C2247i0) obj;
                c2247i0.getClass();
                objectOutput.writeInt(c2247i0.mo5951g(EnumC2307a.YEAR));
                objectOutput.writeByte(c2247i0.mo5951g(EnumC2307a.MONTH_OF_YEAR));
                objectOutput.writeByte(c2247i0.mo5951g(EnumC2307a.DAY_OF_MONTH));
                return;
            case 9:
                C2244h c2244h = (C2244h) obj;
                objectOutput.writeUTF(c2244h.f7841a.getId());
                objectOutput.writeInt(c2244h.f7842b);
                objectOutput.writeInt(c2244h.f7843c);
                objectOutput.writeInt(c2244h.f7844d);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    public C2239e0() {
    }
}
