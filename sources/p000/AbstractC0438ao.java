package p000;

import android.content.Context;
import android.view.MenuItem;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import javax.crypto.AEADBadTagException;

/* JADX INFO: renamed from: ao */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0438ao {

    /* JADX INFO: renamed from: a */
    public final Object f1022a;

    /* JADX INFO: renamed from: b */
    public Object f1023b;

    public AbstractC0438ao(byte[] bArr) throws GeneralSecurityException {
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        this.f1022a = mo1191d(1, bArr);
        this.f1023b = mo1191d(0, bArr);
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m1189g(ByteBuffer byteBuffer, byte[] bArr) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining % 16;
        int i2 = (i == 0 ? iRemaining : (iRemaining + 16) - i) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i2 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i2);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    /* JADX INFO: renamed from: c */
    public MenuItem m1190c(MenuItem menuItem) {
        if (!(menuItem instanceof ga4)) {
            return menuItem;
        }
        ga4 ga4Var = (ga4) menuItem;
        if (((w24) this.f1023b) == null) {
            this.f1023b = new w24(0);
        }
        MenuItem menuItem2 = (MenuItem) ((w24) this.f1023b).get(ga4Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        vj2 vj2Var = new vj2((Context) this.f1022a, ga4Var);
        ((w24) this.f1023b).put(ga4Var, vj2Var);
        return vj2Var;
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC2439kx mo1191d(int i, byte[] bArr);

    /* JADX INFO: renamed from: e */
    public String m1192e(String str, String str2) {
        return ((String) this.f1022a) + str + "?key=" + str2;
    }

    /* JADX INFO: renamed from: f */
    public void m1193f(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            C0522cg.m1952l("Given ByteBuffer output is too small");
            return;
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f1022a;
        abstractC2439kx.getClass();
        if (byteBuffer.remaining() < bArr2.length) {
            C0522cg.m1952l("Given ByteBuffer output is too small");
            return;
        }
        abstractC2439kx.m6944D(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
        int iPosition2 = byteBuffer.position();
        byteBuffer.position(iPosition);
        byteBuffer.limit(iPosition2);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        ByteBuffer byteBufferM6943C = ((AbstractC2439kx) this.f1023b).m6943C(0, bArr);
        byte[] bArr4 = new byte[32];
        byteBufferM6943C.get(bArr4);
        byte[] bArrM11686S = ym4.m11686S(bArr4, m1189g(byteBuffer, bArr3));
        byteBuffer.limit(iLimit);
        byteBuffer.position(iPosition2);
        byteBuffer.put(bArrM11686S);
    }

    /* JADX INFO: renamed from: h */
    public byte[] m1194h(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < 16) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        int iPosition = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            ((AbstractC2439kx) this.f1023b).m6943C(0, bArr).get(bArr4);
            if (!MessageDigest.isEqual(ym4.m11686S(bArr4, m1189g(byteBuffer, bArr2)), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(iPosition);
            AbstractC2439kx abstractC2439kx = (AbstractC2439kx) this.f1022a;
            abstractC2439kx.getClass();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            abstractC2439kx.m6944D(bArr, byteBufferAllocate, byteBuffer);
            return byteBufferAllocate.array();
        } catch (GeneralSecurityException e) {
            throw new AEADBadTagException(e.toString());
        }
    }

    public AbstractC0438ao(w92 w92Var, String str) {
        this.f1022a = str;
        this.f1023b = w92Var;
    }

    public AbstractC0438ao(Context context) {
        this.f1022a = context;
    }
}
