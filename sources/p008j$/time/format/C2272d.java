package p008j$.time.format;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: j$.time.format.d */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2272d implements InterfaceC2273e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2273e[] f7905a;

    /* JADX INFO: renamed from: b */
    public final boolean f7906b;

    /* JADX WARN: Illegal instructions before constructor call */
    public C2272d(List list, boolean z) {
        ArrayList arrayList = (ArrayList) list;
        this((InterfaceC2273e[]) arrayList.toArray(new InterfaceC2273e[arrayList.size()]), z);
    }

    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: F */
    public final int mo6074F(C2284p c2284p, CharSequence charSequence, int i) {
        boolean z = this.f7906b;
        InterfaceC2273e[] interfaceC2273eArr = this.f7905a;
        int i2 = 0;
        if (!z) {
            int length = interfaceC2273eArr.length;
            while (i2 < length) {
                i = interfaceC2273eArr[i2].mo6074F(c2284p, charSequence, i);
                if (i < 0) {
                    return i;
                }
                i2++;
            }
            return i;
        }
        ArrayList arrayList = c2284p.f7943d;
        C2289u c2289uM6104c = c2284p.m6104c();
        c2289uM6104c.getClass();
        C2289u c2289u = new C2289u();
        ((HashMap) c2289u.f7952a).putAll(c2289uM6104c.f7952a);
        c2289u.f7953b = c2289uM6104c.f7953b;
        c2289u.f7954c = c2289uM6104c.f7954c;
        c2289u.f7955d = c2289uM6104c.f7955d;
        arrayList.add(c2289u);
        int length2 = interfaceC2273eArr.length;
        int iMo6074F = i;
        while (i2 < length2) {
            iMo6074F = interfaceC2273eArr[i2].mo6074F(c2284p, charSequence, iMo6074F);
            if (iMo6074F < 0) {
                ArrayList arrayList2 = c2284p.f7943d;
                arrayList2.remove(arrayList2.size() - 1);
                return i;
            }
            i2++;
        }
        ArrayList arrayList3 = c2284p.f7943d;
        arrayList3.remove(arrayList3.size() - 2);
        return iMo6074F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r2 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        r7.f7950c--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (r2 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002f, code lost:
    
        return true;
     */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:576)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:602)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo6075s(p008j$.time.format.C2286r r7, java.lang.StringBuilder r8) {
        /*
            r6 = this;
            int r0 = r8.length()
            r1 = 1
            boolean r2 = r6.f7906b
            if (r2 == 0) goto Le
            int r3 = r7.f7950c
            int r3 = r3 + r1
            r7.f7950c = r3
        Le:
            j$.time.format.e[] r6 = r6.f7905a     // Catch: java.lang.Throwable -> L27
            int r3 = r6.length     // Catch: java.lang.Throwable -> L27
            r4 = 0
        L12:
            if (r4 >= r3) goto L2c
            r5 = r6[r4]     // Catch: java.lang.Throwable -> L27
            boolean r5 = r5.mo6075s(r7, r8)     // Catch: java.lang.Throwable -> L27
            if (r5 != 0) goto L29
            r8.setLength(r0)     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L2f
        L21:
            int r6 = r7.f7950c
            int r6 = r6 - r1
            r7.f7950c = r6
            return r1
        L27:
            r6 = move-exception
            goto L30
        L29:
            int r4 = r4 + 1
            goto L12
        L2c:
            if (r2 == 0) goto L2f
            goto L21
        L2f:
            return r1
        L30:
            if (r2 == 0) goto L37
            int r8 = r7.f7950c
            int r8 = r8 - r1
            r7.f7950c = r8
        L37:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p008j$.time.format.C2272d.mo6075s(j$.time.format.r, java.lang.StringBuilder):boolean");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        InterfaceC2273e[] interfaceC2273eArr = this.f7905a;
        if (interfaceC2273eArr != null) {
            boolean z = this.f7906b;
            sb.append(z ? "[" : "(");
            for (InterfaceC2273e interfaceC2273e : interfaceC2273eArr) {
                sb.append(interfaceC2273e);
            }
            sb.append(z ? "]" : ")");
        }
        return sb.toString();
    }

    public C2272d(InterfaceC2273e[] interfaceC2273eArr, boolean z) {
        this.f7905a = interfaceC2273eArr;
        this.f7906b = z;
    }
}
