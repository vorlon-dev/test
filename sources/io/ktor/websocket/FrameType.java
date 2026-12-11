package io.ktor.websocket;

import p000.AbstractC1340e1;
import p000.AbstractC2606oe;
import p000.C0455b1;
import p000.gs0;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public enum FrameType {
    TEXT(false, 1),
    BINARY(false, 2),
    CLOSE(true, 8),
    PING(true, 9),
    PONG(true, 10);

    private static final FrameType[] byOpcodeArray;
    private static final int maxOpcode;
    private final boolean controlFrame;
    private final int opcode;
    private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());
    public static final Companion Companion = new Companion(null);

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object next;
        int i = 0;
        AbstractC1340e1 abstractC1340e1 = (AbstractC1340e1) getEntries();
        abstractC1340e1.getClass();
        C0455b1 c0455b1 = new C0455b1(abstractC1340e1, i);
        if (c0455b1.hasNext()) {
            next = c0455b1.next();
            if (c0455b1.hasNext()) {
                int i2 = ((FrameType) next).opcode;
                do {
                    Object next2 = c0455b1.next();
                    int i3 = ((FrameType) next2).opcode;
                    if (i2 < i3) {
                        next = next2;
                        i2 = i3;
                    }
                } while (c0455b1.hasNext());
            }
        } else {
            next = null;
        }
        next.getClass();
        int i4 = ((FrameType) next).opcode;
        maxOpcode = i4;
        int i5 = i4 + 1;
        FrameType[] frameTypeArr = new FrameType[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            AbstractC1340e1 abstractC1340e2 = (AbstractC1340e1) getEntries();
            abstractC1340e2.getClass();
            C0455b1 c0455b2 = new C0455b1(abstractC1340e2, i);
            Object obj = null;
            boolean z = false;
            while (true) {
                if (!c0455b2.hasNext()) {
                    if (z) {
                        break;
                    }
                } else {
                    Object next3 = c0455b2.next();
                    if (((FrameType) next3).opcode == i6) {
                        if (!z) {
                            z = true;
                            obj = next3;
                        }
                    }
                }
                obj = null;
                break;
            }
            frameTypeArr[i6] = obj;
        }
        byOpcodeArray = frameTypeArr;
    }

    FrameType(boolean z, int i) {
        this.controlFrame = z;
        this.opcode = i;
    }

    public static gs0 getEntries() {
        return $ENTRIES;
    }

    public final boolean getControlFrame() {
        return this.controlFrame;
    }

    public final int getOpcode() {
        return this.opcode;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final FrameType get(int i) {
            if (i < 0 || i > FrameType.maxOpcode) {
                return null;
            }
            return FrameType.byOpcodeArray[i];
        }

        private Companion() {
        }
    }
}
