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
public final class SharedPreferencesApiRegistrar {
    public static final Companion Companion = new Companion(null);
    private volatile SharedPreferencesApi api;
    private final long engineKey;

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar$clear$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar", m6770f = "Messages.g.kt", m6771l = {439}, m6772m = "clear", m6773v = 2)
    public static final class C17111 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C17111(Continuation<? super C17111> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesApiRegistrar.this.clear(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar$getAll$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar", m6770f = "Messages.g.kt", m6771l = {455}, m6772m = "getAll", m6773v = 2)
    public static final class C17121 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C17121(Continuation<? super C17121> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesApiRegistrar.this.getAll(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar$remove$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar", m6770f = "Messages.g.kt", m6771l = {344}, m6772m = "remove", m6773v = 2)
    public static final class C17131 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C17131(Continuation<? super C17131> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesApiRegistrar.this.remove(null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar$setBool$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar", m6770f = "Messages.g.kt", m6771l = {357}, m6772m = "setBool", m6773v = 2)
    public static final class C17141 extends z80 {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C17141(Continuation<? super C17141> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesApiRegistrar.this.setBool(null, false, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar$setDeprecatedStringList$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar", m6770f = "Messages.g.kt", m6771l = {424}, m6772m = "setDeprecatedStringList", m6773v = 2)
    public static final class C17151 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C17151(Continuation<? super C17151> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesApiRegistrar.this.setDeprecatedStringList(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar$setDouble$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar", m6770f = "Messages.g.kt", m6771l = {396}, m6772m = "setDouble", m6773v = 2)
    public static final class C17161 extends z80 {
        double D$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C17161(Continuation<? super C17161> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesApiRegistrar.this.setDouble(null, 0.0d, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar$setEncodedStringList$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar", m6770f = "Messages.g.kt", m6771l = {409}, m6772m = "setEncodedStringList", m6773v = 2)
    public static final class C17171 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C17171(Continuation<? super C17171> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesApiRegistrar.this.setEncodedStringList(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar$setInt$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar", m6770f = "Messages.g.kt", m6771l = {383}, m6772m = "setInt", m6773v = 2)
    public static final class C17181 extends z80 {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C17181(Continuation<? super C17181> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesApiRegistrar.this.setInt(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar$setString$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesApiRegistrar", m6770f = "Messages.g.kt", m6771l = {370}, m6772m = "setString", m6773v = 2)
    public static final class C17191 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C17191(Continuation<? super C17191> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesApiRegistrar.this.setString(null, null, this);
        }
    }

    private SharedPreferencesApiRegistrar(long j) {
        this.engineKey = j;
    }

    public static final long pigeonEngineKeyOf(SharedPreferencesApiRegistrar sharedPreferencesApiRegistrar) {
        return Companion.pigeonEngineKeyOf(sharedPreferencesApiRegistrar);
    }

    public static final SharedPreferencesApiRegistrar pigeonResolveInstance(long j, long j2, String str) {
        return Companion.pigeonResolveInstance(j, j2, str);
    }

    public static /* synthetic */ void register$default(SharedPreferencesApiRegistrar sharedPreferencesApiRegistrar, SharedPreferencesApi sharedPreferencesApi, FlutterPlugin.FlutterPluginBinding flutterPluginBinding, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "PigeonDefaultClassName32uh4ui3lh445uh4h3l2l455g4y34u";
        }
        sharedPreferencesApiRegistrar.register(sharedPreferencesApi, flutterPluginBinding, str);
    }

    private final void registerWithKey(SharedPreferencesApi sharedPreferencesApi, long j, String str) {
        synchronized (Messages_gKt.getSharedPreferencesApiInstances()) {
            try {
                Map<String, List<SharedPreferencesApiRegistrar>> sharedPreferencesApiInstances = Messages_gKt.getSharedPreferencesApiInstances();
                List<SharedPreferencesApiRegistrar> arrayList = sharedPreferencesApiInstances.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    sharedPreferencesApiInstances.put(str, arrayList);
                }
                List<SharedPreferencesApiRegistrar> list = arrayList;
                Iterator<SharedPreferencesApiRegistrar> it = list.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    SharedPreferencesApiRegistrar next = it.next();
                    if (next.api == sharedPreferencesApi && next.engineKey == j) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i >= 0) {
                    list.add(list.remove(i));
                } else {
                    SharedPreferencesApiRegistrar sharedPreferencesApiRegistrar = new SharedPreferencesApiRegistrar(j);
                    sharedPreferencesApiRegistrar.api = sharedPreferencesApi;
                    list.add(sharedPreferencesApiRegistrar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void unregister$default(SharedPreferencesApiRegistrar sharedPreferencesApiRegistrar, SharedPreferencesApi sharedPreferencesApi, FlutterPlugin.FlutterPluginBinding flutterPluginBinding, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "PigeonDefaultClassName32uh4ui3lh445uh4h3l2l455g4y34u";
        }
        sharedPreferencesApiRegistrar.unregister(sharedPreferencesApi, flutterPluginBinding, str);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009a A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:4:0x0005, B:8:0x0013, B:21:0x0038, B:22:0x0041, B:24:0x0047, B:26:0x0052, B:27:0x0056, B:28:0x0065, B:30:0x006b, B:31:0x007b, B:33:0x008c, B:34:0x0090, B:35:0x0094, B:37:0x009a, B:39:0x00a4, B:41:0x00aa, B:42:0x00b1, B:44:0x00b7, B:45:0x00be, B:11:0x001a, B:12:0x001e, B:14:0x0024, B:16:0x002e), top: B:52:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:4:0x0005, B:8:0x0013, B:21:0x0038, B:22:0x0041, B:24:0x0047, B:26:0x0052, B:27:0x0056, B:28:0x0065, B:30:0x006b, B:31:0x007b, B:33:0x008c, B:34:0x0090, B:35:0x0094, B:37:0x009a, B:39:0x00a4, B:41:0x00aa, B:42:0x00b1, B:44:0x00b7, B:45:0x00be, B:11:0x001a, B:12:0x001e, B:14:0x0024, B:16:0x002e), top: B:52:0x0005 }] */
    private final void unregisterWithKey(SharedPreferencesApi sharedPreferencesApi, long j, String str) {
        Iterator<SharedPreferencesApiRegistrar> it;
        SharedPreferencesApiRegistrar next;
        synchronized (Messages_gKt.getSharedPreferencesApiInstances()) {
            try {
                List<SharedPreferencesApiRegistrar> list = Messages_gKt.getSharedPreferencesApiInstances().get(str);
                if (list == null) {
                    return;
                }
                if (!list.isEmpty()) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            SharedPreferencesApiRegistrar sharedPreferencesApiRegistrar = (SharedPreferencesApiRegistrar) it2.next();
                            if (sharedPreferencesApiRegistrar.api != sharedPreferencesApi || sharedPreferencesApiRegistrar.engineKey != j) {
                            }
                        }
                        it = list.iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            if (next.api != sharedPreferencesApi && next.engineKey == j) {
                                next.api = null;
                                it.remove();
                            }
                        }
                        if (list.isEmpty()) {
                            Messages_gKt.getSharedPreferencesApiInstances().remove(str);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((SharedPreferencesApiRegistrar) obj).api == sharedPreferencesApi) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(Long.valueOf(((SharedPreferencesApiRegistrar) it3.next()).engineKey));
                }
                Long l = (Long) h10.m4379U0(h10.m4386b1(new LinkedHashSet(arrayList2)));
                if (l != null) {
                    j = l.longValue();
                    it = list.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (next.api != sharedPreferencesApi) {
                        }
                    }
                    if (list.isEmpty()) {
                        Messages_gKt.getSharedPreferencesApiInstances().remove(str);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object clear(String str, byte[] bArr, Continuation<? super Boolean> continuation) {
        C17111 c17111;
        if (continuation instanceof C17111) {
            c17111 = (C17111) continuation;
            int i = c17111.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17111.label = i - Integer.MIN_VALUE;
            } else {
                c17111 = new C17111(continuation);
            }
        } else {
            c17111 = new C17111(continuation);
        }
        Object obj = c17111.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17111.label;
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
            SharedPreferencesApi sharedPreferencesApi = this.api;
            if (sharedPreferencesApi == null) {
                throw new FlutterError("unregistered-instance", "SharedPreferencesApi has not been registered.", null, 4, null);
            }
            List<String> list = (List) MessagesPigeonInteropCodec.INSTANCE.decodeArguments(bArr).get(0);
            c17111.L$0 = null;
            c17111.L$1 = null;
            c17111.L$2 = null;
            c17111.L$3 = null;
            c17111.L$4 = null;
            c17111.label = 1;
            Object objClear = sharedPreferencesApi.clear(str, list, c17111);
            return objClear == coroutine_suspended ? coroutine_suspended : objClear;
        } catch (FlutterError e) {
            FlutterError flutterError = new FlutterError(e.getCode(), e.getMessage(), MessagesPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            flutterError.setStackTrace(e.getStackTrace());
            throw flutterError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAll(String str, byte[] bArr, Continuation<? super byte[]> continuation) {
        C17121 c17121;
        MessagesPigeonInteropCodec messagesPigeonInteropCodec;
        if (continuation instanceof C17121) {
            c17121 = (C17121) continuation;
            int i = c17121.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17121.label = i - Integer.MIN_VALUE;
            } else {
                c17121 = new C17121(continuation);
            }
        } else {
            c17121 = new C17121(continuation);
        }
        Object obj = c17121.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17121.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesApi sharedPreferencesApi = this.api;
                if (sharedPreferencesApi == null) {
                    throw new FlutterError("unregistered-instance", "SharedPreferencesApi has not been registered.", null, 4, null);
                }
                MessagesPigeonInteropCodec messagesPigeonInteropCodec2 = MessagesPigeonInteropCodec.INSTANCE;
                List<String> list = (List) messagesPigeonInteropCodec2.decodeArguments(bArr).get(0);
                c17121.L$0 = null;
                c17121.L$1 = null;
                c17121.L$2 = null;
                c17121.L$3 = null;
                c17121.L$4 = null;
                c17121.L$5 = messagesPigeonInteropCodec2;
                c17121.label = 1;
                Object all = sharedPreferencesApi.getAll(str, list, c17121);
                if (all == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = all;
                messagesPigeonInteropCodec = messagesPigeonInteropCodec2;
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                messagesPigeonInteropCodec = (MessagesPigeonInteropCodec) c17121.L$5;
                AbstractC2425a.m6890b(obj);
            }
            return messagesPigeonInteropCodec.encodeOrNull(obj);
        } catch (FlutterError e) {
            FlutterError flutterError = new FlutterError(e.getCode(), e.getMessage(), MessagesPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            flutterError.setStackTrace(e.getStackTrace());
            throw flutterError;
        }
    }

    public final void register(SharedPreferencesApi sharedPreferencesApi, FlutterPlugin.FlutterPluginBinding flutterPluginBinding, String str) {
        sharedPreferencesApi.getClass();
        flutterPluginBinding.getClass();
        str.getClass();
        registerWithKey(sharedPreferencesApi, MessagesPigeonEngineKeys.INSTANCE.keyOf(flutterPluginBinding), str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object remove(String str, Continuation<? super Boolean> continuation) {
        C17131 c17131;
        if (continuation instanceof C17131) {
            c17131 = (C17131) continuation;
            int i = c17131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17131.label = i - Integer.MIN_VALUE;
            } else {
                c17131 = new C17131(continuation);
            }
        } else {
            c17131 = new C17131(continuation);
        }
        Object obj = c17131.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17131.label;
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
            SharedPreferencesApi sharedPreferencesApi = this.api;
            if (sharedPreferencesApi == null) {
                throw new FlutterError("unregistered-instance", "SharedPreferencesApi has not been registered.", null, 4, null);
            }
            c17131.L$0 = null;
            c17131.L$1 = null;
            c17131.label = 1;
            Object objRemove = sharedPreferencesApi.remove(str, c17131);
            return objRemove == coroutine_suspended ? coroutine_suspended : objRemove;
        } catch (FlutterError e) {
            FlutterError flutterError = new FlutterError(e.getCode(), e.getMessage(), MessagesPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            flutterError.setStackTrace(e.getStackTrace());
            throw flutterError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setBool(String str, boolean z, Continuation<? super Boolean> continuation) {
        C17141 c17141;
        if (continuation instanceof C17141) {
            c17141 = (C17141) continuation;
            int i = c17141.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17141.label = i - Integer.MIN_VALUE;
            } else {
                c17141 = new C17141(continuation);
            }
        } else {
            c17141 = new C17141(continuation);
        }
        Object obj = c17141.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17141.label;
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
            SharedPreferencesApi sharedPreferencesApi = this.api;
            if (sharedPreferencesApi == null) {
                throw new FlutterError("unregistered-instance", "SharedPreferencesApi has not been registered.", null, 4, null);
            }
            c17141.L$0 = null;
            c17141.L$1 = null;
            c17141.Z$0 = z;
            c17141.label = 1;
            Object bool = sharedPreferencesApi.setBool(str, z, c17141);
            return bool == coroutine_suspended ? coroutine_suspended : bool;
        } catch (FlutterError e) {
            FlutterError flutterError = new FlutterError(e.getCode(), e.getMessage(), MessagesPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            flutterError.setStackTrace(e.getStackTrace());
            throw flutterError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setDeprecatedStringList(String str, byte[] bArr, Continuation<? super Boolean> continuation) {
        C17151 c17151;
        if (continuation instanceof C17151) {
            c17151 = (C17151) continuation;
            int i = c17151.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17151.label = i - Integer.MIN_VALUE;
            } else {
                c17151 = new C17151(continuation);
            }
        } else {
            c17151 = new C17151(continuation);
        }
        Object obj = c17151.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17151.label;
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
            SharedPreferencesApi sharedPreferencesApi = this.api;
            if (sharedPreferencesApi == null) {
                throw new FlutterError("unregistered-instance", "SharedPreferencesApi has not been registered.", null, 4, null);
            }
            Object obj2 = MessagesPigeonInteropCodec.INSTANCE.decodeArguments(bArr).get(0);
            obj2.getClass();
            c17151.L$0 = null;
            c17151.L$1 = null;
            c17151.L$2 = null;
            c17151.L$3 = null;
            c17151.L$4 = null;
            c17151.label = 1;
            Object deprecatedStringList = sharedPreferencesApi.setDeprecatedStringList(str, (List) obj2, c17151);
            return deprecatedStringList == coroutine_suspended ? coroutine_suspended : deprecatedStringList;
        } catch (FlutterError e) {
            FlutterError flutterError = new FlutterError(e.getCode(), e.getMessage(), MessagesPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            flutterError.setStackTrace(e.getStackTrace());
            throw flutterError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setDouble(String str, double d, Continuation<? super Boolean> continuation) {
        C17161 c17161;
        if (continuation instanceof C17161) {
            c17161 = (C17161) continuation;
            int i = c17161.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17161.label = i - Integer.MIN_VALUE;
            } else {
                c17161 = new C17161(continuation);
            }
        } else {
            c17161 = new C17161(continuation);
        }
        Object obj = c17161.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17161.label;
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
            SharedPreferencesApi sharedPreferencesApi = this.api;
            if (sharedPreferencesApi == null) {
                throw new FlutterError("unregistered-instance", "SharedPreferencesApi has not been registered.", null, 4, null);
            }
            c17161.L$0 = null;
            c17161.L$1 = null;
            c17161.D$0 = d;
            c17161.label = 1;
            Object obj2 = sharedPreferencesApi.setDouble(str, d, c17161);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        } catch (FlutterError e) {
            FlutterError flutterError = new FlutterError(e.getCode(), e.getMessage(), MessagesPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            flutterError.setStackTrace(e.getStackTrace());
            throw flutterError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setEncodedStringList(String str, String str2, Continuation<? super Boolean> continuation) {
        C17171 c17171;
        if (continuation instanceof C17171) {
            c17171 = (C17171) continuation;
            int i = c17171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17171.label = i - Integer.MIN_VALUE;
            } else {
                c17171 = new C17171(continuation);
            }
        } else {
            c17171 = new C17171(continuation);
        }
        Object obj = c17171.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17171.label;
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
            SharedPreferencesApi sharedPreferencesApi = this.api;
            if (sharedPreferencesApi == null) {
                throw new FlutterError("unregistered-instance", "SharedPreferencesApi has not been registered.", null, 4, null);
            }
            c17171.L$0 = null;
            c17171.L$1 = null;
            c17171.L$2 = null;
            c17171.label = 1;
            Object encodedStringList = sharedPreferencesApi.setEncodedStringList(str, str2, c17171);
            return encodedStringList == coroutine_suspended ? coroutine_suspended : encodedStringList;
        } catch (FlutterError e) {
            FlutterError flutterError = new FlutterError(e.getCode(), e.getMessage(), MessagesPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            flutterError.setStackTrace(e.getStackTrace());
            throw flutterError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setInt(String str, long j, Continuation<? super Boolean> continuation) {
        C17181 c17181;
        if (continuation instanceof C17181) {
            c17181 = (C17181) continuation;
            int i = c17181.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17181.label = i - Integer.MIN_VALUE;
            } else {
                c17181 = new C17181(continuation);
            }
        } else {
            c17181 = new C17181(continuation);
        }
        Object obj = c17181.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17181.label;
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
            SharedPreferencesApi sharedPreferencesApi = this.api;
            if (sharedPreferencesApi == null) {
                throw new FlutterError("unregistered-instance", "SharedPreferencesApi has not been registered.", null, 4, null);
            }
            c17181.L$0 = null;
            c17181.L$1 = null;
            c17181.J$0 = j;
            c17181.label = 1;
            Object obj2 = sharedPreferencesApi.setInt(str, j, c17181);
            return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
        } catch (FlutterError e) {
            FlutterError flutterError = new FlutterError(e.getCode(), e.getMessage(), MessagesPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            flutterError.setStackTrace(e.getStackTrace());
            throw flutterError;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setString(String str, String str2, Continuation<? super Boolean> continuation) {
        C17191 c17191;
        if (continuation instanceof C17191) {
            c17191 = (C17191) continuation;
            int i = c17191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17191.label = i - Integer.MIN_VALUE;
            } else {
                c17191 = new C17191(continuation);
            }
        } else {
            c17191 = new C17191(continuation);
        }
        Object obj = c17191.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17191.label;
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
            SharedPreferencesApi sharedPreferencesApi = this.api;
            if (sharedPreferencesApi == null) {
                throw new FlutterError("unregistered-instance", "SharedPreferencesApi has not been registered.", null, 4, null);
            }
            c17191.L$0 = null;
            c17191.L$1 = null;
            c17191.L$2 = null;
            c17191.label = 1;
            Object string = sharedPreferencesApi.setString(str, str2, c17191);
            return string == coroutine_suspended ? coroutine_suspended : string;
        } catch (FlutterError e) {
            FlutterError flutterError = new FlutterError(e.getCode(), e.getMessage(), MessagesPigeonInteropCodec.INSTANCE.encodeOrNull(e.getDetails()));
            flutterError.setStackTrace(e.getStackTrace());
            throw flutterError;
        }
    }

    public final void unregister(SharedPreferencesApi sharedPreferencesApi, FlutterPlugin.FlutterPluginBinding flutterPluginBinding, String str) {
        sharedPreferencesApi.getClass();
        flutterPluginBinding.getClass();
        str.getClass();
        unregisterWithKey(sharedPreferencesApi, MessagesPigeonEngineKeys.INSTANCE.keyOf(flutterPluginBinding), str);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public static /* synthetic */ SharedPreferencesApiRegistrar pigeonResolveInstance$default(Companion companion, long j, long j2, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "PigeonDefaultClassName32uh4ui3lh445uh4h3l2l455g4y34u";
            }
            return companion.pigeonResolveInstance(j, j2, str);
        }

        public final long pigeonEngineKeyOf(SharedPreferencesApiRegistrar sharedPreferencesApiRegistrar) {
            sharedPreferencesApiRegistrar.getClass();
            return sharedPreferencesApiRegistrar.engineKey;
        }

        public final SharedPreferencesApiRegistrar pigeonResolveInstance(long j, long j2, String str) {
            SharedPreferencesApiRegistrar sharedPreferencesApiRegistrar;
            SharedPreferencesApiRegistrar sharedPreferencesApiRegistrarPrevious;
            str.getClass();
            synchronized (Messages_gKt.getSharedPreferencesApiInstances()) {
                try {
                    List<SharedPreferencesApiRegistrar> list = Messages_gKt.getSharedPreferencesApiInstances().get(str);
                    SharedPreferencesApiRegistrar sharedPreferencesApiRegistrar2 = null;
                    if (list == null) {
                        return null;
                    }
                    if (j != Long.MIN_VALUE) {
                        ListIterator<SharedPreferencesApiRegistrar> listIterator = list.listIterator(list.size());
                        do {
                            if (!listIterator.hasPrevious()) {
                                sharedPreferencesApiRegistrarPrevious = null;
                                break;
                            }
                            sharedPreferencesApiRegistrarPrevious = listIterator.previous();
                        } while (sharedPreferencesApiRegistrarPrevious.engineKey != j);
                        sharedPreferencesApiRegistrar = sharedPreferencesApiRegistrarPrevious;
                    } else {
                        sharedPreferencesApiRegistrar = null;
                    }
                    if (j2 != Long.MIN_VALUE) {
                        ListIterator<SharedPreferencesApiRegistrar> listIterator2 = list.listIterator(list.size());
                        while (listIterator2.hasPrevious()) {
                            SharedPreferencesApiRegistrar sharedPreferencesApiRegistrarPrevious2 = listIterator2.previous();
                            if (sharedPreferencesApiRegistrarPrevious2.engineKey == j2) {
                                sharedPreferencesApiRegistrar2 = sharedPreferencesApiRegistrarPrevious2;
                                break;
                            }
                        }
                        sharedPreferencesApiRegistrar2 = sharedPreferencesApiRegistrar2;
                    }
                    if (sharedPreferencesApiRegistrar == null) {
                        sharedPreferencesApiRegistrar = sharedPreferencesApiRegistrar2 == null ? (SharedPreferencesApiRegistrar) h10.m4369K0(list) : sharedPreferencesApiRegistrar2;
                    }
                    return sharedPreferencesApiRegistrar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private Companion() {
        }
    }

    public SharedPreferencesApiRegistrar() {
        this(Long.MIN_VALUE);
    }

    public static /* synthetic */ void register$default(SharedPreferencesApiRegistrar sharedPreferencesApiRegistrar, SharedPreferencesApi sharedPreferencesApi, FlutterEngine flutterEngine, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "PigeonDefaultClassName32uh4ui3lh445uh4h3l2l455g4y34u";
        }
        sharedPreferencesApiRegistrar.register(sharedPreferencesApi, flutterEngine, str);
    }

    public static /* synthetic */ void unregister$default(SharedPreferencesApiRegistrar sharedPreferencesApiRegistrar, SharedPreferencesApi sharedPreferencesApi, FlutterEngine flutterEngine, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "PigeonDefaultClassName32uh4ui3lh445uh4h3l2l455g4y34u";
        }
        sharedPreferencesApiRegistrar.unregister(sharedPreferencesApi, flutterEngine, str);
    }

    public final void register(SharedPreferencesApi sharedPreferencesApi, FlutterEngine flutterEngine, String str) {
        sharedPreferencesApi.getClass();
        flutterEngine.getClass();
        str.getClass();
        registerWithKey(sharedPreferencesApi, MessagesPigeonEngineKeys.INSTANCE.keyOf(flutterEngine), str);
    }

    public final void unregister(SharedPreferencesApi sharedPreferencesApi, FlutterEngine flutterEngine, String str) {
        sharedPreferencesApi.getClass();
        flutterEngine.getClass();
        str.getClass();
        unregisterWithKey(sharedPreferencesApi, MessagesPigeonEngineKeys.INSTANCE.keyOf(flutterEngine), str);
    }
}
