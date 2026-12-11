package p008j$.time;

import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;
import p008j$.nio.file.C2207k;
import p008j$.time.zone.C2338f;
import p008j$.time.zone.C2339g;
import p008j$.time.zone.C2340h;

/* JADX INFO: renamed from: j$.time.x */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2330x extends ZoneId {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f8038d = 0;
    private static final long serialVersionUID = 8386373296231747096L;

    /* JADX INFO: renamed from: b */
    public final String f8039b;

    /* JADX INFO: renamed from: c */
    public final transient C2338f f8040c;

    public C2330x(String str, C2338f c2338f) {
        this.f8039b = str;
        this.f8040c = c2338f;
    }

    /* JADX INFO: renamed from: d0 */
    public static C2330x m6195d0(String str, boolean z) {
        Objects.requireNonNull(str, "zoneId");
        int length = str.length();
        C2338f c2338fM6211a = null;
        if (length < 2) {
            C2207k.m5933g("Invalid ID for region-based ZoneId, invalid format: ".concat(str));
            return null;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt < 'a' || cCharAt > 'z') && ((cCharAt < 'A' || cCharAt > 'Z') && ((cCharAt != '/' || i == 0) && ((cCharAt < '0' || cCharAt > '9' || i == 0) && ((cCharAt != '~' || i == 0) && ((cCharAt != '.' || i == 0) && ((cCharAt != '_' || i == 0) && ((cCharAt != '+' || i == 0) && (cCharAt != '-' || i == 0))))))))) {
                C2207k.m5933g("Invalid ID for region-based ZoneId, invalid format: ".concat(str));
                return null;
            }
        }
        try {
            c2338fM6211a = C2340h.m6211a(str);
        } catch (C2339g e) {
            if (z) {
                throw e;
            }
        }
        return new C2330x(str, c2338fM6211a);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C2305s((byte) 7, this);
    }

    @Override // p008j$.time.ZoneId
    /* JADX INFO: renamed from: F */
    public final C2338f mo5977F() {
        C2338f c2338f = this.f8040c;
        return c2338f != null ? c2338f : C2340h.m6211a(this.f8039b);
    }

    @Override // p008j$.time.ZoneId
    /* JADX INFO: renamed from: b0 */
    public final void mo5978b0(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(7);
        dataOutput.writeUTF(this.f8039b);
    }

    @Override // p008j$.time.ZoneId
    public final String getId() {
        return this.f8039b;
    }
}
