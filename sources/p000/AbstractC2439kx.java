package p000;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import kotlin.Unit;

/* JADX INFO: renamed from: kx */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2439kx {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9512a;

    /* JADX INFO: renamed from: b */
    public int f9513b;

    /* JADX INFO: renamed from: c */
    public Object f9514c;

    public AbstractC2439kx(kg6 kg6Var, int i) {
        this.f9512a = 2;
        if (kg6Var == null) {
            C0522cg.m1952l("format options cannot be null");
            throw null;
        }
        if (i < 0) {
            C0522cg.m1952l(vc4.m10663p(i, "invalid index: ", new StringBuilder(String.valueOf(i).length() + 15)));
            throw null;
        }
        this.f9513b = i;
        this.f9514c = kg6Var;
    }

    /* JADX INFO: renamed from: A */
    public char[] m6941A(int i) {
        char[] cArr;
        synchronized (this) {
            C2869ud c2869ud = (C2869ud) this.f9514c;
            cArr = null;
            char[] cArr2 = (char[]) (c2869ud.isEmpty() ? null : c2869ud.removeLast());
            if (cArr2 != null) {
                this.f9513b -= cArr2.length;
                cArr = cArr2;
            }
        }
        return cArr == null ? new char[i] : cArr;
    }

    /* JADX INFO: renamed from: B */
    public abstract int mo6942B();

    /* JADX INFO: renamed from: C */
    public ByteBuffer m6943C(int i, byte[] bArr) {
        int[] iArrMo6945E = mo6945E(i, st5.m9911d(bArr));
        int[] iArr = (int[]) iArrMo6945E.clone();
        st5.m9909b(iArr);
        for (int i2 = 0; i2 < iArrMo6945E.length; i2++) {
            iArrMo6945E[i2] = iArrMo6945E[i2] + iArr[i2];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrMo6945E, 0, 16);
        return byteBufferOrder;
    }

    /* JADX INFO: renamed from: D */
    public void m6944D(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        if (bArr.length != mo6942B()) {
            throw new GeneralSecurityException(n32.m7629e(mo6942B(), "The nonce length (in bytes) must be "));
        }
        int iRemaining = byteBuffer2.remaining();
        int i = iRemaining / 64;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            ByteBuffer byteBufferM6943C = m6943C(this.f9513b + i3, bArr);
            if (i3 == i) {
                vx5.m10784y(byteBuffer, byteBuffer2, byteBufferM6943C, iRemaining % 64);
            } else {
                vx5.m10784y(byteBuffer, byteBuffer2, byteBufferM6943C, 64);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public abstract int[] mo6945E(int i, int[] iArr);

    /* JADX INFO: renamed from: F */
    public abstract void mo6946F(br0 br0Var, Object obj);

    /* JADX INFO: renamed from: a */
    public abstract void mo6947a(int i);

    /* JADX INFO: renamed from: b */
    public abstract int mo6948b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo6949c();

    /* JADX INFO: renamed from: d */
    public abstract void mo6950d(int i);

    /* JADX INFO: renamed from: e */
    public abstract int mo6951e(int i);

    /* JADX INFO: renamed from: f */
    public abstract boolean mo6952f();

    /* JADX INFO: renamed from: g */
    public abstract C1454fu mo6953g();

    /* JADX INFO: renamed from: h */
    public abstract double mo6954h();

    /* JADX INFO: renamed from: i */
    public abstract int mo6955i();

    /* JADX INFO: renamed from: j */
    public abstract int mo6956j();

    /* JADX INFO: renamed from: k */
    public abstract long mo6957k();

    /* JADX INFO: renamed from: l */
    public abstract float mo6958l();

    /* JADX INFO: renamed from: m */
    public abstract int mo6959m();

    /* JADX INFO: renamed from: n */
    public abstract long mo6960n();

    /* JADX INFO: renamed from: o */
    public abstract int mo6961o();

    /* JADX INFO: renamed from: p */
    public abstract long mo6962p();

    /* JADX INFO: renamed from: q */
    public abstract int mo6963q();

    /* JADX INFO: renamed from: r */
    public abstract long mo6964r();

    /* JADX INFO: renamed from: s */
    public abstract String mo6965s();

    /* JADX INFO: renamed from: t */
    public abstract String mo6966t();

    public String toString() {
        switch (this.f9512a) {
            case 4:
                return String.format("%s(0x%04x)", (String) this.f9514c, Integer.valueOf(this.f9513b));
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public abstract int mo6967u();

    /* JADX INFO: renamed from: v */
    public abstract int mo6968v();

    /* JADX INFO: renamed from: w */
    public abstract long mo6969w();

    /* JADX INFO: renamed from: x */
    public void m6970x(char[] cArr) {
        cArr.getClass();
        synchronized (this) {
            try {
                int i = this.f9513b;
                if (cArr.length + i < AbstractC1527he.f6544a) {
                    this.f9513b = i + cArr.length;
                    ((C2869ud) this.f9514c).addLast(cArr);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public abstract boolean mo6971y(int i);

    /* JADX INFO: renamed from: z */
    public void m6972z() throws yz1 {
        boolean zMo6971y;
        do {
            int iMo6967u = mo6967u();
            if (iMo6967u == 0) {
                return;
            }
            int i = this.f9513b;
            if (i >= 100) {
                throw new yz1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f9513b = i + 1;
            zMo6971y = mo6971y(iMo6967u);
            this.f9513b--;
        } while (zMo6971y);
    }

    public AbstractC2439kx(String str, int i) {
        this.f9512a = 4;
        this.f9514c = str;
        this.f9513b = i;
    }

    public AbstractC2439kx(byte[] bArr, int i) throws InvalidKeyException {
        this.f9512a = 3;
        if (bArr.length == 32) {
            this.f9514c = st5.m9911d(bArr);
            this.f9513b = i;
            return;
        }
        throw new InvalidKeyException("The key length in bytes must be 32.");
    }

    public AbstractC2439kx(int i) {
        this.f9512a = i;
        switch (i) {
            case 1:
                break;
            default:
                this.f9514c = new C2869ud();
                break;
        }
    }
}
