package io.flutter.plugins.sharedpreferences;

import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.h10;
import p000.j10;
import p000.kh0;
import p000.si0;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SharedPreferencesAsyncApiRegistrar {
    public static final Companion Companion = new Companion(null);
    private volatile SharedPreferencesAsyncApi api;
    private final long engineKey;

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$clear$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {850}, m6772m = "clear", m6773v = 2)
    public static final class C17201 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C17201(Continuation<? super C17201> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.clear(null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$getAll$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {868}, m6772m = "getAll", m6773v = 2)
    public static final class C17211 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C17211(Continuation<? super C17211> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.getAll(null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$getBool$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {767}, m6772m = "getBool", m6773v = 2)
    public static final class C17221 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C17221(Continuation<? super C17221> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.getBool(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$getDouble$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {783}, m6772m = "getDouble", m6773v = 2)
    public static final class C17231 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C17231(Continuation<? super C17231> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.getDouble(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$getInt$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {799}, m6772m = "getInt", m6773v = 2)
    public static final class C17241 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C17241(Continuation<? super C17241> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.getInt(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$getKeys$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {886}, m6772m = "getKeys", m6773v = 2)
    public static final class C17251 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C17251(Continuation<? super C17251> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.getKeys(null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$getPlatformEncodedStringList$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {816}, m6772m = "getPlatformEncodedStringList", m6773v = 2)
    public static final class C17261 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C17261(Continuation<? super C17261> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.getPlatformEncodedStringList(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$getString$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {751}, m6772m = "getString", m6773v = 2)
    public static final class C17271 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C17271(Continuation<? super C17271> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.getString(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$getStringList$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {833}, m6772m = "getStringList", m6773v = 2)
    public static final class C17281 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C17281(Continuation<? super C17281> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.getStringList(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$setBool$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {654}, m6772m = "setBool", m6773v = 2)
    public static final class C17291 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C17291(Continuation<? super C17291> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.setBool(null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$setDeprecatedStringList$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {735}, m6772m = "setDeprecatedStringList", m6773v = 2)
    public static final class C17301 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C17301(Continuation<? super C17301> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.setDeprecatedStringList(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$setDouble$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {702}, m6772m = "setDouble", m6773v = 2)
    public static final class C17311 extends z80 {
        double D$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C17311(Continuation<? super C17311> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.setDouble(null, 0.0d, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$setEncodedStringList$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {718}, m6772m = "setEncodedStringList", m6773v = 2)
    public static final class C17321 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C17321(Continuation<? super C17321> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.setEncodedStringList(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$setInt$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {686}, m6772m = "setInt", m6773v = 2)
    public static final class C17331 extends z80 {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C17331(Continuation<? super C17331> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.setInt(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar$setString$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApiRegistrar", m6770f = "MessagesAsync.g.kt", m6771l = {670}, m6772m = "setString", m6773v = 2)
    public static final class C17341 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C17341(Continuation<? super C17341> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesAsyncApiRegistrar.this.setString(null, null, null, this);
        }
    }

    private SharedPreferencesAsyncApiRegistrar(long j) {
        this.engineKey = j;
    }

    public static final long pigeonEngineKeyOf(SharedPreferencesAsyncApiRegistrar sharedPreferencesAsyncApiRegistrar) {
        return Companion.pigeonEngineKeyOf(sharedPreferencesAsyncApiRegistrar);
    }

    public static final SharedPreferencesAsyncApiRegistrar pigeonResolveInstance(long j, long j2, String str) {
        return Companion.pigeonResolveInstance(j, j2, str);
    }

    public static /* synthetic */ void register$default(SharedPreferencesAsyncApiRegistrar sharedPreferencesAsyncApiRegistrar, SharedPreferencesAsyncApi sharedPreferencesAsyncApi, FlutterPlugin.FlutterPluginBinding flutterPluginBinding, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "PigeonDefaultClassName32uh4ui3lh445uh4h3l2l455g4y34u";
        }
        sharedPreferencesAsyncApiRegistrar.register(sharedPreferencesAsyncApi, flutterPluginBinding, str);
    }

    private final void registerWithKey(SharedPreferencesAsyncApi sharedPreferencesAsyncApi, long j, String str) {
        synchronized (MessagesAsync_gKt.getSharedPreferencesAsyncApiInstances()) {
            try {
                Map<String, List<SharedPreferencesAsyncApiRegistrar>> sharedPreferencesAsyncApiInstances = MessagesAsync_gKt.getSharedPreferencesAsyncApiInstances();
                List<SharedPreferencesAsyncApiRegistrar> arrayList = sharedPreferencesAsyncApiInstances.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    sharedPreferencesAsyncApiInstances.put(str, arrayList);
                }
                List<SharedPreferencesAsyncApiRegistrar> list = arrayList;
                Iterator<SharedPreferencesAsyncApiRegistrar> it = list.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    SharedPreferencesAsyncApiRegistrar next = it.next();
                    if (next.api == sharedPreferencesAsyncApi && next.engineKey == j) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i >= 0) {
                    list.add(list.remove(i));
                } else {
                    SharedPreferencesAsyncApiRegistrar sharedPreferencesAsyncApiRegistrar = new SharedPreferencesAsyncApiRegistrar(j);
                    sharedPreferencesAsyncApiRegistrar.api = sharedPreferencesAsyncApi;
                    list.add(sharedPreferencesAsyncApiRegistrar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void unregister$default(SharedPreferencesAsyncApiRegistrar sharedPreferencesAsyncApiRegistrar, SharedPreferencesAsyncApi sharedPreferencesAsyncApi, FlutterPlugin.FlutterPluginBinding flutterPluginBinding, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "PigeonDefaultClassName32uh4ui3lh445uh4h3l2l455g4y34u";
        }
        sharedPreferencesAsyncApiRegistrar.unregister(sharedPreferencesAsyncApi, flutterPluginBinding, str);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009a A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:4:0x0005, B:8:0x0013, B:21:0x0038, B:22:0x0041, B:24:0x0047, B:26:0x0052, B:27:0x0056, B:28:0x0065, B:30:0x006b, B:31:0x007b, B:33:0x008c, B:34:0x0090, B:35:0x0094, B:37:0x009a, B:39:0x00a4, B:41:0x00aa, B:42:0x00b1, B:44:0x00b7, B:45:0x00be, B:11:0x001a, B:12:0x001e, B:14:0x0024, B:16:0x002e), top: B:52:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:4:0x0005, B:8:0x0013, B:21:0x0038, B:22:0x0041, B:24:0x0047, B:26:0x0052, B:27:0x0056, B:28:0x0065, B:30:0x006b, B:31:0x007b, B:33:0x008c, B:34:0x0090, B:35:0x0094, B:37:0x009a, B:39:0x00a4, B:41:0x00aa, B:42:0x00b1, B:44:0x00b7, B:45:0x00be, B:11:0x001a, B:12:0x001e, B:14:0x0024, B:16:0x002e), top: B:52:0x0005 }] */
    private final void unregisterWithKey(SharedPreferencesAsyncApi sharedPreferencesAsyncApi, long j, String str) {
        Iterator<SharedPreferencesAsyncApiRegistrar> it;
        SharedPreferencesAsyncApiRegistrar next;
        synchronized (MessagesAsync_gKt.getSharedPreferencesAsyncApiInstances()) {
            try {
                List<SharedPreferencesAsyncApiRegistrar> list = MessagesAsync_gKt.getSharedPreferencesAsyncApiInstances().get(str);
                if (list == null) {
                    return;
                }
                if (!list.isEmpty()) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            SharedPreferencesAsyncApiRegistrar sharedPreferencesAsyncApiRegistrar = (SharedPreferencesAsyncApiRegistrar) it2.next();
                            if (sharedPreferencesAsyncApiRegistrar.api != sharedPreferencesAsyncApi || sharedPreferencesAsyncApiRegistrar.engineKey != j) {
                            }
                        }
                        it = list.iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            if (next.api != sharedPreferencesAsyncApi && next.engineKey == j) {
                                next.api = null;
                                it.remove();
                            }
                        }
                        if (list.isEmpty()) {
                            MessagesAsync_gKt.getSharedPreferencesAsyncApiInstances().remove(str);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((SharedPreferencesAsyncApiRegistrar) obj).api == sharedPreferencesAsyncApi) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(Long.valueOf(((SharedPreferencesAsyncApiRegistrar) it3.next()).engineKey));
                }
                Long l = (Long) h10.m4379U0(h10.m4386b1(new LinkedHashSet(arrayList2)));
                if (l != null) {
                    j = l.longValue();
                    it = list.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (next.api != sharedPreferencesAsyncApi) {
                        }
                    }
                    if (list.isEmpty()) {
                        MessagesAsync_gKt.getSharedPreferencesAsyncApiInstances().remove(str);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object clear(byte[] bArr, Continuation<? super Unit> continuation) {
        C17201 c17201;
        if (continuation instanceof C17201) {
            c17201 = (C17201) continuation;
            int i = c17201.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17201.label = i - Integer.MIN_VALUE;
            } else {
                c17201 = new C17201(continuation);
            }
        } else {
            c17201 = new C17201(continuation);
        }
        Object obj = c17201.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17201.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
                if (sharedPreferencesAsyncApi == null) {
                    throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
                }
                List<Object> listDecodeArguments = MessagesAsyncPigeonInteropCodec.INSTANCE.decodeArguments(bArr);
                List<String> list = (List) listDecodeArguments.get(0);
                Object obj2 = listDecodeArguments.get(1);
                obj2.getClass();
                c17201.L$0 = null;
                c17201.L$1 = null;
                c17201.L$2 = null;
                c17201.L$3 = null;
                c17201.L$4 = null;
                c17201.label = 1;
                if (sharedPreferencesAsyncApi.clear(list, (SharedPreferencesPigeonOptions) obj2, c17201) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAll(byte[] bArr, Continuation<? super byte[]> continuation) {
        C17211 c17211;
        MessagesAsyncPigeonInteropCodec messagesAsyncPigeonInteropCodec;
        if (continuation instanceof C17211) {
            c17211 = (C17211) continuation;
            int i = c17211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17211.label = i - Integer.MIN_VALUE;
            } else {
                c17211 = new C17211(continuation);
            }
        } else {
            c17211 = new C17211(continuation);
        }
        Object obj = c17211.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17211.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
                if (sharedPreferencesAsyncApi == null) {
                    throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
                }
                MessagesAsyncPigeonInteropCodec messagesAsyncPigeonInteropCodec2 = MessagesAsyncPigeonInteropCodec.INSTANCE;
                List<Object> listDecodeArguments = messagesAsyncPigeonInteropCodec2.decodeArguments(bArr);
                List<String> list = (List) listDecodeArguments.get(0);
                Object obj2 = listDecodeArguments.get(1);
                obj2.getClass();
                c17211.L$0 = null;
                c17211.L$1 = null;
                c17211.L$2 = null;
                c17211.L$3 = null;
                c17211.L$4 = null;
                c17211.L$5 = messagesAsyncPigeonInteropCodec2;
                c17211.label = 1;
                Object all = sharedPreferencesAsyncApi.getAll(list, (SharedPreferencesPigeonOptions) obj2, c17211);
                if (all == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = all;
                messagesAsyncPigeonInteropCodec = messagesAsyncPigeonInteropCodec2;
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                messagesAsyncPigeonInteropCodec = (MessagesAsyncPigeonInteropCodec) c17211.L$5;
                AbstractC2425a.m6890b(obj);
            }
            return messagesAsyncPigeonInteropCodec.encodeOrNull(obj);
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getBool(String str, byte[] bArr, Continuation<? super Boolean> continuation) {
        C17221 c17221;
        if (continuation instanceof C17221) {
            c17221 = (C17221) continuation;
            int i = c17221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17221.label = i - Integer.MIN_VALUE;
            } else {
                c17221 = new C17221(continuation);
            }
        } else {
            c17221 = new C17221(continuation);
        }
        Object obj = c17221.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17221.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
            if (sharedPreferencesAsyncApi == null) {
                throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
            }
            Object obj2 = MessagesAsyncPigeonInteropCodec.INSTANCE.decodeArguments(bArr).get(0);
            obj2.getClass();
            c17221.L$0 = null;
            c17221.L$1 = null;
            c17221.L$2 = null;
            c17221.L$3 = null;
            c17221.L$4 = null;
            c17221.label = 1;
            Object bool = sharedPreferencesAsyncApi.getBool(str, (SharedPreferencesPigeonOptions) obj2, c17221);
            return bool == coroutine_suspended ? coroutine_suspended : bool;
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getDouble(String str, byte[] bArr, Continuation<? super Double> continuation) {
        C17231 c17231;
        if (continuation instanceof C17231) {
            c17231 = (C17231) continuation;
            int i = c17231.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17231.label = i - Integer.MIN_VALUE;
            } else {
                c17231 = new C17231(continuation);
            }
        } else {
            c17231 = new C17231(continuation);
        }
        Object obj = c17231.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17231.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
            if (sharedPreferencesAsyncApi == null) {
                throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
            }
            Object obj2 = MessagesAsyncPigeonInteropCodec.INSTANCE.decodeArguments(bArr).get(0);
            obj2.getClass();
            c17231.L$0 = null;
            c17231.L$1 = null;
            c17231.L$2 = null;
            c17231.L$3 = null;
            c17231.L$4 = null;
            c17231.label = 1;
            Object obj3 = sharedPreferencesAsyncApi.getDouble(str, (SharedPreferencesPigeonOptions) obj2, c17231);
            return obj3 == coroutine_suspended ? coroutine_suspended : obj3;
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getInt(String str, byte[] bArr, Continuation<? super Long> continuation) {
        C17241 c17241;
        if (continuation instanceof C17241) {
            c17241 = (C17241) continuation;
            int i = c17241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17241.label = i - Integer.MIN_VALUE;
            } else {
                c17241 = new C17241(continuation);
            }
        } else {
            c17241 = new C17241(continuation);
        }
        Object obj = c17241.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17241.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
            if (sharedPreferencesAsyncApi == null) {
                throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
            }
            Object obj2 = MessagesAsyncPigeonInteropCodec.INSTANCE.decodeArguments(bArr).get(0);
            obj2.getClass();
            c17241.L$0 = null;
            c17241.L$1 = null;
            c17241.L$2 = null;
            c17241.L$3 = null;
            c17241.L$4 = null;
            c17241.label = 1;
            Object obj3 = sharedPreferencesAsyncApi.getInt(str, (SharedPreferencesPigeonOptions) obj2, c17241);
            return obj3 == coroutine_suspended ? coroutine_suspended : obj3;
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getKeys(byte[] bArr, Continuation<? super byte[]> continuation) {
        C17251 c17251;
        MessagesAsyncPigeonInteropCodec messagesAsyncPigeonInteropCodec;
        if (continuation instanceof C17251) {
            c17251 = (C17251) continuation;
            int i = c17251.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17251.label = i - Integer.MIN_VALUE;
            } else {
                c17251 = new C17251(continuation);
            }
        } else {
            c17251 = new C17251(continuation);
        }
        Object obj = c17251.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17251.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
                if (sharedPreferencesAsyncApi == null) {
                    throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
                }
                MessagesAsyncPigeonInteropCodec messagesAsyncPigeonInteropCodec2 = MessagesAsyncPigeonInteropCodec.INSTANCE;
                List<Object> listDecodeArguments = messagesAsyncPigeonInteropCodec2.decodeArguments(bArr);
                List<String> list = (List) listDecodeArguments.get(0);
                Object obj2 = listDecodeArguments.get(1);
                obj2.getClass();
                c17251.L$0 = null;
                c17251.L$1 = null;
                c17251.L$2 = null;
                c17251.L$3 = null;
                c17251.L$4 = null;
                c17251.L$5 = messagesAsyncPigeonInteropCodec2;
                c17251.label = 1;
                Object keys = sharedPreferencesAsyncApi.getKeys(list, (SharedPreferencesPigeonOptions) obj2, c17251);
                if (keys == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = keys;
                messagesAsyncPigeonInteropCodec = messagesAsyncPigeonInteropCodec2;
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                messagesAsyncPigeonInteropCodec = (MessagesAsyncPigeonInteropCodec) c17251.L$5;
                AbstractC2425a.m6890b(obj);
            }
            return messagesAsyncPigeonInteropCodec.encodeOrNull(obj);
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPlatformEncodedStringList(String str, byte[] bArr, Continuation<? super byte[]> continuation) {
        C17261 c17261;
        MessagesAsyncPigeonInteropCodec messagesAsyncPigeonInteropCodec;
        if (continuation instanceof C17261) {
            c17261 = (C17261) continuation;
            int i = c17261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17261.label = i - Integer.MIN_VALUE;
            } else {
                c17261 = new C17261(continuation);
            }
        } else {
            c17261 = new C17261(continuation);
        }
        Object obj = c17261.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17261.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
                if (sharedPreferencesAsyncApi == null) {
                    throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
                }
                MessagesAsyncPigeonInteropCodec messagesAsyncPigeonInteropCodec2 = MessagesAsyncPigeonInteropCodec.INSTANCE;
                Object obj2 = messagesAsyncPigeonInteropCodec2.decodeArguments(bArr).get(0);
                obj2.getClass();
                c17261.L$0 = null;
                c17261.L$1 = null;
                c17261.L$2 = null;
                c17261.L$3 = null;
                c17261.L$4 = null;
                c17261.L$5 = messagesAsyncPigeonInteropCodec2;
                c17261.label = 1;
                Object platformEncodedStringList = sharedPreferencesAsyncApi.getPlatformEncodedStringList(str, (SharedPreferencesPigeonOptions) obj2, c17261);
                if (platformEncodedStringList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = platformEncodedStringList;
                messagesAsyncPigeonInteropCodec = messagesAsyncPigeonInteropCodec2;
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                messagesAsyncPigeonInteropCodec = (MessagesAsyncPigeonInteropCodec) c17261.L$5;
                AbstractC2425a.m6890b(obj);
            }
            return messagesAsyncPigeonInteropCodec.encodeOrNull(obj);
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getString(String str, byte[] bArr, Continuation<? super String> continuation) {
        C17271 c17271;
        if (continuation instanceof C17271) {
            c17271 = (C17271) continuation;
            int i = c17271.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17271.label = i - Integer.MIN_VALUE;
            } else {
                c17271 = new C17271(continuation);
            }
        } else {
            c17271 = new C17271(continuation);
        }
        Object obj = c17271.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17271.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
            if (sharedPreferencesAsyncApi == null) {
                throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
            }
            Object obj2 = MessagesAsyncPigeonInteropCodec.INSTANCE.decodeArguments(bArr).get(0);
            obj2.getClass();
            c17271.L$0 = null;
            c17271.L$1 = null;
            c17271.L$2 = null;
            c17271.L$3 = null;
            c17271.L$4 = null;
            c17271.label = 1;
            Object string = sharedPreferencesAsyncApi.getString(str, (SharedPreferencesPigeonOptions) obj2, c17271);
            return string == coroutine_suspended ? coroutine_suspended : string;
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getStringList(String str, byte[] bArr, Continuation<? super byte[]> continuation) {
        C17281 c17281;
        MessagesAsyncPigeonInteropCodec messagesAsyncPigeonInteropCodec;
        if (continuation instanceof C17281) {
            c17281 = (C17281) continuation;
            int i = c17281.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17281.label = i - Integer.MIN_VALUE;
            } else {
                c17281 = new C17281(continuation);
            }
        } else {
            c17281 = new C17281(continuation);
        }
        Object obj = c17281.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17281.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
                if (sharedPreferencesAsyncApi == null) {
                    throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
                }
                MessagesAsyncPigeonInteropCodec messagesAsyncPigeonInteropCodec2 = MessagesAsyncPigeonInteropCodec.INSTANCE;
                Object obj2 = messagesAsyncPigeonInteropCodec2.decodeArguments(bArr).get(0);
                obj2.getClass();
                c17281.L$0 = null;
                c17281.L$1 = null;
                c17281.L$2 = null;
                c17281.L$3 = null;
                c17281.L$4 = null;
                c17281.L$5 = messagesAsyncPigeonInteropCodec2;
                c17281.label = 1;
                Object stringList = sharedPreferencesAsyncApi.getStringList(str, (SharedPreferencesPigeonOptions) obj2, c17281);
                if (stringList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = stringList;
                messagesAsyncPigeonInteropCodec = messagesAsyncPigeonInteropCodec2;
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                messagesAsyncPigeonInteropCodec = (MessagesAsyncPigeonInteropCodec) c17281.L$5;
                AbstractC2425a.m6890b(obj);
            }
            return messagesAsyncPigeonInteropCodec.encodeOrNull(obj);
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    public final void register(SharedPreferencesAsyncApi sharedPreferencesAsyncApi, FlutterPlugin.FlutterPluginBinding flutterPluginBinding, String str) {
        sharedPreferencesAsyncApi.getClass();
        flutterPluginBinding.getClass();
        str.getClass();
        registerWithKey(sharedPreferencesAsyncApi, MessagesAsyncPigeonEngineKeys.INSTANCE.keyOf(flutterPluginBinding), str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setBool(String str, boolean z, byte[] bArr, Continuation<? super Unit> continuation) {
        C17291 c17291;
        if (continuation instanceof C17291) {
            c17291 = (C17291) continuation;
            int i = c17291.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17291.label = i - Integer.MIN_VALUE;
            } else {
                c17291 = new C17291(continuation);
            }
        } else {
            c17291 = new C17291(continuation);
        }
        Object obj = c17291.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17291.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
                if (sharedPreferencesAsyncApi == null) {
                    throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
                }
                Object obj2 = MessagesAsyncPigeonInteropCodec.INSTANCE.decodeArguments(bArr).get(0);
                obj2.getClass();
                c17291.L$0 = null;
                c17291.L$1 = null;
                c17291.L$2 = null;
                c17291.L$3 = null;
                c17291.L$4 = null;
                c17291.Z$0 = z;
                c17291.label = 1;
                if (sharedPreferencesAsyncApi.setBool(str, z, (SharedPreferencesPigeonOptions) obj2, c17291) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setDeprecatedStringList(String str, byte[] bArr, Continuation<? super Unit> continuation) {
        C17301 c17301;
        if (continuation instanceof C17301) {
            c17301 = (C17301) continuation;
            int i = c17301.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17301.label = i - Integer.MIN_VALUE;
            } else {
                c17301 = new C17301(continuation);
            }
        } else {
            c17301 = new C17301(continuation);
        }
        Object obj = c17301.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17301.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
                if (sharedPreferencesAsyncApi == null) {
                    throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
                }
                List<Object> listDecodeArguments = MessagesAsyncPigeonInteropCodec.INSTANCE.decodeArguments(bArr);
                Object obj2 = listDecodeArguments.get(0);
                obj2.getClass();
                Object obj3 = listDecodeArguments.get(1);
                obj3.getClass();
                c17301.L$0 = null;
                c17301.L$1 = null;
                c17301.L$2 = null;
                c17301.L$3 = null;
                c17301.L$4 = null;
                c17301.L$5 = null;
                c17301.label = 1;
                if (sharedPreferencesAsyncApi.setDeprecatedStringList(str, (List) obj2, (SharedPreferencesPigeonOptions) obj3, c17301) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object setDouble(String str, double d, byte[] bArr, Continuation<? super Unit> continuation) {
        C17311 c17311;
        if (continuation instanceof C17311) {
            c17311 = (C17311) continuation;
            int i = c17311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17311.label = i - Integer.MIN_VALUE;
            } else {
                c17311 = new C17311(continuation);
            }
        } else {
            c17311 = new C17311(continuation);
        }
        C17311 c17312 = c17311;
        Object obj = c17312.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17312.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
                if (sharedPreferencesAsyncApi == null) {
                    throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
                }
                Object obj2 = MessagesAsyncPigeonInteropCodec.INSTANCE.decodeArguments(bArr).get(0);
                obj2.getClass();
                c17312.L$0 = null;
                c17312.L$1 = null;
                c17312.L$2 = null;
                c17312.L$3 = null;
                c17312.L$4 = null;
                c17312.D$0 = d;
                c17312.label = 1;
                if (sharedPreferencesAsyncApi.setDouble(str, d, (SharedPreferencesPigeonOptions) obj2, c17312) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setEncodedStringList(String str, String str2, byte[] bArr, Continuation<? super Unit> continuation) {
        C17321 c17321;
        if (continuation instanceof C17321) {
            c17321 = (C17321) continuation;
            int i = c17321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17321.label = i - Integer.MIN_VALUE;
            } else {
                c17321 = new C17321(continuation);
            }
        } else {
            c17321 = new C17321(continuation);
        }
        Object obj = c17321.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17321.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
                if (sharedPreferencesAsyncApi == null) {
                    throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
                }
                Object obj2 = MessagesAsyncPigeonInteropCodec.INSTANCE.decodeArguments(bArr).get(0);
                obj2.getClass();
                c17321.L$0 = null;
                c17321.L$1 = null;
                c17321.L$2 = null;
                c17321.L$3 = null;
                c17321.L$4 = null;
                c17321.L$5 = null;
                c17321.label = 1;
                if (sharedPreferencesAsyncApi.setEncodedStringList(str, str2, (SharedPreferencesPigeonOptions) obj2, c17321) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object setInt(String str, long j, byte[] bArr, Continuation<? super Unit> continuation) {
        C17331 c17331;
        if (continuation instanceof C17331) {
            c17331 = (C17331) continuation;
            int i = c17331.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17331.label = i - Integer.MIN_VALUE;
            } else {
                c17331 = new C17331(continuation);
            }
        } else {
            c17331 = new C17331(continuation);
        }
        C17331 c17332 = c17331;
        Object obj = c17332.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17332.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
                if (sharedPreferencesAsyncApi == null) {
                    throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
                }
                Object obj2 = MessagesAsyncPigeonInteropCodec.INSTANCE.decodeArguments(bArr).get(0);
                obj2.getClass();
                c17332.L$0 = null;
                c17332.L$1 = null;
                c17332.L$2 = null;
                c17332.L$3 = null;
                c17332.L$4 = null;
                c17332.J$0 = j;
                c17332.label = 1;
                if (sharedPreferencesAsyncApi.setInt(str, j, (SharedPreferencesPigeonOptions) obj2, c17332) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setString(String str, String str2, byte[] bArr, Continuation<? super Unit> continuation) {
        C17341 c17341;
        if (continuation instanceof C17341) {
            c17341 = (C17341) continuation;
            int i = c17341.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17341.label = i - Integer.MIN_VALUE;
            } else {
                c17341 = new C17341(continuation);
            }
        } else {
            c17341 = new C17341(continuation);
        }
        Object obj = c17341.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17341.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesAsyncApi sharedPreferencesAsyncApi = this.api;
                if (sharedPreferencesAsyncApi == null) {
                    throw new SharedPreferencesError("unregistered-instance", "SharedPreferencesAsyncApi has not been registered.", null, 4, null);
                }
                Object obj2 = MessagesAsyncPigeonInteropCodec.INSTANCE.decodeArguments(bArr).get(0);
                obj2.getClass();
                c17341.L$0 = null;
                c17341.L$1 = null;
                c17341.L$2 = null;
                c17341.L$3 = null;
                c17341.L$4 = null;
                c17341.L$5 = null;
                c17341.label = 1;
                if (sharedPreferencesAsyncApi.setString(str, str2, (SharedPreferencesPigeonOptions) obj2, c17341) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        } catch (SharedPreferencesError e) {
            SharedPreferencesError sharedPreferencesError = new SharedPreferencesError(e.getCode(), e.getMessage(), MessagesAsyncPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            sharedPreferencesError.setStackTrace(e.getStackTrace());
            throw sharedPreferencesError;
        }
    }

    public final void unregister(SharedPreferencesAsyncApi sharedPreferencesAsyncApi, FlutterPlugin.FlutterPluginBinding flutterPluginBinding, String str) {
        sharedPreferencesAsyncApi.getClass();
        flutterPluginBinding.getClass();
        str.getClass();
        unregisterWithKey(sharedPreferencesAsyncApi, MessagesAsyncPigeonEngineKeys.INSTANCE.keyOf(flutterPluginBinding), str);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public static /* synthetic */ SharedPreferencesAsyncApiRegistrar pigeonResolveInstance$default(Companion companion, long j, long j2, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "PigeonDefaultClassName32uh4ui3lh445uh4h3l2l455g4y34u";
            }
            return companion.pigeonResolveInstance(j, j2, str);
        }

        public final long pigeonEngineKeyOf(SharedPreferencesAsyncApiRegistrar sharedPreferencesAsyncApiRegistrar) {
            sharedPreferencesAsyncApiRegistrar.getClass();
            return sharedPreferencesAsyncApiRegistrar.engineKey;
        }

        public final SharedPreferencesAsyncApiRegistrar pigeonResolveInstance(long j, long j2, String str) {
            SharedPreferencesAsyncApiRegistrar sharedPreferencesAsyncApiRegistrar;
            SharedPreferencesAsyncApiRegistrar sharedPreferencesAsyncApiRegistrarPrevious;
            str.getClass();
            synchronized (MessagesAsync_gKt.getSharedPreferencesAsyncApiInstances()) {
                try {
                    List<SharedPreferencesAsyncApiRegistrar> list = MessagesAsync_gKt.getSharedPreferencesAsyncApiInstances().get(str);
                    SharedPreferencesAsyncApiRegistrar sharedPreferencesAsyncApiRegistrar2 = null;
                    if (list == null) {
                        return null;
                    }
                    if (j != Long.MIN_VALUE) {
                        ListIterator<SharedPreferencesAsyncApiRegistrar> listIterator = list.listIterator(list.size());
                        do {
                            if (!listIterator.hasPrevious()) {
                                sharedPreferencesAsyncApiRegistrarPrevious = null;
                                break;
                            }
                            sharedPreferencesAsyncApiRegistrarPrevious = listIterator.previous();
                        } while (sharedPreferencesAsyncApiRegistrarPrevious.engineKey != j);
                        sharedPreferencesAsyncApiRegistrar = sharedPreferencesAsyncApiRegistrarPrevious;
                    } else {
                        sharedPreferencesAsyncApiRegistrar = null;
                    }
                    if (j2 != Long.MIN_VALUE) {
                        ListIterator<SharedPreferencesAsyncApiRegistrar> listIterator2 = list.listIterator(list.size());
                        while (listIterator2.hasPrevious()) {
                            SharedPreferencesAsyncApiRegistrar sharedPreferencesAsyncApiRegistrarPrevious2 = listIterator2.previous();
                            if (sharedPreferencesAsyncApiRegistrarPrevious2.engineKey == j2) {
                                sharedPreferencesAsyncApiRegistrar2 = sharedPreferencesAsyncApiRegistrarPrevious2;
                                break;
                            }
                        }
                        sharedPreferencesAsyncApiRegistrar2 = sharedPreferencesAsyncApiRegistrar2;
                    }
                    if (sharedPreferencesAsyncApiRegistrar == null) {
                        sharedPreferencesAsyncApiRegistrar = sharedPreferencesAsyncApiRegistrar2 == null ? (SharedPreferencesAsyncApiRegistrar) h10.m4369K0(list) : sharedPreferencesAsyncApiRegistrar2;
                    }
                    return sharedPreferencesAsyncApiRegistrar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private Companion() {
        }
    }

    public SharedPreferencesAsyncApiRegistrar() {
        this(Long.MIN_VALUE);
    }

    public static /* synthetic */ void register$default(SharedPreferencesAsyncApiRegistrar sharedPreferencesAsyncApiRegistrar, SharedPreferencesAsyncApi sharedPreferencesAsyncApi, FlutterEngine flutterEngine, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "PigeonDefaultClassName32uh4ui3lh445uh4h3l2l455g4y34u";
        }
        sharedPreferencesAsyncApiRegistrar.register(sharedPreferencesAsyncApi, flutterEngine, str);
    }

    public static /* synthetic */ void unregister$default(SharedPreferencesAsyncApiRegistrar sharedPreferencesAsyncApiRegistrar, SharedPreferencesAsyncApi sharedPreferencesAsyncApi, FlutterEngine flutterEngine, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "PigeonDefaultClassName32uh4ui3lh445uh4h3l2l455g4y34u";
        }
        sharedPreferencesAsyncApiRegistrar.unregister(sharedPreferencesAsyncApi, flutterEngine, str);
    }

    public final void register(SharedPreferencesAsyncApi sharedPreferencesAsyncApi, FlutterEngine flutterEngine, String str) {
        sharedPreferencesAsyncApi.getClass();
        flutterEngine.getClass();
        str.getClass();
        registerWithKey(sharedPreferencesAsyncApi, MessagesAsyncPigeonEngineKeys.INSTANCE.keyOf(flutterEngine), str);
    }

    public final void unregister(SharedPreferencesAsyncApi sharedPreferencesAsyncApi, FlutterEngine flutterEngine, String str) {
        sharedPreferencesAsyncApi.getClass();
        flutterEngine.getClass();
        str.getClass();
        unregisterWithKey(sharedPreferencesAsyncApi, MessagesAsyncPigeonEngineKeys.INSTANCE.keyOf(flutterEngine), str);
    }
}
