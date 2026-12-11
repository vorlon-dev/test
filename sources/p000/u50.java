package p000;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u50 extends AbstractC0004a2 {

    /* JADX INFO: renamed from: e */
    public static final sn5 f16771e = new sn5(10);

    /* JADX INFO: renamed from: f */
    public static final xp0 f16772f = new xp0(11);

    /* JADX INFO: renamed from: v */
    public static final jg1 f16773v = new jg1(11);

    /* JADX INFO: renamed from: w */
    public static final jc4 f16774w = new jc4(11);

    /* JADX INFO: renamed from: x */
    public static final sn5 f16775x = new sn5(11);

    /* JADX INFO: renamed from: a */
    public final ArrayDeque f16776a;

    /* JADX INFO: renamed from: b */
    public ArrayDeque f16777b;

    /* JADX INFO: renamed from: c */
    public int f16778c;

    /* JADX INFO: renamed from: d */
    public boolean f16779d;

    public u50() {
        new ArrayDeque(2);
        this.f16776a = new ArrayDeque();
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: L */
    public final void mo110L(ByteBuffer byteBuffer) {
        m10319Z(f16774w, byteBuffer.remaining(), byteBuffer, 0);
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: Q */
    public final void mo111Q(byte[] bArr, int i, int i2) {
        m10319Z(f16773v, i2, bArr, i);
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: S */
    public final int mo112S() {
        return m10319Z(f16771e, 1, null, 0);
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: T */
    public final int mo113T() {
        return this.f16778c;
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: U */
    public final void mo114U() {
        if (!this.f16779d) {
            throw new InvalidMarkException();
        }
        ArrayDeque arrayDeque = this.f16776a;
        AbstractC0004a2 abstractC0004a2 = (AbstractC0004a2) arrayDeque.peek();
        if (abstractC0004a2 != null) {
            int iMo113T = abstractC0004a2.mo113T();
            abstractC0004a2.mo114U();
            this.f16778c = (abstractC0004a2.mo113T() - iMo113T) + this.f16778c;
        }
        while (true) {
            AbstractC0004a2 abstractC0004a3 = (AbstractC0004a2) this.f16777b.pollLast();
            if (abstractC0004a3 == null) {
                return;
            }
            abstractC0004a3.mo114U();
            arrayDeque.addFirst(abstractC0004a3);
            this.f16778c = abstractC0004a3.mo113T() + this.f16778c;
        }
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: V */
    public final void mo115V(int i) {
        m10319Z(f16772f, i, null, 0);
    }

    /* JADX INFO: renamed from: W */
    public final void m10316W(AbstractC0004a2 abstractC0004a2) throws IOException {
        boolean z = this.f16779d;
        ArrayDeque arrayDeque = this.f16776a;
        boolean z2 = z && arrayDeque.isEmpty();
        if (abstractC0004a2 instanceof u50) {
            u50 u50Var = (u50) abstractC0004a2;
            ArrayDeque arrayDeque2 = u50Var.f16776a;
            while (!arrayDeque2.isEmpty()) {
                arrayDeque.add((AbstractC0004a2) arrayDeque2.remove());
            }
            this.f16778c += u50Var.f16778c;
            u50Var.f16778c = 0;
            u50Var.close();
        } else {
            arrayDeque.add(abstractC0004a2);
            this.f16778c = abstractC0004a2.mo113T() + this.f16778c;
        }
        if (z2) {
            ((AbstractC0004a2) arrayDeque.peek()).mo117i();
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m10317X() throws IOException {
        boolean z = this.f16779d;
        ArrayDeque arrayDeque = this.f16776a;
        if (!z) {
            ((AbstractC0004a2) arrayDeque.remove()).close();
            return;
        }
        this.f16777b.add((AbstractC0004a2) arrayDeque.remove());
        AbstractC0004a2 abstractC0004a2 = (AbstractC0004a2) arrayDeque.peek();
        if (abstractC0004a2 != null) {
            abstractC0004a2.mo117i();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final int m10318Y(t50 t50Var, int i, Object obj, int i2) throws IOException {
        m116b(i);
        ArrayDeque arrayDeque = this.f16776a;
        if (!arrayDeque.isEmpty() && ((AbstractC0004a2) arrayDeque.peek()).mo113T() == 0) {
            m10317X();
        }
        while (i > 0 && !arrayDeque.isEmpty()) {
            AbstractC0004a2 abstractC0004a2 = (AbstractC0004a2) arrayDeque.peek();
            int iMin = Math.min(i, abstractC0004a2.mo113T());
            i2 = t50Var.mo6384e(abstractC0004a2, iMin, obj, i2);
            i -= iMin;
            this.f16778c -= iMin;
            if (((AbstractC0004a2) arrayDeque.peek()).mo113T() == 0) {
                m10317X();
            }
        }
        if (i <= 0) {
            return i2;
        }
        C0522cg.m1948h("Failed executing read operation");
        return 0;
    }

    /* JADX INFO: renamed from: Z */
    public final int m10319Z(s50 s50Var, int i, Object obj, int i2) {
        try {
            return m10318Y(s50Var, i, obj, i2);
        } catch (IOException e) {
            C0522cg.m1948h(e);
            return 0;
        }
    }

    @Override // p000.AbstractC0004a2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        while (true) {
            ArrayDeque arrayDeque = this.f16776a;
            if (arrayDeque.isEmpty()) {
                break;
            } else {
                ((AbstractC0004a2) arrayDeque.remove()).close();
            }
        }
        if (this.f16777b != null) {
            while (!this.f16777b.isEmpty()) {
                ((AbstractC0004a2) this.f16777b.remove()).close();
            }
        }
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: i */
    public final void mo117i() throws IOException {
        ArrayDeque arrayDeque = this.f16777b;
        ArrayDeque arrayDeque2 = this.f16776a;
        if (arrayDeque == null) {
            this.f16777b = new ArrayDeque(Math.min(arrayDeque2.size(), 16));
        }
        while (!this.f16777b.isEmpty()) {
            ((AbstractC0004a2) this.f16777b.remove()).close();
        }
        this.f16779d = true;
        AbstractC0004a2 abstractC0004a2 = (AbstractC0004a2) arrayDeque2.peek();
        if (abstractC0004a2 != null) {
            abstractC0004a2.mo117i();
        }
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: o */
    public final boolean mo118o() {
        Iterator it = this.f16776a.iterator();
        while (it.hasNext()) {
            if (!((AbstractC0004a2) it.next()).mo118o()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [a2] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [a2] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [u50] */
    /* JADX WARN: Type inference failed for: r1v3, types: [u50] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractC0004a2 mo119p(int r8) throws java.io.IOException {
        /*
            r7 = this;
            if (r8 > 0) goto L5
            gl3 r7 = p000.hl3.f6697a
            return r7
        L5:
            r7.m116b(r8)
            int r0 = r7.f16778c
            int r0 = r0 - r8
            r7.f16778c = r0
            r0 = 0
            r1 = r0
        Lf:
            java.util.ArrayDeque r2 = r7.f16776a
            java.lang.Object r3 = r2.peek()
            a2 r3 = (p000.AbstractC0004a2) r3
            int r4 = r3.mo113T()
            if (r4 <= r8) goto L23
            a2 r8 = r3.mo119p(r8)
            r3 = 0
            goto L39
        L23:
            boolean r5 = r7.f16779d
            if (r5 == 0) goto L2f
            a2 r3 = r3.mo119p(r4)
            r7.m10317X()
            goto L35
        L2f:
            java.lang.Object r3 = r2.poll()
            a2 r3 = (p000.AbstractC0004a2) r3
        L35:
            int r8 = r8 - r4
            r6 = r3
            r3 = r8
            r8 = r6
        L39:
            if (r0 != 0) goto L3d
            r0 = r8
            goto L5a
        L3d:
            if (r1 != 0) goto L57
            u50 r1 = new u50
            r4 = 2
            if (r3 != 0) goto L45
            goto L50
        L45:
            int r2 = r2.size()
            int r2 = r2 + r4
            r4 = 16
            int r4 = java.lang.Math.min(r2, r4)
        L50:
            r1.<init>(r4)
            r1.m10316W(r0)
            r0 = r1
        L57:
            r1.m10316W(r8)
        L5a:
            if (r3 > 0) goto L5d
            return r0
        L5d:
            r8 = r3
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.u50.mo119p(int):a2");
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: z */
    public final void mo120z(OutputStream outputStream, int i) throws IOException {
        m10318Y(f16775x, i, outputStream, 0);
    }

    public u50(int i) {
        new ArrayDeque(2);
        this.f16776a = new ArrayDeque(i);
    }
}
