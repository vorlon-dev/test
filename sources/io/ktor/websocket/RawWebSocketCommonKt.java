package io.ktor.websocket;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.InternalAPI;
import io.ktor.utils.p007io.core.ByteReadPacketKt;
import io.ktor.utils.p007io.core.MemoryKt;
import io.ktor.websocket.RawWebSocketCommonKt;
import java.io.EOFException;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2757rs;
import p000.g36;
import p000.i44;
import p000.kh0;
import p000.n32;
import p000.n91;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RawWebSocketCommonKt {

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketCommonKt$readFrame$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.RawWebSocketCommonKt", m6770f = "RawWebSocketCommon.kt", m6771l = {226, 227, 246, 247, 255, 263}, m6772m = "readFrame")
    public static final class C21131 extends z80 {
        byte B$0;
        byte B$1;
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21131(Continuation<? super C21131> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RawWebSocketCommonKt.readFrame(null, 0L, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketCommonKt$writeFrame$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.RawWebSocketCommonKt", m6770f = "RawWebSocketCommon.kt", m6771l = {183, 193, 196, 197, 205, 211}, m6772m = "writeFrame")
    public static final class C21141 extends z80 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C21141(Continuation<? super C21141> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RawWebSocketCommonKt.writeFrame(null, null, false, this);
        }
    }

    private static final i44 mask(final i44 i44Var, final int i) {
        return (i44) MemoryKt.withMemory(4, new n91() { // from class: xk3
            @Override // p000.n91
            public final Object invoke(Object obj) {
                return RawWebSocketCommonKt.mask$lambda$2(i, i44Var, (byte[]) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i44 mask$lambda$2(int i, i44 i44Var, byte[] bArr) {
        bArr.getClass();
        MemoryKt.storeIntAt(bArr, 0, i);
        C2757rs c2757rs = new C2757rs();
        int remaining = (int) ByteReadPacketKt.getRemaining(i44Var);
        for (int i2 = 0; i2 < remaining; i2++) {
            c2757rs.mo7526F((byte) (i44Var.readByte() ^ bArr[i2 % 4]));
        }
        return c2757rs;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:103:0x0201  */
    /* JADX WARN: Code duplicated, block: B:104:0x0204  */
    /* JADX WARN: Code duplicated, block: B:107:0x020e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0211  */
    /* JADX WARN: Code duplicated, block: B:111:0x0217  */
    /* JADX WARN: Code duplicated, block: B:112:0x021a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0220  */
    /* JADX WARN: Code duplicated, block: B:116:0x0223  */
    /* JADX WARN: Code duplicated, block: B:121:0x0230  */
    /* JADX WARN: Code duplicated, block: B:123:0x0234  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x0111  */
    /* JADX WARN: Code duplicated, block: B:46:0x0113  */
    /* JADX WARN: Code duplicated, block: B:49:0x011a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x012b  */
    /* JADX WARN: Code duplicated, block: B:57:0x012f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0137  */
    /* JADX WARN: Code duplicated, block: B:62:0x014e  */
    /* JADX WARN: Code duplicated, block: B:65:0x015f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0176  */
    /* JADX WARN: Code duplicated, block: B:72:0x018d  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:87:0x01cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d6  */
    @InternalAPI
    public static final Object readFrame(ByteReadChannel byteReadChannel, long j, int i, Continuation<? super Frame> continuation) throws FrameTooBigException, ProtocolViolationException, EOFException {
        C21131 c21131;
        long j2;
        int i2;
        Object obj;
        byte bByteValue;
        Object obj2;
        int i3;
        long j3;
        byte b;
        ByteReadChannel byteReadChannel2;
        byte bByteValue2;
        int i4;
        int i5;
        FrameType frameType;
        int i6;
        int i7;
        Object obj3;
        byte b2;
        int i8;
        FrameType frameType2;
        Object obj4;
        long jShortValue;
        ByteReadChannel byteReadChannel3;
        FrameType frameType3;
        byte b3;
        long j4;
        long j5;
        boolean z;
        int i9;
        Object obj5;
        int i10;
        int i11;
        FrameType frameType4;
        i44 i44VarMask;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ByteReadChannel byteReadChannel4 = byteReadChannel;
        if (continuation instanceof C21131) {
            c21131 = (C21131) continuation;
            int i12 = c21131.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c21131.label = i12 - Integer.MIN_VALUE;
            } else {
                c21131 = new C21131(continuation);
            }
        } else {
            c21131 = new C21131(continuation);
        }
        Object obj6 = c21131.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        switch (c21131.label) {
            case 0:
                AbstractC2425a.m6890b(obj6);
                c21131.L$0 = byteReadChannel4;
                j2 = j;
                c21131.J$0 = j2;
                i2 = i;
                c21131.I$0 = i2;
                c21131.label = 1;
                obj = ByteReadChannelOperationsKt.readByte(byteReadChannel4, c21131);
                if (obj != coroutine_suspended) {
                    bByteValue = ((Number) obj).byteValue();
                    c21131.L$0 = byteReadChannel4;
                    c21131.J$0 = j2;
                    c21131.I$0 = i2;
                    c21131.B$0 = bByteValue;
                    c21131.label = 2;
                    obj2 = ByteReadChannelOperationsKt.readByte(byteReadChannel4, c21131);
                    if (obj2 != coroutine_suspended) {
                        i3 = i2;
                        obj6 = obj2;
                        j3 = j2;
                        b = bByteValue;
                        byteReadChannel2 = byteReadChannel4;
                        bByteValue2 = ((Number) obj6).byteValue();
                        i4 = b & 15;
                        if (i4 != 0 && i3 == 0) {
                            throw new ProtocolViolationException("Can't continue finished frames");
                        }
                        if (i4 == 0) {
                            i5 = i3;
                        } else {
                            i5 = i4;
                        }
                        frameType = FrameType.Companion.get(i5);
                        if (frameType == null) {
                            throw new ProtocolViolationException(n32.m7629e(i5, "Unsupported opcode: "));
                        }
                        if (i4 == 0 && i3 != 0 && !frameType.getControlFrame()) {
                            throw new ProtocolViolationException("Can't start new data frame before finishing previous one");
                        }
                        if ((b & 128) != 0) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        if (!frameType.getControlFrame() && i6 == 0) {
                            throw new ProtocolViolationException("control frames can't be fragmented");
                        }
                        i7 = bByteValue2 & 127;
                        if (i7 == 126) {
                            c21131.L$0 = byteReadChannel2;
                            c21131.L$1 = frameType;
                            c21131.J$0 = j3;
                            c21131.B$0 = b;
                            c21131.B$1 = bByteValue2;
                            c21131.I$0 = i6;
                            c21131.label = 3;
                            obj3 = ByteReadChannelOperationsKt.readShort(byteReadChannel2, c21131);
                            if (obj3 != coroutine_suspended) {
                                b2 = bByteValue2;
                                i8 = i6;
                                obj6 = obj3;
                                frameType2 = frameType;
                                jShortValue = ((long) ((Number) obj6).shortValue()) & 65535;
                                i6 = i8;
                                bByteValue2 = b2;
                                b3 = b;
                                byteReadChannel3 = byteReadChannel2;
                                frameType3 = frameType2;
                                j4 = j3;
                                j5 = jShortValue;
                                if (!frameType3.getControlFrame()) {
                                }
                                if ((bByteValue2 & 128) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    if (z) {
                                        C0522cg.m1945e();
                                        return null;
                                    }
                                    i9 = -1;
                                    if (j5 <= 2147483647L) {
                                    }
                                    throw new FrameTooBigException(j5);
                                }
                                c21131.L$0 = byteReadChannel3;
                                c21131.L$1 = frameType3;
                                c21131.J$0 = j4;
                                c21131.B$0 = b3;
                                c21131.I$0 = i6;
                                c21131.J$1 = j5;
                                c21131.label = 5;
                                obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, c21131);
                                if (obj5 != coroutine_suspended) {
                                    int i13 = i6;
                                    obj6 = obj5;
                                    i10 = i13;
                                    int iIntValue = ((Number) obj6).intValue();
                                    i6 = i10;
                                    i9 = iIntValue;
                                    if (j5 <= 2147483647L) {
                                    }
                                    throw new FrameTooBigException(j5);
                                }
                            }
                        } else if (i7 != 127) {
                            jShortValue = i7;
                            byteReadChannel3 = byteReadChannel2;
                            frameType3 = frameType;
                            b3 = b;
                            j4 = j3;
                            j5 = jShortValue;
                            if (!frameType3.getControlFrame() && j5 > 125) {
                                throw new ProtocolViolationException("control frames can't be larger than 125 bytes");
                            }
                            if ((bByteValue2 & 128) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                if (z) {
                                    C0522cg.m1945e();
                                    return null;
                                }
                                i9 = -1;
                                if (j5 <= 2147483647L) {
                                }
                                throw new FrameTooBigException(j5);
                            }
                            c21131.L$0 = byteReadChannel3;
                            c21131.L$1 = frameType3;
                            c21131.J$0 = j4;
                            c21131.B$0 = b3;
                            c21131.I$0 = i6;
                            c21131.J$1 = j5;
                            c21131.label = 5;
                            obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, c21131);
                            if (obj5 != coroutine_suspended) {
                                int i14 = i6;
                                obj6 = obj5;
                                i10 = i14;
                                int iIntValue2 = ((Number) obj6).intValue();
                                i6 = i10;
                                i9 = iIntValue2;
                                if (j5 <= 2147483647L || j5 > j4) {
                                    throw new FrameTooBigException(j5);
                                }
                                c21131.L$0 = frameType3;
                                c21131.L$1 = null;
                                c21131.B$0 = b3;
                                c21131.I$0 = i6;
                                c21131.I$1 = i9;
                                c21131.label = 6;
                                Object packet = ByteReadChannelOperationsKt.readPacket(byteReadChannel3, (int) j5, c21131);
                                if (packet != coroutine_suspended) {
                                    i11 = i6;
                                    obj6 = packet;
                                    frameType4 = frameType3;
                                    i44VarMask = (i44) obj6;
                                    if (i9 != -1) {
                                        i44VarMask = mask(i44VarMask, i9);
                                    }
                                    Frame.Companion companion = Frame.Companion;
                                    if (i11 != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    byte[] bArrM4028n = g36.m4028n(i44VarMask);
                                    if ((b3 & 64) != 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if ((b3 & 32) != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if ((b3 & 16) != 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    return companion.byType(z2, frameType4, bArrM4028n, z3, z4, z5);
                                }
                            }
                        } else {
                            c21131.L$0 = byteReadChannel2;
                            c21131.L$1 = frameType;
                            c21131.J$0 = j3;
                            c21131.B$0 = b;
                            c21131.B$1 = bByteValue2;
                            c21131.I$0 = i6;
                            c21131.label = 4;
                            obj4 = ByteReadChannelOperationsKt.readLong(byteReadChannel2, c21131);
                            if (obj4 != coroutine_suspended) {
                                b2 = bByteValue2;
                                i8 = i6;
                                obj6 = obj4;
                                frameType2 = frameType;
                                jShortValue = ((Number) obj6).longValue();
                                i6 = i8;
                                bByteValue2 = b2;
                                b3 = b;
                                byteReadChannel3 = byteReadChannel2;
                                frameType3 = frameType2;
                                j4 = j3;
                                j5 = jShortValue;
                                if (!frameType3.getControlFrame()) {
                                }
                                if ((bByteValue2 & 128) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    if (z) {
                                        C0522cg.m1945e();
                                        return null;
                                    }
                                    i9 = -1;
                                    if (j5 <= 2147483647L) {
                                    }
                                    throw new FrameTooBigException(j5);
                                }
                                c21131.L$0 = byteReadChannel3;
                                c21131.L$1 = frameType3;
                                c21131.J$0 = j4;
                                c21131.B$0 = b3;
                                c21131.I$0 = i6;
                                c21131.J$1 = j5;
                                c21131.label = 5;
                                obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, c21131);
                                if (obj5 != coroutine_suspended) {
                                    int i15 = i6;
                                    obj6 = obj5;
                                    i10 = i15;
                                    int iIntValue3 = ((Number) obj6).intValue();
                                    i6 = i10;
                                    i9 = iIntValue3;
                                    if (j5 <= 2147483647L) {
                                    }
                                    throw new FrameTooBigException(j5);
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                int i16 = c21131.I$0;
                j2 = c21131.J$0;
                ByteReadChannel byteReadChannel5 = (ByteReadChannel) c21131.L$0;
                AbstractC2425a.m6890b(obj6);
                i2 = i16;
                byteReadChannel4 = byteReadChannel5;
                obj = obj6;
                bByteValue = ((Number) obj).byteValue();
                c21131.L$0 = byteReadChannel4;
                c21131.J$0 = j2;
                c21131.I$0 = i2;
                c21131.B$0 = bByteValue;
                c21131.label = 2;
                obj2 = ByteReadChannelOperationsKt.readByte(byteReadChannel4, c21131);
                if (obj2 != coroutine_suspended) {
                    i3 = i2;
                    obj6 = obj2;
                    j3 = j2;
                    b = bByteValue;
                    byteReadChannel2 = byteReadChannel4;
                    bByteValue2 = ((Number) obj6).byteValue();
                    i4 = b & 15;
                    if (i4 != 0) {
                    }
                    if (i4 == 0) {
                        i5 = i3;
                    } else {
                        i5 = i4;
                    }
                    frameType = FrameType.Companion.get(i5);
                    if (frameType == null) {
                        throw new ProtocolViolationException(n32.m7629e(i5, "Unsupported opcode: "));
                    }
                    if (i4 == 0) {
                    }
                    if ((b & 128) != 0) {
                        i6 = 1;
                    } else {
                        i6 = 0;
                    }
                    if (!frameType.getControlFrame()) {
                    }
                    i7 = bByteValue2 & 127;
                    if (i7 == 126) {
                        c21131.L$0 = byteReadChannel2;
                        c21131.L$1 = frameType;
                        c21131.J$0 = j3;
                        c21131.B$0 = b;
                        c21131.B$1 = bByteValue2;
                        c21131.I$0 = i6;
                        c21131.label = 3;
                        obj3 = ByteReadChannelOperationsKt.readShort(byteReadChannel2, c21131);
                        if (obj3 != coroutine_suspended) {
                            b2 = bByteValue2;
                            i8 = i6;
                            obj6 = obj3;
                            frameType2 = frameType;
                            jShortValue = ((long) ((Number) obj6).shortValue()) & 65535;
                            i6 = i8;
                            bByteValue2 = b2;
                            b3 = b;
                            byteReadChannel3 = byteReadChannel2;
                            frameType3 = frameType2;
                            j4 = j3;
                            j5 = jShortValue;
                            if (!frameType3.getControlFrame()) {
                            }
                            if ((bByteValue2 & 128) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                if (z) {
                                    C0522cg.m1945e();
                                    return null;
                                }
                                i9 = -1;
                                if (j5 <= 2147483647L) {
                                    break;
                                }
                                throw new FrameTooBigException(j5);
                            }
                            c21131.L$0 = byteReadChannel3;
                            c21131.L$1 = frameType3;
                            c21131.J$0 = j4;
                            c21131.B$0 = b3;
                            c21131.I$0 = i6;
                            c21131.J$1 = j5;
                            c21131.label = 5;
                            obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, c21131);
                            if (obj5 != coroutine_suspended) {
                                int i17 = i6;
                                obj6 = obj5;
                                i10 = i17;
                                int iIntValue4 = ((Number) obj6).intValue();
                                i6 = i10;
                                i9 = iIntValue4;
                                if (j5 <= 2147483647L) {
                                    break;
                                }
                                throw new FrameTooBigException(j5);
                            }
                        }
                    } else if (i7 != 127) {
                        jShortValue = i7;
                        byteReadChannel3 = byteReadChannel2;
                        frameType3 = frameType;
                        b3 = b;
                        j4 = j3;
                        j5 = jShortValue;
                        if (!frameType3.getControlFrame()) {
                        }
                        if ((bByteValue2 & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            if (z) {
                                C0522cg.m1945e();
                                return null;
                            }
                            i9 = -1;
                            if (j5 <= 2147483647L) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                        c21131.L$0 = byteReadChannel3;
                        c21131.L$1 = frameType3;
                        c21131.J$0 = j4;
                        c21131.B$0 = b3;
                        c21131.I$0 = i6;
                        c21131.J$1 = j5;
                        c21131.label = 5;
                        obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, c21131);
                        if (obj5 != coroutine_suspended) {
                            int i18 = i6;
                            obj6 = obj5;
                            i10 = i18;
                            int iIntValue5 = ((Number) obj6).intValue();
                            i6 = i10;
                            i9 = iIntValue5;
                            if (j5 <= 2147483647L) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                    } else {
                        c21131.L$0 = byteReadChannel2;
                        c21131.L$1 = frameType;
                        c21131.J$0 = j3;
                        c21131.B$0 = b;
                        c21131.B$1 = bByteValue2;
                        c21131.I$0 = i6;
                        c21131.label = 4;
                        obj4 = ByteReadChannelOperationsKt.readLong(byteReadChannel2, c21131);
                        if (obj4 != coroutine_suspended) {
                            b2 = bByteValue2;
                            i8 = i6;
                            obj6 = obj4;
                            frameType2 = frameType;
                            jShortValue = ((Number) obj6).longValue();
                            i6 = i8;
                            bByteValue2 = b2;
                            b3 = b;
                            byteReadChannel3 = byteReadChannel2;
                            frameType3 = frameType2;
                            j4 = j3;
                            j5 = jShortValue;
                            if (!frameType3.getControlFrame()) {
                            }
                            if ((bByteValue2 & 128) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                if (z) {
                                    C0522cg.m1945e();
                                    return null;
                                }
                                i9 = -1;
                                if (j5 <= 2147483647L) {
                                    break;
                                }
                                throw new FrameTooBigException(j5);
                            }
                            c21131.L$0 = byteReadChannel3;
                            c21131.L$1 = frameType3;
                            c21131.J$0 = j4;
                            c21131.B$0 = b3;
                            c21131.I$0 = i6;
                            c21131.J$1 = j5;
                            c21131.label = 5;
                            obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, c21131);
                            if (obj5 != coroutine_suspended) {
                                int i19 = i6;
                                obj6 = obj5;
                                i10 = i19;
                                int iIntValue6 = ((Number) obj6).intValue();
                                i6 = i10;
                                i9 = iIntValue6;
                                if (j5 <= 2147483647L) {
                                    break;
                                }
                                throw new FrameTooBigException(j5);
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 2:
                byte b4 = c21131.B$0;
                i3 = c21131.I$0;
                long j6 = c21131.J$0;
                ByteReadChannel byteReadChannel6 = (ByteReadChannel) c21131.L$0;
                AbstractC2425a.m6890b(obj6);
                byteReadChannel2 = byteReadChannel6;
                j3 = j6;
                b = b4;
                bByteValue2 = ((Number) obj6).byteValue();
                i4 = b & 15;
                if (i4 != 0) {
                }
                if (i4 == 0) {
                    i5 = i3;
                } else {
                    i5 = i4;
                }
                frameType = FrameType.Companion.get(i5);
                if (frameType == null) {
                    throw new ProtocolViolationException(n32.m7629e(i5, "Unsupported opcode: "));
                }
                if (i4 == 0) {
                }
                if ((b & 128) != 0) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                if (!frameType.getControlFrame()) {
                }
                i7 = bByteValue2 & 127;
                if (i7 == 126) {
                    c21131.L$0 = byteReadChannel2;
                    c21131.L$1 = frameType;
                    c21131.J$0 = j3;
                    c21131.B$0 = b;
                    c21131.B$1 = bByteValue2;
                    c21131.I$0 = i6;
                    c21131.label = 3;
                    obj3 = ByteReadChannelOperationsKt.readShort(byteReadChannel2, c21131);
                    if (obj3 != coroutine_suspended) {
                        b2 = bByteValue2;
                        i8 = i6;
                        obj6 = obj3;
                        frameType2 = frameType;
                        jShortValue = ((long) ((Number) obj6).shortValue()) & 65535;
                        i6 = i8;
                        bByteValue2 = b2;
                        b3 = b;
                        byteReadChannel3 = byteReadChannel2;
                        frameType3 = frameType2;
                        j4 = j3;
                        j5 = jShortValue;
                        if (!frameType3.getControlFrame()) {
                        }
                        if ((bByteValue2 & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            if (z) {
                                C0522cg.m1945e();
                                return null;
                            }
                            i9 = -1;
                            if (j5 <= 2147483647L) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                        c21131.L$0 = byteReadChannel3;
                        c21131.L$1 = frameType3;
                        c21131.J$0 = j4;
                        c21131.B$0 = b3;
                        c21131.I$0 = i6;
                        c21131.J$1 = j5;
                        c21131.label = 5;
                        obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, c21131);
                        if (obj5 != coroutine_suspended) {
                            int i110 = i6;
                            obj6 = obj5;
                            i10 = i110;
                            int iIntValue7 = ((Number) obj6).intValue();
                            i6 = i10;
                            i9 = iIntValue7;
                            if (j5 <= 2147483647L) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                    }
                    break;
                } else if (i7 != 127) {
                    jShortValue = i7;
                    byteReadChannel3 = byteReadChannel2;
                    frameType3 = frameType;
                    b3 = b;
                    j4 = j3;
                    j5 = jShortValue;
                    if (!frameType3.getControlFrame()) {
                    }
                    if ((bByteValue2 & 128) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        if (z) {
                            C0522cg.m1945e();
                            return null;
                        }
                        i9 = -1;
                        if (j5 <= 2147483647L) {
                            break;
                        }
                        throw new FrameTooBigException(j5);
                    }
                    c21131.L$0 = byteReadChannel3;
                    c21131.L$1 = frameType3;
                    c21131.J$0 = j4;
                    c21131.B$0 = b3;
                    c21131.I$0 = i6;
                    c21131.J$1 = j5;
                    c21131.label = 5;
                    obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, c21131);
                    if (obj5 != coroutine_suspended) {
                        int i111 = i6;
                        obj6 = obj5;
                        i10 = i111;
                        int iIntValue8 = ((Number) obj6).intValue();
                        i6 = i10;
                        i9 = iIntValue8;
                        if (j5 <= 2147483647L) {
                            break;
                        }
                        throw new FrameTooBigException(j5);
                    }
                } else {
                    c21131.L$0 = byteReadChannel2;
                    c21131.L$1 = frameType;
                    c21131.J$0 = j3;
                    c21131.B$0 = b;
                    c21131.B$1 = bByteValue2;
                    c21131.I$0 = i6;
                    c21131.label = 4;
                    obj4 = ByteReadChannelOperationsKt.readLong(byteReadChannel2, c21131);
                    if (obj4 != coroutine_suspended) {
                        b2 = bByteValue2;
                        i8 = i6;
                        obj6 = obj4;
                        frameType2 = frameType;
                        jShortValue = ((Number) obj6).longValue();
                        i6 = i8;
                        bByteValue2 = b2;
                        b3 = b;
                        byteReadChannel3 = byteReadChannel2;
                        frameType3 = frameType2;
                        j4 = j3;
                        j5 = jShortValue;
                        if (!frameType3.getControlFrame()) {
                        }
                        if ((bByteValue2 & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            if (z) {
                                C0522cg.m1945e();
                                return null;
                            }
                            i9 = -1;
                            if (j5 <= 2147483647L) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                        c21131.L$0 = byteReadChannel3;
                        c21131.L$1 = frameType3;
                        c21131.J$0 = j4;
                        c21131.B$0 = b3;
                        c21131.I$0 = i6;
                        c21131.J$1 = j5;
                        c21131.label = 5;
                        obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, c21131);
                        if (obj5 != coroutine_suspended) {
                            int i112 = i6;
                            obj6 = obj5;
                            i10 = i112;
                            int iIntValue9 = ((Number) obj6).intValue();
                            i6 = i10;
                            i9 = iIntValue9;
                            if (j5 <= 2147483647L) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                    }
                }
                return coroutine_suspended;
            case 3:
                i8 = c21131.I$0;
                b2 = c21131.B$1;
                b = c21131.B$0;
                j3 = c21131.J$0;
                frameType2 = (FrameType) c21131.L$1;
                byteReadChannel2 = (ByteReadChannel) c21131.L$0;
                AbstractC2425a.m6890b(obj6);
                jShortValue = ((long) ((Number) obj6).shortValue()) & 65535;
                i6 = i8;
                bByteValue2 = b2;
                b3 = b;
                byteReadChannel3 = byteReadChannel2;
                frameType3 = frameType2;
                j4 = j3;
                j5 = jShortValue;
                if (!frameType3.getControlFrame()) {
                    break;
                }
                if ((bByteValue2 & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (z) {
                        C0522cg.m1945e();
                        return null;
                    }
                    i9 = -1;
                    if (j5 <= 2147483647L) {
                        break;
                    }
                    throw new FrameTooBigException(j5);
                }
                c21131.L$0 = byteReadChannel3;
                c21131.L$1 = frameType3;
                c21131.J$0 = j4;
                c21131.B$0 = b3;
                c21131.I$0 = i6;
                c21131.J$1 = j5;
                c21131.label = 5;
                obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, c21131);
                if (obj5 != coroutine_suspended) {
                    int i113 = i6;
                    obj6 = obj5;
                    i10 = i113;
                    int iIntValue10 = ((Number) obj6).intValue();
                    i6 = i10;
                    i9 = iIntValue10;
                    if (j5 <= 2147483647L) {
                        break;
                    }
                    throw new FrameTooBigException(j5);
                }
                return coroutine_suspended;
            case 4:
                i8 = c21131.I$0;
                b2 = c21131.B$1;
                b = c21131.B$0;
                j3 = c21131.J$0;
                frameType2 = (FrameType) c21131.L$1;
                byteReadChannel2 = (ByteReadChannel) c21131.L$0;
                AbstractC2425a.m6890b(obj6);
                jShortValue = ((Number) obj6).longValue();
                i6 = i8;
                bByteValue2 = b2;
                b3 = b;
                byteReadChannel3 = byteReadChannel2;
                frameType3 = frameType2;
                j4 = j3;
                j5 = jShortValue;
                if (!frameType3.getControlFrame()) {
                    break;
                }
                if ((bByteValue2 & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (z) {
                        C0522cg.m1945e();
                        return null;
                    }
                    i9 = -1;
                    if (j5 <= 2147483647L) {
                        break;
                    }
                    throw new FrameTooBigException(j5);
                }
                c21131.L$0 = byteReadChannel3;
                c21131.L$1 = frameType3;
                c21131.J$0 = j4;
                c21131.B$0 = b3;
                c21131.I$0 = i6;
                c21131.J$1 = j5;
                c21131.label = 5;
                obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, c21131);
                if (obj5 != coroutine_suspended) {
                    int i114 = i6;
                    obj6 = obj5;
                    i10 = i114;
                    int iIntValue11 = ((Number) obj6).intValue();
                    i6 = i10;
                    i9 = iIntValue11;
                    if (j5 <= 2147483647L) {
                        break;
                    }
                    throw new FrameTooBigException(j5);
                }
                return coroutine_suspended;
            case 5:
                j5 = c21131.J$1;
                i10 = c21131.I$0;
                b3 = c21131.B$0;
                j4 = c21131.J$0;
                frameType3 = (FrameType) c21131.L$1;
                byteReadChannel3 = (ByteReadChannel) c21131.L$0;
                AbstractC2425a.m6890b(obj6);
                int iIntValue12 = ((Number) obj6).intValue();
                i6 = i10;
                i9 = iIntValue12;
                if (j5 <= 2147483647L) {
                    break;
                }
                throw new FrameTooBigException(j5);
            case 6:
                i9 = c21131.I$1;
                i11 = c21131.I$0;
                b3 = c21131.B$0;
                FrameType frameType5 = (FrameType) c21131.L$0;
                AbstractC2425a.m6890b(obj6);
                frameType4 = frameType5;
                i44VarMask = (i44) obj6;
                if (i9 != -1) {
                    i44VarMask = mask(i44VarMask, i9);
                }
                Frame.Companion companion2 = Frame.Companion;
                if (i11 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                byte[] bArrM4028n2 = g36.m4028n(i44VarMask);
                if ((b3 & 64) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((b3 & 32) != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((b3 & 16) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                return companion2.byType(z2, frameType4, bArrM4028n2, z3, z4, z5);
            default:
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00da  */
    /* JADX WARN: Code duplicated, block: B:45:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:58:0x0117  */
    /* JADX WARN: Code duplicated, block: B:61:0x0128 A[PHI: r2 r6 r14
  0x0128: PHI (r2v22 io.ktor.websocket.Frame) = (r2v19 io.ktor.websocket.Frame), (r2v23 io.ktor.websocket.Frame) binds: [B:51:0x00fc, B:57:0x0113] A[DONT_GENERATE, DONT_INLINE]
  0x0128: PHI (r6v10 io.ktor.utils.io.ByteWriteChannel) = (r6v7 io.ktor.utils.io.ByteWriteChannel), (r6v11 io.ktor.utils.io.ByteWriteChannel) binds: [B:51:0x00fc, B:57:0x0113] A[DONT_GENERATE, DONT_INLINE]
  0x0128: PHI (r14v9 boolean) = (r14v6 boolean), (r14v14 boolean) binds: [B:51:0x00fc, B:57:0x0113] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x0132  */
    /* JADX WARN: Code duplicated, block: B:66:0x0148  */
    /* JADX WARN: Code duplicated, block: B:68:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0161  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010d, code lost:
    
        if (io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeLong(r6, r13, r0) == r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0110, code lost:
    
        r12 = r14;
        r13 = r2;
        r14 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0125, code lost:
    
        if (io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writeShort(r6, (short) r13, r0) == r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015b, code lost:
    
        if (io.ktor.utils.p007io.ByteWriteChannelOperationsKt.writePacket(r6, r13, r0) == r1) goto L71;
     */
    @io.ktor.utils.p007io.InternalAPI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object writeFrame(io.ktor.utils.p007io.ByteWriteChannel r12, io.ktor.websocket.Frame r13, boolean r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommonKt.writeFrame(io.ktor.utils.io.ByteWriteChannel, io.ktor.websocket.Frame, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
