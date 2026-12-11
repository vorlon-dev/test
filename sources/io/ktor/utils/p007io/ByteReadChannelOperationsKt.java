package io.ktor.utils.p007io;

import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.extractor.flac.FlacConstants;
import androidx.media3.extractor.p003ts.PsExtractor;
import com.google.protobuf.DescriptorProtos;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity;
import com.ryanheise.audioservice.AudioService;
import io.ktor.utils.p007io.core.BuffersKt;
import io.ktor.utils.p007io.core.BytePacketBuilderKt;
import io.ktor.utils.p007io.core.ByteReadPacketKt;
import io.ktor.utils.p007io.core.InputKt;
import java.io.EOFException;
import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C1496gu;
import p000.C2757rs;
import p000.C2885ut;
import p000.ba1;
import p000.ea1;
import p000.f12;
import p000.fa0;
import p000.g36;
import p000.i44;
import p000.jr0;
import p000.kh0;
import p000.n32;
import p000.n54;
import p000.n91;
import p000.pa4;
import p000.qa0;
import p000.vc4;
import p000.vz1;
import p000.xv3;
import p000.y34;
import p000.ym4;
import p000.z80;
import p000.zl3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteReadChannelOperationsKt {

    /* JADX INFO: renamed from: CR */
    private static final byte f7439CR = 13;

    /* JADX INFO: renamed from: LF */
    private static final byte f7440LF = 10;

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$awaitUntilReadable$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {AudioService.KEYCODE_BYPASS_PLAY}, m6772m = "awaitUntilReadable")
    public static final class C20511 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C20511(Continuation<? super C20511> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.awaitUntilReadable(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$copyAndClose$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {131, 132, 141, 141}, m6772m = "copyAndClose")
    public static final class C20521 extends z80 {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20521(Continuation<? super C20521> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.copyAndClose(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$copyTo$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {170, 171, 178, 178}, m6772m = "copyTo")
    public static final class C20531 extends z80 {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20531(Continuation<? super C20531> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.copyTo(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$copyTo$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {PsExtractor.PRIVATE_STREAM_1, 193, 200, 200}, m6772m = "copyTo")
    public static final class C20542 extends z80 {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20542(Continuation<? super C20542> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.copyTo(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$discard$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {376}, m6772m = "discard")
    public static final class C20551 extends z80 {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20551(Continuation<? super C20551> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.discard(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$discardExact$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {368}, m6772m = "discardExact")
    public static final class C20561 extends z80 {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public C20561(Continuation<? super C20561> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.discardExact(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$exhausted$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {33}, m6772m = "exhausted")
    public static final class C20571 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20571(Continuation<? super C20571> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.exhausted(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$peek$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {601}, m6772m = "peek")
    public static final class C20581 extends z80 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20581(Continuation<? super C20581> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.peek(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$read$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {482, 487}, m6772m = "read")
    public static final class C20591 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C20591(Continuation<? super C20591> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.read(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readAvailable$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {258}, m6772m = "readAvailable")
    public static final class C20601 extends z80 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20601(Continuation<? super C20601> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readAvailable(null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readBuffer$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {ChromeCustomTabsActivity.NO_HISTORY_CHROME_CUSTOM_TAB_REQUEST_CODE}, m6772m = "readBuffer")
    public static final class C20611 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20611(Continuation<? super C20611> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readBuffer(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readBuffer$3 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {115}, m6772m = "readBuffer")
    public static final class C20623 extends z80 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20623(Continuation<? super C20623> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readBuffer(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readByte$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER}, m6772m = "readByte")
    public static final class C20631 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20631(Continuation<? super C20631> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readByte(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readByteArray$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {208}, m6772m = "readByteArray")
    public static final class C20641 extends z80 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C20641(Continuation<? super C20641> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readByteArray(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readDouble$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {86}, m6772m = "readDouble")
    public static final class C20651 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20651(Continuation<? super C20651> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readDouble(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readFloat$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {69}, m6772m = "readFloat")
    public static final class C20661 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20661(Continuation<? super C20661> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readFloat(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {516}, m6772m = "readFully")
    public static final class C20671 extends z80 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20671(Continuation<? super C20671> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readFully(null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readInt$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {58}, m6772m = "readInt")
    public static final class C20681 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20681(Continuation<? super C20681> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readInt(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readLong$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT}, m6772m = "readLong")
    public static final class C20691 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20691(Continuation<? super C20691> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readLong(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {351}, m6772m = "readPacket")
    public static final class C20701 extends z80 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20701(Continuation<? super C20701> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readPacket(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readRemaining$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {218}, m6772m = "readRemaining")
    public static final class C20711 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20711(Continuation<? super C20711> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readRemaining(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readRemaining$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {238}, m6772m = "readRemaining")
    public static final class C20722 extends z80 {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20722(Continuation<? super C20722> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readRemaining(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readShort$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {52}, m6772m = "readShort")
    public static final class C20731 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20731(Continuation<? super C20731> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readShort(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readUTF8Line$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {160}, m6772m = "readUTF8Line")
    public static final class C20741 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20741(Continuation<? super C20741> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readUTF8Line(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readUTF8LineTo$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {429, 444, 468}, m6772m = "readUTF8LineTo-RRvyBJ8")
    public static final class C20752 extends z80 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C20752(Continuation<? super C20752> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.m12251readUTF8LineToRRvyBJ8(null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$reader$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt$reader$1", m6770f = "ByteReadChannelOperations.kt", m6771l = {336}, m6772m = "invokeSuspend")
    public static final class C20761 extends pa4 implements n91 {
        final /* synthetic */ f12 $job;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20761(f12 f12Var, Continuation<? super C20761> continuation) {
            super(1, continuation);
            this.$job = f12Var;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C20761(this.$job, continuation);
        }

        @Override // p000.n91
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C20761) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                f12 f12Var = this.$job;
                this.label = 1;
                if (f12Var.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {581, 582}, m6772m = "skipIfFound")
    public static final class C20771 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C20771(Continuation<? super C20771> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.skipIfFound(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$toByteArray$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.utils.io.ByteReadChannelOperationsKt", m6770f = "ByteReadChannelOperations.kt", m6771l = {FlacConstants.STREAM_INFO_BLOCK_SIZE}, m6772m = "toByteArray")
    public static final class C20781 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C20781(Continuation<? super C20781> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.toByteArray(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object awaitUntilReadable(ByteReadChannel byteReadChannel, int i, Continuation<? super Unit> continuation) throws EOFException {
        C20511 c20511;
        if (continuation instanceof C20511) {
            c20511 = (C20511) continuation;
            int i2 = c20511.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20511.label = i2 - Integer.MIN_VALUE;
            } else {
                c20511 = new C20511(continuation);
            }
        } else {
            c20511 = new C20511(continuation);
        }
        Object objAwaitContent = c20511.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = c20511.label;
        if (i3 == 0) {
            AbstractC2425a.m6890b(objAwaitContent);
            c20511.label = 1;
            objAwaitContent = byteReadChannel.awaitContent(i, c20511);
            if (objAwaitContent == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objAwaitContent);
        }
        if (((Boolean) objAwaitContent).booleanValue()) {
            return Unit.INSTANCE;
        }
        throw new EOFException("Not enough data available");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077 A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #1 {all -> 0x00a7, blocks: (B:27:0x0071, B:29:0x0077, B:38:0x00ad, B:46:0x00c9), top: B:57:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[Catch: all -> 0x00a7, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00a7, blocks: (B:27:0x0071, B:29:0x0077, B:38:0x00ad, B:46:0x00c9), top: B:57:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9 A[Catch: all -> 0x00a7, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00a7, blocks: (B:27:0x0071, B:29:0x0077, B:38:0x00ad, B:46:0x00c9), top: B:57:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a4, code lost:
    
        if (r0 == r2) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [io.ktor.utils.io.ByteReadChannel] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v6, types: [io.ktor.utils.io.ByteReadChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.ByteReadChannel] */
    /* JADX WARN: Type inference failed for: r3v4, types: [io.ktor.utils.io.ByteReadChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a4 -> B:20:0x0054). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object copyAndClose(io.ktor.utils.p007io.ByteReadChannel r14, io.ktor.utils.p007io.ByteWriteChannel r15, kotlin.coroutines.Continuation<? super java.lang.Long> r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p007io.ByteReadChannelOperationsKt.copyAndClose(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a2, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r1, 0, r13, r7, null) == r2) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d7, code lost:
    
        if (r0 == r2) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00d7 -> B:20:0x0058). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object copyTo(io.ktor.utils.p007io.ByteReadChannel r17, io.ktor.utils.p007io.ByteWriteChannel r18, long r19, kotlin.coroutines.Continuation<? super java.lang.Long> r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p007io.ByteReadChannelOperationsKt.copyTo(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004c -> B:26:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005e -> B:25:0x0061). Please report as a decompilation issue!!! */
    public static final Object discard(ByteReadChannel byteReadChannel, long j, Continuation<? super Long> continuation) {
        C20551 c20551;
        long j2;
        ByteReadChannel byteReadChannel2;
        long j3;
        if (continuation instanceof C20551) {
            c20551 = (C20551) continuation;
            int i = c20551.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20551.label = i - Integer.MIN_VALUE;
            } else {
                c20551 = new C20551(continuation);
            }
        } else {
            c20551 = new C20551(continuation);
        }
        Object obj = c20551.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20551.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            j2 = j;
            if (j > 0 || byteReadChannel.isClosedForRead()) {
                return new Long(j2 - j);
            }
            if (getAvailableForRead(byteReadChannel) == 0) {
                c20551.L$0 = byteReadChannel;
                c20551.J$0 = j2;
                c20551.J$1 = j;
                c20551.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c20551, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteReadChannel2 = byteReadChannel;
                j3 = j;
            }
            long jMin = Math.min(j, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
            ByteReadPacketKt.discard(byteReadChannel.getReadBuffer(), jMin);
            j -= jMin;
            if (j > 0) {
            }
            return new Long(j2 - j);
        }
        if (i2 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j3 = c20551.J$1;
        j2 = c20551.J$0;
        byteReadChannel2 = (ByteReadChannel) c20551.L$0;
        AbstractC2425a.m6890b(obj);
        long j4 = j3;
        byteReadChannel = byteReadChannel2;
        j = j4;
        long jMin2 = Math.min(j, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
        ByteReadPacketKt.discard(byteReadChannel.getReadBuffer(), jMin2);
        j -= jMin2;
        if (j > 0) {
        }
        return new Long(j2 - j);
    }

    public static /* synthetic */ Object discard$default(ByteReadChannel byteReadChannel, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Long.MAX_VALUE;
        }
        return discard(byteReadChannel, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object discardExact(ByteReadChannel byteReadChannel, long j, Continuation<? super Unit> continuation) throws EOFException {
        C20561 c20561;
        if (continuation instanceof C20561) {
            c20561 = (C20561) continuation;
            int i = c20561.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20561.label = i - Integer.MIN_VALUE;
            } else {
                c20561 = new C20561(continuation);
            }
        } else {
            c20561 = new C20561(continuation);
        }
        Object objDiscard = c20561.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20561.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objDiscard);
            c20561.J$0 = j;
            c20561.label = 1;
            objDiscard = discard(byteReadChannel, j, c20561);
            if (objDiscard == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = c20561.J$0;
            AbstractC2425a.m6890b(objDiscard);
        }
        if (((Number) objDiscard).longValue() >= j) {
            return Unit.INSTANCE;
        }
        throw new EOFException(n32.m7631g(j, "Unable to discard ", " bytes"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object exhausted(ByteReadChannel byteReadChannel, Continuation<? super Boolean> continuation) {
        C20571 c20571;
        if (continuation instanceof C20571) {
            c20571 = (C20571) continuation;
            int i = c20571.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20571.label = i - Integer.MIN_VALUE;
            } else {
                c20571 = new C20571(continuation);
            }
        } else {
            c20571 = new C20571(continuation);
        }
        Object obj = c20571.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20571.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            if (byteReadChannel.getReadBuffer().mo4810e()) {
                c20571.L$0 = byteReadChannel;
                c20571.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c20571, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c20571.L$0;
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.valueOf(byteReadChannel.getReadBuffer().mo4810e());
    }

    public static final int getAvailableForRead(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        return (int) byteReadChannel.getReadBuffer().mo4808a().f14975c;
    }

    public static final int getAvailableForWrite(ByteWriteChannel byteWriteChannel) {
        byteWriteChannel.getClass();
        return 1048576 - BytePacketBuilderKt.getSize(byteWriteChannel.getWriteBuffer());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object peek(ByteReadChannel byteReadChannel, int i, Continuation<? super C1496gu> continuation) {
        C20581 c20581;
        if (continuation instanceof C20581) {
            c20581 = (C20581) continuation;
            int i2 = c20581.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20581.label = i2 - Integer.MIN_VALUE;
            } else {
                c20581 = new C20581(continuation);
            }
        } else {
            c20581 = new C20581(continuation);
        }
        Object objAwaitContent = c20581.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = c20581.label;
        if (i3 == 0) {
            AbstractC2425a.m6890b(objAwaitContent);
            if (!byteReadChannel.isClosedForRead()) {
                c20581.L$0 = byteReadChannel;
                c20581.I$0 = i;
                c20581.label = 1;
                objAwaitContent = byteReadChannel.awaitContent(i, c20581);
                if (objAwaitContent == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return null;
        }
        if (i3 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = c20581.I$0;
        byteReadChannel = (ByteReadChannel) c20581.L$0;
        AbstractC2425a.m6890b(objAwaitContent);
        if (((Boolean) objAwaitContent).booleanValue()) {
            byte[] bArrM4029o = g36.m4029o(byteReadChannel.getReadBuffer().peek(), i);
            C1496gu.Companion.getClass();
            return new C1496gu(bArrM4029o);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object read(ByteReadChannel byteReadChannel, ea1 ea1Var, Continuation<? super Integer> continuation) {
        C20591 c20591;
        C2757rs c2757rs;
        zl3 zl3Var;
        zl3 zl3Var2;
        xv3 xv3Var;
        int i;
        if (continuation instanceof C20591) {
            c20591 = (C20591) continuation;
            int i2 = c20591.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20591.label = i2 - Integer.MIN_VALUE;
            } else {
                c20591 = new C20591(continuation);
            }
        } else {
            c20591 = new C20591(continuation);
        }
        Object obj = c20591.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = c20591.label;
        if (i3 == 0) {
            AbstractC2425a.m6890b(obj);
            if (byteReadChannel.isClosedForRead()) {
                return new Integer(-1);
            }
            if (byteReadChannel.getReadBuffer().mo4810e()) {
                c20591.L$0 = byteReadChannel;
                c20591.L$1 = ea1Var;
                c20591.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c20591, 1, null) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ea1Var = (ea1) c20591.L$1;
            byteReadChannel = (ByteReadChannel) c20591.L$0;
            AbstractC2425a.m6890b(obj);
        } else {
            if (i3 != 2) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zl3Var = (zl3) c20591.L$3;
            xv3Var = (xv3) c20591.L$2;
            c2757rs = (C2757rs) c20591.L$1;
            zl3Var2 = (zl3) c20591.L$0;
            AbstractC2425a.m6890b(obj);
        }
        zl3Var.f20617a = ((Number) obj).intValue();
        i = zl3Var2.f20617a;
        if (i != 0) {
            if (i >= 0) {
                C0522cg.m1953m("Returned negative read bytes count");
                return null;
            }
            if (i <= xv3Var.m11419b()) {
                C0522cg.m1953m("Returned too many bytes");
                return null;
            }
            c2757rs.skip(i);
        }
        return new Integer(zl3Var2.f20617a);
        if (byteReadChannel.isClosedForRead()) {
            return new Integer(-1);
        }
        zl3 zl3Var3 = new zl3();
        C2757rs c2757rsMo4808a = byteReadChannel.getReadBuffer().mo4808a();
        if (c2757rsMo4808a.mo4810e()) {
            C0522cg.m1952l("Buffer is empty");
            return null;
        }
        xv3 xv3Var2 = c2757rsMo4808a.f14973a;
        xv3Var2.getClass();
        byte[] bArr = xv3Var2.f19216a;
        int i4 = xv3Var2.f19217b;
        int i5 = xv3Var2.f19218c;
        Integer num = new Integer(i4);
        Integer num2 = new Integer(i5);
        c20591.L$0 = zl3Var3;
        c20591.L$1 = c2757rsMo4808a;
        c20591.L$2 = xv3Var2;
        c20591.L$3 = zl3Var3;
        c20591.label = 2;
        Object objInvoke = ea1Var.invoke(bArr, num, num2, c20591);
        if (objInvoke != coroutine_suspended) {
            c2757rs = c2757rsMo4808a;
            zl3Var = zl3Var3;
            zl3Var2 = zl3Var;
            obj = objInvoke;
            xv3Var = xv3Var2;
            zl3Var.f20617a = ((Number) obj).intValue();
            i = zl3Var2.f20617a;
            if (i != 0) {
                if (i >= 0) {
                    C0522cg.m1953m("Returned negative read bytes count");
                    return null;
                }
                if (i <= xv3Var.m11419b()) {
                    C0522cg.m1953m("Returned too many bytes");
                    return null;
                }
                c2757rs.skip(i);
            }
            return new Integer(zl3Var2.f20617a);
        }
        return coroutine_suspended;
    }

    private static final Object read$$forInline(ByteReadChannel byteReadChannel, ea1 ea1Var, Continuation<? super Integer> continuation) {
        if (!byteReadChannel.isClosedForRead()) {
            if (byteReadChannel.getReadBuffer().mo4810e()) {
                ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, continuation, 1, null);
            }
            if (!byteReadChannel.isClosedForRead()) {
                C2757rs c2757rsMo4808a = byteReadChannel.getReadBuffer().mo4808a();
                if (c2757rsMo4808a.mo4810e()) {
                    C0522cg.m1952l("Buffer is empty");
                    return null;
                }
                xv3 xv3Var = c2757rsMo4808a.f14973a;
                xv3Var.getClass();
                int iIntValue = ((Number) ea1Var.invoke(xv3Var.f19216a, Integer.valueOf(xv3Var.f19217b), Integer.valueOf(xv3Var.f19218c), null)).intValue();
                if (iIntValue != 0) {
                    if (iIntValue < 0) {
                        C0522cg.m1953m("Returned negative read bytes count");
                        return null;
                    }
                    if (iIntValue > xv3Var.m11419b()) {
                        C0522cg.m1953m("Returned too many bytes");
                        return null;
                    }
                    c2757rsMo4808a.skip(iIntValue);
                }
                return Integer.valueOf(iIntValue);
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readAvailable(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation<? super Integer> continuation) {
        C20601 c20601;
        if (continuation instanceof C20601) {
            c20601 = (C20601) continuation;
            int i3 = c20601.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c20601.label = i3 - Integer.MIN_VALUE;
            } else {
                c20601 = new C20601(continuation);
            }
        } else {
            c20601 = new C20601(continuation);
        }
        Object obj = c20601.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i4 = c20601.label;
        if (i4 == 0) {
            AbstractC2425a.m6890b(obj);
            if (byteReadChannel.isClosedForRead()) {
                return new Integer(-1);
            }
            if (byteReadChannel.getReadBuffer().mo4810e()) {
                c20601.L$0 = byteReadChannel;
                c20601.L$1 = bArr;
                c20601.I$0 = i;
                c20601.I$1 = i2;
                c20601.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c20601, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i4 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = c20601.I$1;
            i = c20601.I$0;
            bArr = (byte[]) c20601.L$1;
            byteReadChannel = (ByteReadChannel) c20601.L$0;
            AbstractC2425a.m6890b(obj);
        }
        return byteReadChannel.isClosedForRead() ? new Integer(-1) : new Integer(InputKt.readAvailable(byteReadChannel.getReadBuffer(), bArr, i, i2));
    }

    public static /* synthetic */ Object readAvailable$default(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        return readAvailable(byteReadChannel, bArr, i, i2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0052 -> B:25:0x006a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0064 -> B:24:0x0067). Please report as a decompilation issue!!! */
    public static final Object readBuffer(ByteReadChannel byteReadChannel, int i, Continuation<? super C2757rs> continuation) {
        C20623 c20623;
        C2757rs c2757rs;
        ByteReadChannel byteReadChannel2;
        int i2;
        C2757rs c2757rs2;
        if (continuation instanceof C20623) {
            c20623 = (C20623) continuation;
            int i3 = c20623.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c20623.label = i3 - Integer.MIN_VALUE;
            } else {
                c20623 = new C20623(continuation);
            }
        } else {
            c20623 = new C20623(continuation);
        }
        Object obj = c20623.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i4 = c20623.label;
        if (i4 == 0) {
            AbstractC2425a.m6890b(obj);
            c2757rs = new C2757rs();
            if (i > 0 || byteReadChannel.isClosedForRead()) {
                return c2757rs;
            }
            if (byteReadChannel.getReadBuffer().mo4810e()) {
                c20623.L$0 = byteReadChannel;
                c20623.L$1 = c2757rs;
                c20623.I$0 = i;
                c20623.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c20623, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteReadChannel2 = byteReadChannel;
                i2 = i;
                c2757rs2 = c2757rs;
            }
            long jMin = Math.min(i, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
            byteReadChannel.getReadBuffer().mo4807J(c2757rs, jMin);
            i -= (int) jMin;
            if (i > 0) {
            }
            return c2757rs;
        }
        if (i4 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = c20623.I$0;
        c2757rs2 = (C2757rs) c20623.L$1;
        byteReadChannel2 = (ByteReadChannel) c20623.L$0;
        AbstractC2425a.m6890b(obj);
        c2757rs = c2757rs2;
        i = i2;
        byteReadChannel = byteReadChannel2;
        long jMin2 = Math.min(i, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
        byteReadChannel.getReadBuffer().mo4807J(c2757rs, jMin2);
        i -= (int) jMin2;
        if (i > 0) {
        }
        return c2757rs;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readByte(ByteReadChannel byteReadChannel, Continuation<? super Byte> continuation) throws EOFException {
        C20631 c20631;
        i44 readBuffer;
        i44 i44Var;
        if (continuation instanceof C20631) {
            c20631 = (C20631) continuation;
            int i = c20631.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20631.label = i - Integer.MIN_VALUE;
            } else {
                c20631 = new C20631(continuation);
            }
        } else {
            c20631 = new C20631(continuation);
        }
        Object obj = c20631.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20631.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            readBuffer = byteReadChannel.getReadBuffer();
            if (readBuffer.mo4810e()) {
                c20631.L$0 = readBuffer;
                c20631.label = 1;
                Object objAwaitContent$default = ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c20631, 1, null);
                if (objAwaitContent$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objAwaitContent$default;
                i44Var = readBuffer;
            }
            return Byte.valueOf(readBuffer.readByte());
        }
        if (i2 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i44Var = (i44) c20631.L$0;
        AbstractC2425a.m6890b(obj);
        if (!((Boolean) obj).booleanValue()) {
            throw new EOFException("Not enough data available");
        }
        readBuffer = i44Var;
        return Byte.valueOf(readBuffer.readByte());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    /* JADX WARN: Code duplicated, block: B:20:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006b -> B:12:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object readByteArray(io.ktor.utils.p007io.ByteReadChannel r6, int r7, kotlin.coroutines.Continuation<? super byte[]> r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.p007io.ByteReadChannelOperationsKt.C20641
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.ByteReadChannelOperationsKt$readByteArray$1 r0 = (io.ktor.utils.p007io.ByteReadChannelOperationsKt.C20641) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$readByteArray$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$readByteArray$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3c
            int r6 = r0.I$0
            java.lang.Object r7 = r0.L$2
            y34 r7 = (p000.y34) r7
            java.lang.Object r2 = r0.L$1
            rs r2 = (p000.C2757rs) r2
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r4 = (io.ktor.utils.p007io.ByteReadChannel) r4
            kotlin.AbstractC2425a.m6890b(r8)
            r5 = r0
            r0 = r6
            r6 = r4
        L39:
            r4 = r2
            r2 = r5
            goto L6f
        L3c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            r6 = 0
            return r6
        L43:
            kotlin.AbstractC2425a.m6890b(r8)
            rs r8 = new rs
            r8.<init>()
            r2 = r8
            r8 = r7
            r7 = r2
        L4e:
            int r4 = io.ktor.utils.p007io.core.BytePacketBuilderKt.getSize(r7)
            if (r4 >= r8) goto L78
            int r4 = io.ktor.utils.p007io.core.BytePacketBuilderKt.getSize(r7)
            int r4 = r8 - r4
            r0.L$0 = r6
            r0.L$1 = r2
            r0.L$2 = r7
            r0.I$0 = r8
            r0.label = r3
            java.lang.Object r4 = readPacket(r6, r4, r0)
            if (r4 != r1) goto L6b
            return r1
        L6b:
            r5 = r0
            r0 = r8
            r8 = r4
            goto L39
        L6f:
            i44 r8 = (p000.i44) r8
            io.ktor.utils.p007io.core.BytePacketBuilderKt.writePacket(r7, r8)
            r8 = r0
            r0 = r2
            r2 = r4
            goto L4e
        L78:
            byte[] r6 = p000.g36.m4028n(r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p007io.ByteReadChannelOperationsKt.readByteArray(io.ktor.utils.io.ByteReadChannel, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readDouble(ByteReadChannel byteReadChannel, Continuation<? super Double> continuation) {
        C20651 c20651;
        if (continuation instanceof C20651) {
            c20651 = (C20651) continuation;
            int i = c20651.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20651.label = i - Integer.MIN_VALUE;
            } else {
                c20651 = new C20651(continuation);
            }
        } else {
            c20651 = new C20651(continuation);
        }
        Object obj = c20651.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20651.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            c20651.L$0 = byteReadChannel;
            c20651.label = 1;
            if (awaitUntilReadable(byteReadChannel, 8, c20651) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c20651.L$0;
            AbstractC2425a.m6890b(obj);
        }
        i44 readBuffer = byteReadChannel.getReadBuffer();
        readBuffer.getClass();
        return new Double(Double.longBitsToDouble(readBuffer.readLong()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readFloat(ByteReadChannel byteReadChannel, Continuation<? super Float> continuation) {
        C20661 c20661;
        if (continuation instanceof C20661) {
            c20661 = (C20661) continuation;
            int i = c20661.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20661.label = i - Integer.MIN_VALUE;
            } else {
                c20661 = new C20661(continuation);
            }
        } else {
            c20661 = new C20661(continuation);
        }
        Object obj = c20661.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20661.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            c20661.L$0 = byteReadChannel;
            c20661.label = 1;
            if (awaitUntilReadable(byteReadChannel, 4, c20661) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c20661.L$0;
            AbstractC2425a.m6890b(obj);
        }
        i44 readBuffer = byteReadChannel.getReadBuffer();
        readBuffer.getClass();
        return new Float(Float.intBitsToFloat(readBuffer.readInt()));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x006d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005a -> B:29:0x0078). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x006e -> B:28:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object readFully(io.ktor.utils.p007io.ByteReadChannel r9, byte[] r10, int r11, int r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            boolean r0 = r13 instanceof io.ktor.utils.p007io.ByteReadChannelOperationsKt.C20671
            if (r0 == 0) goto L13
            r0 = r13
            io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1 r0 = (io.ktor.utils.p007io.ByteReadChannelOperationsKt.C20671) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            java.lang.String r4 = "Channel is already closed"
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 != r5) goto L38
            int r9 = r0.I$1
            int r10 = r0.I$0
            java.lang.Object r11 = r0.L$1
            byte[] r11 = (byte[]) r11
            java.lang.Object r12 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r12 = (io.ktor.utils.p007io.ByteReadChannel) r12
            kotlin.AbstractC2425a.m6890b(r13)
            goto L73
        L38:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r9)
            return r3
        L3e:
            kotlin.AbstractC2425a.m6890b(r13)
            if (r12 <= r11) goto L50
            boolean r13 = r9.isClosedForRead()
            if (r13 != 0) goto L4a
            goto L50
        L4a:
            java.io.EOFException r9 = new java.io.EOFException
            r9.<init>(r4)
            throw r9
        L50:
            if (r11 >= r12) goto L9d
            i44 r13 = r9.getReadBuffer()
            boolean r13 = r13.mo4810e()
            if (r13 == 0) goto L78
            r0.L$0 = r9
            r0.L$1 = r10
            r0.I$0 = r12
            r0.I$1 = r11
            r0.label = r5
            r13 = 0
            java.lang.Object r13 = io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r9, r13, r0, r5, r3)
            if (r13 != r1) goto L6e
            return r1
        L6e:
            r8 = r12
            r12 = r9
            r9 = r11
            r11 = r10
            r10 = r8
        L73:
            r8 = r11
            r11 = r9
            r9 = r12
            r12 = r10
            r10 = r8
        L78:
            boolean r13 = r9.isClosedForRead()
            if (r13 != 0) goto L97
            int r13 = r12 - r11
            i44 r2 = r9.getReadBuffer()
            long r6 = io.ktor.utils.p007io.core.ByteReadPacketKt.getRemaining(r2)
            int r2 = (int) r6
            int r13 = java.lang.Math.min(r13, r2)
            i44 r2 = r9.getReadBuffer()
            int r13 = r13 + r11
            p000.g36.m4031q(r2, r10, r11, r13)
            r11 = r13
            goto L50
        L97:
            java.io.EOFException r9 = new java.io.EOFException
            r9.<init>(r4)
            throw r9
        L9d:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p007io.ByteReadChannelOperationsKt.readFully(io.ktor.utils.io.ByteReadChannel, byte[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object readFully$default(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return readFully(byteReadChannel, bArr, i, i2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readInt(ByteReadChannel byteReadChannel, Continuation<? super Integer> continuation) {
        C20681 c20681;
        if (continuation instanceof C20681) {
            c20681 = (C20681) continuation;
            int i = c20681.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20681.label = i - Integer.MIN_VALUE;
            } else {
                c20681 = new C20681(continuation);
            }
        } else {
            c20681 = new C20681(continuation);
        }
        Object obj = c20681.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20681.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            c20681.L$0 = byteReadChannel;
            c20681.label = 1;
            if (awaitUntilReadable(byteReadChannel, 4, c20681) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c20681.L$0;
            AbstractC2425a.m6890b(obj);
        }
        return new Integer(byteReadChannel.getReadBuffer().readInt());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readLong(ByteReadChannel byteReadChannel, Continuation<? super Long> continuation) {
        C20691 c20691;
        if (continuation instanceof C20691) {
            c20691 = (C20691) continuation;
            int i = c20691.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20691.label = i - Integer.MIN_VALUE;
            } else {
                c20691 = new C20691(continuation);
            }
        } else {
            c20691 = new C20691(continuation);
        }
        Object obj = c20691.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20691.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            c20691.L$0 = byteReadChannel;
            c20691.label = 1;
            if (awaitUntilReadable(byteReadChannel, 8, c20691) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c20691.L$0;
            AbstractC2425a.m6890b(obj);
        }
        return new Long(byteReadChannel.getReadBuffer().readLong());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[PHI: r12 r13 r14
  0x006a: PHI (r12v5 io.ktor.utils.io.ByteReadChannel) = (r12v3 io.ktor.utils.io.ByteReadChannel), (r12v7 io.ktor.utils.io.ByteReadChannel) binds: [B:18:0x0054, B:23:0x0068] A[DONT_GENERATE, DONT_INLINE]
  0x006a: PHI (r13v6 rs) = (r13v5 rs), (r13v7 rs) binds: [B:18:0x0054, B:23:0x0068] A[DONT_GENERATE, DONT_INLINE]
  0x006a: PHI (r14v7 int) = (r14v6 int), (r14v8 int) binds: [B:18:0x0054, B:23:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0054 -> B:24:0x006a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0066 -> B:23:0x0068). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object readPacket(io.ktor.utils.p007io.ByteReadChannel r12, int r13, kotlin.coroutines.Continuation<? super p000.i44> r14) {
        /*
            boolean r0 = r14 instanceof io.ktor.utils.p007io.ByteReadChannelOperationsKt.C20701
            if (r0 == 0) goto L13
            r0 = r14
            io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1 r0 = (io.ktor.utils.p007io.ByteReadChannelOperationsKt.C20701) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L34
            int r12 = r0.I$0
            java.lang.Object r13 = r0.L$1
            rs r13 = (p000.C2757rs) r13
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r2 = (io.ktor.utils.p007io.ByteReadChannel) r2
            kotlin.AbstractC2425a.m6890b(r14)
            goto L68
        L34:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r12)
            return r3
        L3a:
            kotlin.AbstractC2425a.m6890b(r14)
            rs r14 = new rs
            r14.<init>()
            r11 = r14
            r14 = r13
            r13 = r11
        L45:
            long r5 = r13.f14975c
            long r7 = (long) r14
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 >= 0) goto L9a
            i44 r2 = r12.getReadBuffer()
            boolean r2 = r2.mo4810e()
            if (r2 == 0) goto L6a
            r0.L$0 = r12
            r0.L$1 = r13
            r0.I$0 = r14
            r0.label = r4
            r2 = 0
            java.lang.Object r2 = io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r12, r2, r0, r4, r3)
            if (r2 != r1) goto L66
            return r1
        L66:
            r2 = r12
            r12 = r14
        L68:
            r14 = r12
            r12 = r2
        L6a:
            boolean r2 = r12.isClosedForRead()
            if (r2 != 0) goto L9a
            i44 r2 = r12.getReadBuffer()
            long r5 = io.ktor.utils.p007io.core.ByteReadPacketKt.getRemaining(r2)
            long r7 = (long) r14
            long r9 = r13.f14975c
            long r9 = r7 - r9
            int r2 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r2 <= 0) goto L8c
            i44 r2 = r12.getReadBuffer()
            long r5 = r13.f14975c
            long r7 = r7 - r5
            r2.mo4807J(r13, r7)
            goto L45
        L8c:
            i44 r2 = r12.getReadBuffer()
            long r5 = r2.mo4811k(r13)
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r5)
            goto L45
        L9a:
            long r0 = r13.f14975c
            long r2 = (long) r14
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 < 0) goto La2
            return r13
        La2:
            java.io.EOFException r12 = new java.io.EOFException
            java.lang.String r0 = "Not enough data available, required "
            java.lang.String r1 = " bytes but only "
            java.lang.StringBuilder r14 = p000.n32.m7639o(r14, r0, r1)
            long r0 = r13.f14975c
            java.lang.String r13 = " available"
            java.lang.String r13 = p000.n32.m7635k(r14, r0, r13)
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p007io.ByteReadChannelOperationsKt.readPacket(io.ktor.utils.io.ByteReadChannel, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readRemaining(ByteReadChannel byteReadChannel, long j, Continuation<? super i44> continuation) {
        C20722 c20722;
        y34 y34VarBytePacketBuilder;
        if (continuation instanceof C20722) {
            c20722 = (C20722) continuation;
            int i = c20722.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20722.label = i - Integer.MIN_VALUE;
            } else {
                c20722 = new C20722(continuation);
            }
        } else {
            c20722 = new C20722(continuation);
        }
        Object obj = c20722.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20722.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            y34VarBytePacketBuilder = BytePacketBuilderKt.BytePacketBuilder();
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j2 = c20722.J$0;
            y34 y34Var = (y34) c20722.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c20722.L$0;
            AbstractC2425a.m6890b(obj);
            y34VarBytePacketBuilder = y34Var;
            j = j2;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.isClosedForRead()) {
            long remaining = 0;
            if (j <= 0) {
                break;
            }
            if (j >= ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer())) {
                remaining = j - ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer());
                new Long(byteReadChannel.getReadBuffer().mo4811k(y34VarBytePacketBuilder));
            } else {
                byteReadChannel.getReadBuffer().mo4807J(y34VarBytePacketBuilder, j);
            }
            c20722.L$0 = byteReadChannel;
            c20722.L$1 = y34VarBytePacketBuilder;
            c20722.J$0 = remaining;
            c20722.label = 1;
            if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c20722, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = remaining;
        }
        return y34VarBytePacketBuilder.mo7528a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readShort(ByteReadChannel byteReadChannel, Continuation<? super Short> continuation) {
        C20731 c20731;
        if (continuation instanceof C20731) {
            c20731 = (C20731) continuation;
            int i = c20731.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20731.label = i - Integer.MIN_VALUE;
            } else {
                c20731 = new C20731(continuation);
            }
        } else {
            c20731 = new C20731(continuation);
        }
        Object obj = c20731.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20731.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            c20731.L$0 = byteReadChannel;
            c20731.label = 1;
            if (awaitUntilReadable(byteReadChannel, 2, c20731) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c20731.L$0;
            AbstractC2425a.m6890b(obj);
        }
        return new Short(byteReadChannel.getReadBuffer().readShort());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readUTF8Line(ByteReadChannel byteReadChannel, int i, Continuation<? super String> continuation) {
        C20741 c20741;
        StringBuilder sb;
        if (continuation instanceof C20741) {
            c20741 = (C20741) continuation;
            int i2 = c20741.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c20741.label = i2 - Integer.MIN_VALUE;
            } else {
                c20741 = new C20741(continuation);
            }
        } else {
            c20741 = new C20741(continuation);
        }
        Object obj = c20741.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = c20741.label;
        if (i3 == 0) {
            AbstractC2425a.m6890b(obj);
            StringBuilder sb2 = new StringBuilder();
            c20741.L$0 = sb2;
            c20741.label = 1;
            Object uTF8LineTo = readUTF8LineTo(byteReadChannel, sb2, i, c20741);
            if (uTF8LineTo == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = uTF8LineTo;
            sb = sb2;
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sb = (StringBuilder) c20741.L$0;
            AbstractC2425a.m6890b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return sb.toString();
        }
        return null;
    }

    public static /* synthetic */ Object readUTF8Line$default(ByteReadChannel byteReadChannel, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readUTF8Line(byteReadChannel, i, continuation);
    }

    public static final Object readUTF8LineTo(ByteReadChannel byteReadChannel, Appendable appendable, int i, Continuation<? super Boolean> continuation) {
        return m12251readUTF8LineToRRvyBJ8(byteReadChannel, appendable, i, LineEndingMode.Companion.m12262getAnyf0jXZW8(), continuation);
    }

    public static /* synthetic */ Object readUTF8LineTo$default(ByteReadChannel byteReadChannel, Appendable appendable, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readUTF8LineTo(byteReadChannel, appendable, i, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c8 A[Catch: all -> 0x0050, LOOP:0: B:38:0x00c8->B:62:0x0166, LOOP_START, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x0047, B:36:0x00c2, B:38:0x00c8, B:40:0x00d2, B:42:0x00de, B:44:0x00e8, B:49:0x0102, B:51:0x0112, B:53:0x0134, B:52:0x012b, B:58:0x014a, B:62:0x0166, B:63:0x016b, B:65:0x0174, B:69:0x0191, B:70:0x01ac, B:71:0x01ad, B:75:0x01b9, B:77:0x01bf, B:21:0x006d), top: B:84:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d2 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x0047, B:36:0x00c2, B:38:0x00c8, B:40:0x00d2, B:42:0x00de, B:44:0x00e8, B:49:0x0102, B:51:0x0112, B:53:0x0134, B:52:0x012b, B:58:0x014a, B:62:0x0166, B:63:0x016b, B:65:0x0174, B:69:0x0191, B:70:0x01ac, B:71:0x01ad, B:75:0x01b9, B:77:0x01bf, B:21:0x006d), top: B:84:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x0047, B:36:0x00c2, B:38:0x00c8, B:40:0x00d2, B:42:0x00de, B:44:0x00e8, B:49:0x0102, B:51:0x0112, B:53:0x0134, B:52:0x012b, B:58:0x014a, B:62:0x0166, B:63:0x016b, B:65:0x0174, B:69:0x0191, B:70:0x01ac, B:71:0x01ad, B:75:0x01b9, B:77:0x01bf, B:21:0x006d), top: B:84:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:51:0x0112 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x0047, B:36:0x00c2, B:38:0x00c8, B:40:0x00d2, B:42:0x00de, B:44:0x00e8, B:49:0x0102, B:51:0x0112, B:53:0x0134, B:52:0x012b, B:58:0x014a, B:62:0x0166, B:63:0x016b, B:65:0x0174, B:69:0x0191, B:70:0x01ac, B:71:0x01ad, B:75:0x01b9, B:77:0x01bf, B:21:0x006d), top: B:84:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:52:0x012b A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x0047, B:36:0x00c2, B:38:0x00c8, B:40:0x00d2, B:42:0x00de, B:44:0x00e8, B:49:0x0102, B:51:0x0112, B:53:0x0134, B:52:0x012b, B:58:0x014a, B:62:0x0166, B:63:0x016b, B:65:0x0174, B:69:0x0191, B:70:0x01ac, B:71:0x01ad, B:75:0x01b9, B:77:0x01bf, B:21:0x006d), top: B:84:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0146  */
    /* JADX WARN: Code duplicated, block: B:61:0x0165  */
    /* JADX WARN: Code duplicated, block: B:65:0x0174 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x0047, B:36:0x00c2, B:38:0x00c8, B:40:0x00d2, B:42:0x00de, B:44:0x00e8, B:49:0x0102, B:51:0x0112, B:53:0x0134, B:52:0x012b, B:58:0x014a, B:62:0x0166, B:63:0x016b, B:65:0x0174, B:69:0x0191, B:70:0x01ac, B:71:0x01ad, B:75:0x01b9, B:77:0x01bf, B:21:0x006d), top: B:84:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0191 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x0047, B:36:0x00c2, B:38:0x00c8, B:40:0x00d2, B:42:0x00de, B:44:0x00e8, B:49:0x0102, B:51:0x0112, B:53:0x0134, B:52:0x012b, B:58:0x014a, B:62:0x0166, B:63:0x016b, B:65:0x0174, B:69:0x0191, B:70:0x01ac, B:71:0x01ad, B:75:0x01b9, B:77:0x01bf, B:21:0x006d), top: B:84:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01ad A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x0047, B:36:0x00c2, B:38:0x00c8, B:40:0x00d2, B:42:0x00de, B:44:0x00e8, B:49:0x0102, B:51:0x0112, B:53:0x0134, B:52:0x012b, B:58:0x014a, B:62:0x0166, B:63:0x016b, B:65:0x0174, B:69:0x0191, B:70:0x01ac, B:71:0x01ad, B:75:0x01b9, B:77:0x01bf, B:21:0x006d), top: B:84:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bf A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:14:0x0047, B:36:0x00c2, B:38:0x00c8, B:40:0x00d2, B:42:0x00de, B:44:0x00e8, B:49:0x0102, B:51:0x0112, B:53:0x0134, B:52:0x012b, B:58:0x014a, B:62:0x0166, B:63:0x016b, B:65:0x0174, B:69:0x0191, B:70:0x01ac, B:71:0x01ad, B:75:0x01b9, B:77:0x01bf, B:21:0x006d), top: B:84:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:87:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a4, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r18, 0, r2, 1, null) == r3) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0188, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r8, 0, r2, 1, null) == r3) goto L67;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0191, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x01ce: INVOKE (r14 I:java.lang.AutoCloseable), (r1 I:java.lang.Throwable) STATIC call: dc0.M(java.lang.AutoCloseable, java.lang.Throwable):void A[MD:(java.lang.AutoCloseable, java.lang.Throwable):void throws java.lang.Exception (m)] (LINE:463), block:B:82:0x01ce */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.Object, rs] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object, rs] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0188 -> B:68:0x018b). Please report as a decompilation issue!!! */
    @io.ktor.utils.p007io.InternalAPI
    /* JADX INFO: renamed from: readUTF8LineTo-RRvyBJ8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m12251readUTF8LineToRRvyBJ8(io.ktor.utils.p007io.ByteReadChannel r18, java.lang.Appendable r19, int r20, int r21, kotlin.coroutines.Continuation<? super java.lang.Boolean> r22) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p007io.ByteReadChannelOperationsKt.m12251readUTF8LineToRRvyBJ8(io.ktor.utils.io.ByteReadChannel, java.lang.Appendable, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: readUTF8LineTo-RRvyBJ8$default, reason: not valid java name */
    public static /* synthetic */ Object m12252readUTF8LineToRRvyBJ8$default(ByteReadChannel byteReadChannel, Appendable appendable, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 4) != 0) {
            i2 = LineEndingMode.Companion.m12262getAnyf0jXZW8();
        }
        return m12251readUTF8LineToRRvyBJ8(byteReadChannel, appendable, i, i2, continuation);
    }

    private static final void readUTF8LineTo_RRvyBJ8$checkLineEndingAllowed(int i, int i2) throws IOException {
        if (LineEndingMode.m12255containslTjpP64(i, i2)) {
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected line ending ");
        sb.append((Object) LineEndingMode.m12260toStringimpl(i2));
        String strM12260toStringimpl = LineEndingMode.m12260toStringimpl(i);
        sb.append(", while expected ");
        sb.append((Object) strM12260toStringimpl);
        throw new IOException(sb.toString());
    }

    public static final Object readUntil(ByteReadChannel byteReadChannel, C1496gu c1496gu, ByteWriteChannel byteWriteChannel, long j, boolean z, Continuation<? super Long> continuation) {
        return new ByteChannelScanner(byteReadChannel, c1496gu, byteWriteChannel, j).findNext$ktor_io(z, continuation);
    }

    public static /* synthetic */ Object readUntil$default(ByteReadChannel byteReadChannel, C1496gu c1496gu, ByteWriteChannel byteWriteChannel, long j, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            j = Long.MAX_VALUE;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            z = false;
        }
        return readUntil(byteReadChannel, c1496gu, byteWriteChannel, j2, z, continuation);
    }

    public static final ReaderJob reader(qa0 qa0Var, fa0 fa0Var, ByteChannel byteChannel, ba1 ba1Var) {
        qa0Var.getClass();
        fa0Var.getClass();
        byteChannel.getClass();
        ba1Var.getClass();
        n54 n54VarM11704s = ym4.m11704s(qa0Var, fa0Var, new ByteReadChannelOperationsKt$reader$job$1(ba1Var, byteChannel, null), 2);
        n54VarM11704s.invokeOnCompletion(new C2885ut(byteChannel, 1));
        return new ReaderJob(CloseHookByteWriteChannelKt.onClose(byteChannel, new C20761(n54VarM11704s, null)), n54VarM11704s);
    }

    public static /* synthetic */ ReaderJob reader$default(qa0 qa0Var, fa0 fa0Var, boolean z, ba1 ba1Var, int i, Object obj) {
        if ((i & 1) != 0) {
            fa0Var = jr0.f8629a;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return reader(qa0Var, fa0Var, z, ba1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reader$lambda$6$lambda$5(ByteChannel byteChannel, Throwable th) {
        if (th != null && !byteChannel.isClosedForRead()) {
            byteChannel.cancel(th);
        }
        return Unit.INSTANCE;
    }

    @InternalAPI
    public static final void rethrowCloseCauseIfNeeded(ByteReadChannel byteReadChannel) throws Throwable {
        byteReadChannel.getClass();
        Throwable closedCause = byteReadChannel.getClosedCause();
        if (closedCause != null) {
            throw closedCause;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (discard(r6, r7, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object skipIfFound(io.ktor.utils.p007io.ByteReadChannel r6, p000.C1496gu r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.p007io.ByteReadChannelOperationsKt.C20771
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1 r0 = (io.ktor.utils.p007io.ByteReadChannelOperationsKt.C20771) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.AbstractC2425a.m6890b(r8)
            goto L6a
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            return r3
        L33:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            gu r7 = (p000.C1496gu) r7
            java.lang.Object r6 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r6 = (io.ktor.utils.p007io.ByteReadChannel) r6
            kotlin.AbstractC2425a.m6890b(r8)
            goto L53
        L40:
            kotlin.AbstractC2425a.m6890b(r8)
            byte[] r8 = r7.f6134a
            int r8 = r8.length
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r5
            java.lang.Object r8 = peek(r6, r8, r0)
            if (r8 != r1) goto L53
            goto L69
        L53:
            boolean r8 = p000.nz1.m7903b(r8, r7)
            if (r8 == 0) goto L6d
            byte[] r7 = r7.f6134a
            int r7 = r7.length
            long r7 = (long) r7
            r0.L$0 = r3
            r0.L$1 = r3
            r0.label = r4
            java.lang.Object r6 = discard(r6, r7, r0)
            if (r6 != r1) goto L6a
        L69:
            return r1
        L6a:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L6d:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p007io.ByteReadChannelOperationsKt.skipIfFound(io.ktor.utils.io.ByteReadChannel, gu, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object toByteArray(ByteReadChannel byteReadChannel, Continuation<? super byte[]> continuation) throws Throwable {
        C20781 c20781;
        if (continuation instanceof C20781) {
            c20781 = (C20781) continuation;
            int i = c20781.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20781.label = i - Integer.MIN_VALUE;
            } else {
                c20781 = new C20781(continuation);
            }
        } else {
            c20781 = new C20781(continuation);
        }
        Object buffer = c20781.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20781.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(buffer);
            c20781.label = 1;
            buffer = readBuffer(byteReadChannel, c20781);
            if (buffer == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(buffer);
        }
        return BuffersKt.readBytes$default((C2757rs) buffer, 0, 1, null);
    }

    @InternalAPI
    public static final void rethrowCloseCauseIfNeeded(ByteWriteChannel byteWriteChannel) throws Throwable {
        byteWriteChannel.getClass();
        Throwable closedCause = byteWriteChannel.getClosedCause();
        if (closedCause != null) {
            throw closedCause;
        }
    }

    @InternalAPI
    public static final void rethrowCloseCauseIfNeeded(ByteChannel byteChannel) throws Throwable {
        byteChannel.getClass();
        Throwable closedCause = byteChannel.getClosedCause();
        if (closedCause != null) {
            throw closedCause;
        }
    }

    public static /* synthetic */ void getAvailableForRead$annotations(ByteReadChannel byteReadChannel) {
    }

    public static /* synthetic */ void getAvailableForWrite$annotations(ByteWriteChannel byteWriteChannel) {
    }

    public static final ReaderJob reader(qa0 qa0Var, fa0 fa0Var, boolean z, ba1 ba1Var) {
        qa0Var.getClass();
        fa0Var.getClass();
        ba1Var.getClass();
        return reader(qa0Var, fa0Var, new ByteChannel(false, 1, null), ba1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readBuffer(ByteReadChannel byteReadChannel, Continuation<? super C2757rs> continuation) throws Throwable {
        C20611 c20611;
        C2757rs c2757rs;
        if (continuation instanceof C20611) {
            c20611 = (C20611) continuation;
            int i = c20611.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20611.label = i - Integer.MIN_VALUE;
            } else {
                c20611 = new C20611(continuation);
            }
        } else {
            c20611 = new C20611(continuation);
        }
        Object obj = c20611.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20611.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            c2757rs = new C2757rs();
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C2757rs c2757rs2 = (C2757rs) c20611.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c20611.L$0;
            AbstractC2425a.m6890b(obj);
            c2757rs = c2757rs2;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.isClosedForRead()) {
            c2757rs.mo7530r(byteReadChannel.getReadBuffer());
            c20611.L$0 = byteReadChannel;
            c20611.L$1 = c2757rs;
            c20611.label = 1;
            if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c20611, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Throwable closedCause = byteReadChannel.getClosedCause();
        if (closedCause == null) {
            return c2757rs;
        }
        throw closedCause;
    }

    public static final int readAvailable(ByteReadChannel byteReadChannel, int i, n91 n91Var) {
        byteReadChannel.getClass();
        n91Var.getClass();
        if (i <= 0) {
            C0522cg.m1952l("min should be positive");
            return 0;
        }
        if (i <= 1048576) {
            if (getAvailableForRead(byteReadChannel) < i) {
                return -1;
            }
            return ((Number) n91Var.invoke(byteReadChannel.getReadBuffer().mo4808a())).intValue();
        }
        C0522cg.m1951k(vc4.m10662o(i, "Min(", ") shouldn't be greater than 1048576"));
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readRemaining(ByteReadChannel byteReadChannel, Continuation<? super i44> continuation) throws Throwable {
        C20711 c20711;
        y34 y34VarBytePacketBuilder;
        if (continuation instanceof C20711) {
            c20711 = (C20711) continuation;
            int i = c20711.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20711.label = i - Integer.MIN_VALUE;
            } else {
                c20711 = new C20711(continuation);
            }
        } else {
            c20711 = new C20711(continuation);
        }
        Object obj = c20711.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20711.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            y34VarBytePacketBuilder = BytePacketBuilderKt.BytePacketBuilder();
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            y34 y34Var = (y34) c20711.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c20711.L$0;
            AbstractC2425a.m6890b(obj);
            y34VarBytePacketBuilder = y34Var;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.isClosedForRead()) {
            y34VarBytePacketBuilder.mo7530r(byteReadChannel.getReadBuffer());
            c20711.L$0 = byteReadChannel;
            c20711.L$1 = y34VarBytePacketBuilder;
            c20711.label = 1;
            if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c20711, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        rethrowCloseCauseIfNeeded(byteReadChannel);
        return y34VarBytePacketBuilder.mo7528a();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b A[Catch: all -> 0x00ab, TRY_LEAVE, TryCatch #1 {all -> 0x00ab, blocks: (B:27:0x0075, B:29:0x007b), top: B:54:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:41:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r11, 0, r1, 1, null) == r2) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a8 -> B:20:0x0054). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object copyTo(io.ktor.utils.p007io.ByteReadChannel r16, io.ktor.utils.p007io.ByteWriteChannel r17, kotlin.coroutines.Continuation<? super java.lang.Long> r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p007io.ByteReadChannelOperationsKt.copyTo(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
