package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class i60 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f6980a;

    /* JADX INFO: renamed from: b */
    public int f6981b;

    /* JADX INFO: renamed from: c */
    public int f6982c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f6983d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ h60 f6984e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i60(String str, h60 h60Var, Continuation<? super i60> continuation) {
        super(1, continuation);
        this.f6983d = str;
        this.f6984e = h60Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new i60(this.f6983d, this.f6984e, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((i60) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0259  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:119:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:18:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a0 A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e9 A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:32:0x0109  */
    /* JADX WARN: Code duplicated, block: B:33:0x010b  */
    /* JADX WARN: Code duplicated, block: B:35:0x010e A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0111 A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0118 A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:39:0x011b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0123 A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0130 A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:48:0x013d A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:51:0x014a A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0157 A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0164 A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0171 A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:63:0x017e A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:66:0x018b A[Catch: vm -> 0x0034, TryCatch #1 {vm -> 0x0034, blocks: (B:16:0x0054, B:19:0x006d, B:22:0x007d, B:24:0x00a0, B:26:0x00a6, B:28:0x00e9, B:30:0x00ef, B:35:0x010e, B:40:0x011c, B:42:0x0123, B:43:0x012c, B:45:0x0130, B:46:0x0139, B:48:0x013d, B:49:0x0146, B:51:0x014a, B:52:0x0153, B:54:0x0157, B:55:0x0160, B:57:0x0164, B:58:0x016d, B:60:0x0171, B:61:0x017a, B:63:0x017e, B:64:0x0187, B:66:0x018b, B:67:0x0190, B:36:0x0111, B:37:0x0117, B:38:0x0118, B:10:0x002e), top: B:122:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0194  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ac A[Catch: vm -> 0x01a3, TryCatch #2 {vm -> 0x01a3, blocks: (B:70:0x0195, B:75:0x01a6, B:77:0x01ac, B:78:0x01bc, B:80:0x01c2, B:81:0x01d2, B:83:0x01d8, B:84:0x01e8, B:86:0x01ee, B:87:0x01fe, B:89:0x0204, B:90:0x0214, B:92:0x021a, B:93:0x022a, B:95:0x0230, B:96:0x0240, B:98:0x024e), top: B:124:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01c2 A[Catch: vm -> 0x01a3, TryCatch #2 {vm -> 0x01a3, blocks: (B:70:0x0195, B:75:0x01a6, B:77:0x01ac, B:78:0x01bc, B:80:0x01c2, B:81:0x01d2, B:83:0x01d8, B:84:0x01e8, B:86:0x01ee, B:87:0x01fe, B:89:0x0204, B:90:0x0214, B:92:0x021a, B:93:0x022a, B:95:0x0230, B:96:0x0240, B:98:0x024e), top: B:124:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01d8 A[Catch: vm -> 0x01a3, TryCatch #2 {vm -> 0x01a3, blocks: (B:70:0x0195, B:75:0x01a6, B:77:0x01ac, B:78:0x01bc, B:80:0x01c2, B:81:0x01d2, B:83:0x01d8, B:84:0x01e8, B:86:0x01ee, B:87:0x01fe, B:89:0x0204, B:90:0x0214, B:92:0x021a, B:93:0x022a, B:95:0x0230, B:96:0x0240, B:98:0x024e), top: B:124:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01ee A[Catch: vm -> 0x01a3, TryCatch #2 {vm -> 0x01a3, blocks: (B:70:0x0195, B:75:0x01a6, B:77:0x01ac, B:78:0x01bc, B:80:0x01c2, B:81:0x01d2, B:83:0x01d8, B:84:0x01e8, B:86:0x01ee, B:87:0x01fe, B:89:0x0204, B:90:0x0214, B:92:0x021a, B:93:0x022a, B:95:0x0230, B:96:0x0240, B:98:0x024e), top: B:124:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0204 A[Catch: vm -> 0x01a3, TryCatch #2 {vm -> 0x01a3, blocks: (B:70:0x0195, B:75:0x01a6, B:77:0x01ac, B:78:0x01bc, B:80:0x01c2, B:81:0x01d2, B:83:0x01d8, B:84:0x01e8, B:86:0x01ee, B:87:0x01fe, B:89:0x0204, B:90:0x0214, B:92:0x021a, B:93:0x022a, B:95:0x0230, B:96:0x0240, B:98:0x024e), top: B:124:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x021a A[Catch: vm -> 0x01a3, TryCatch #2 {vm -> 0x01a3, blocks: (B:70:0x0195, B:75:0x01a6, B:77:0x01ac, B:78:0x01bc, B:80:0x01c2, B:81:0x01d2, B:83:0x01d8, B:84:0x01e8, B:86:0x01ee, B:87:0x01fe, B:89:0x0204, B:90:0x0214, B:92:0x021a, B:93:0x022a, B:95:0x0230, B:96:0x0240, B:98:0x024e), top: B:124:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0230 A[Catch: vm -> 0x01a3, TryCatch #2 {vm -> 0x01a3, blocks: (B:70:0x0195, B:75:0x01a6, B:77:0x01ac, B:78:0x01bc, B:80:0x01c2, B:81:0x01d2, B:83:0x01d8, B:84:0x01e8, B:86:0x01ee, B:87:0x01fe, B:89:0x0204, B:90:0x0214, B:92:0x021a, B:93:0x022a, B:95:0x0230, B:96:0x0240, B:98:0x024e), top: B:124:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x024e A[Catch: vm -> 0x01a3, TRY_LEAVE, TryCatch #2 {vm -> 0x01a3, blocks: (B:70:0x0195, B:75:0x01a6, B:77:0x01ac, B:78:0x01bc, B:80:0x01c2, B:81:0x01d2, B:83:0x01d8, B:84:0x01e8, B:86:0x01ee, B:87:0x01fe, B:89:0x0204, B:90:0x0214, B:92:0x021a, B:93:0x022a, B:95:0x0230, B:96:0x0240, B:98:0x024e), top: B:124:0x0195 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x029a -> B:116:0x02ec). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x02e6 -> B:115:0x02e8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:119:0x02f1
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.AbstractC2620on
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.i60.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
