package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ph3 implements n13 {

    /* JADX INFO: renamed from: f */
    public static final Charset f13445f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g */
    public static final dy0 f13446g = new dy0(Constants.KEY, ba0.m1383v(ba0.m1382u(mh3.class, new C2519mf(1))));

    /* JADX INFO: renamed from: h */
    public static final dy0 f13447h = new dy0("value", ba0.m1383v(ba0.m1382u(mh3.class, new C2519mf(2))));

    /* JADX INFO: renamed from: i */
    public static final l22 f13448i = new l22(1);

    /* JADX INFO: renamed from: a */
    public OutputStream f13449a;

    /* JADX INFO: renamed from: b */
    public final HashMap f13450b;

    /* JADX INFO: renamed from: c */
    public final HashMap f13451c;

    /* JADX INFO: renamed from: d */
    public final m13 f13452d;

    /* JADX INFO: renamed from: e */
    public final qh3 f13453e = new qh3(this);

    public ph3(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, m13 m13Var) {
        this.f13449a = byteArrayOutputStream;
        this.f13450b = map;
        this.f13451c = map2;
        this.f13452d = m13Var;
    }

    /* JADX INFO: renamed from: k */
    public static int m8900k(dy0 dy0Var) {
        mh3 mh3Var = (mh3) ((Annotation) dy0Var.f3960b.get(mh3.class));
        if (mh3Var != null) {
            return mh3Var.tag();
        }
        throw new xr0("Field has no @Protobuf config");
    }

    @Override // p000.n13
    /* JADX INFO: renamed from: a */
    public final n13 mo7612a(dy0 dy0Var, Object obj) {
        m8904i(dy0Var, obj, true);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m8901b(dy0 dy0Var, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return;
        }
        m8906l((m8900k(dy0Var) << 3) | 1);
        this.f13449a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    /* JADX INFO: renamed from: c */
    public final void m8902c(dy0 dy0Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        mh3 mh3Var = (mh3) ((Annotation) dy0Var.f3960b.get(mh3.class));
        if (mh3Var == null) {
            throw new xr0("Field has no @Protobuf config");
        }
        int iOrdinal = mh3Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            m8906l(mh3Var.tag() << 3);
            m8906l(i);
        } else if (iOrdinal == 1) {
            m8906l(mh3Var.tag() << 3);
            m8906l((i << 1) ^ (i >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            m8906l((mh3Var.tag() << 3) | 5);
            this.f13449a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // p000.n13
    /* JADX INFO: renamed from: d */
    public final n13 mo7613d(dy0 dy0Var, boolean z) {
        m8902c(dy0Var, z ? 1 : 0, true);
        return this;
    }

    @Override // p000.n13
    /* JADX INFO: renamed from: e */
    public final n13 mo7614e(dy0 dy0Var, int i) {
        m8902c(dy0Var, i, true);
        return this;
    }

    @Override // p000.n13
    /* JADX INFO: renamed from: f */
    public final n13 mo7615f(dy0 dy0Var, double d) throws IOException {
        m8901b(dy0Var, d, true);
        return this;
    }

    @Override // p000.n13
    /* JADX INFO: renamed from: g */
    public final n13 mo7616g(dy0 dy0Var, long j) throws IOException {
        m8903h(dy0Var, j, true);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final void m8903h(dy0 dy0Var, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        mh3 mh3Var = (mh3) ((Annotation) dy0Var.f3960b.get(mh3.class));
        if (mh3Var == null) {
            throw new xr0("Field has no @Protobuf config");
        }
        int iOrdinal = mh3Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            m8906l(mh3Var.tag() << 3);
            m8907m(j);
        } else if (iOrdinal == 1) {
            m8906l(mh3Var.tag() << 3);
            m8907m((j >> 63) ^ (j << 1));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            m8906l((mh3Var.tag() << 3) | 1);
            this.f13449a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m8904i(dy0 dy0Var, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            m8906l((m8900k(dy0Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f13445f);
            m8906l(bytes.length);
            this.f13449a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                m8904i(dy0Var, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m8905j(f13448i, dy0Var, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            m8901b(dy0Var, ((Double) obj).doubleValue(), z);
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z && fFloatValue == 0.0f) {
                return;
            }
            m8906l((m8900k(dy0Var) << 3) | 5);
            this.f13449a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            m8903h(dy0Var, ((Number) obj).longValue(), z);
            return;
        }
        if (obj instanceof Boolean) {
            m8902c(dy0Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            m8906l((m8900k(dy0Var) << 3) | 2);
            m8906l(bArr.length);
            this.f13449a.write(bArr);
            return;
        }
        m13 m13Var = (m13) this.f13450b.get(obj.getClass());
        if (m13Var != null) {
            m8905j(m13Var, dy0Var, obj, z);
            return;
        }
        qq4 qq4Var = (qq4) this.f13451c.get(obj.getClass());
        if (qq4Var != null) {
            qh3 qh3Var = this.f13453e;
            qh3Var.f14154a = false;
            qh3Var.f14156c = dy0Var;
            qh3Var.f14155b = z;
            qq4Var.mo368a(obj, qh3Var);
            return;
        }
        if (obj instanceof gh3) {
            m8902c(dy0Var, ((gh3) obj).getNumber(), true);
        } else if (obj instanceof Enum) {
            m8902c(dy0Var, ((Enum) obj).ordinal(), true);
        } else {
            m8905j(this.f13452d, dy0Var, obj, z);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m8905j(m13 m13Var, dy0 dy0Var, Object obj, boolean z) throws IOException {
        m62 m62Var = new m62();
        m62Var.f10372a = 0L;
        try {
            OutputStream outputStream = this.f13449a;
            this.f13449a = m62Var;
            try {
                m13Var.mo368a(obj, this);
                this.f13449a = outputStream;
                long j = m62Var.f10372a;
                m62Var.close();
                if (z && j == 0) {
                    return;
                }
                m8906l((m8900k(dy0Var) << 3) | 2);
                m8907m(j);
                m13Var.mo368a(obj, this);
            } catch (Throwable th) {
                this.f13449a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                m62Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m8906l(int i) throws IOException {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.f13449a;
            if (j == 0) {
                outputStream.write(i & 127);
                return;
            } else {
                outputStream.write((i & 127) | 128);
                i >>>= 7;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m8907m(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.f13449a;
            if (j2 == 0) {
                outputStream.write(((int) j) & 127);
                return;
            } else {
                outputStream.write((((int) j) & 127) | 128);
                j >>>= 7;
            }
        }
    }
}
