package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KFunction;
import kotlin.reflect.json.internal.AbstractJsonLexerKt;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.InlineList;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectClause1Impl;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectClause2Impl;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;
import reactor.util.concurrent.Queues;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bY\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0004ø\u0001ù\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00028\u0000H\u0090@¢\u0006\u0004\b\u0013\u0010\rJ\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\u000b\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0015\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\u0012H\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0096@¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0004¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010(\u001a\u00020$H\u0000¢\u0006\u0004\b)\u0010'J%\u0010.\u001a\u00020\u00062\n\u0010,\u001a\u0006\u0012\u0002\b\u00030+2\b\u0010\u000b\u001a\u0004\u0018\u00010-H\u0014¢\u0006\u0004\b.\u0010/J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0096\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0014¢\u0006\u0004\b3\u0010\u001bJ\u0019\u00106\u001a\u00020\u00122\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00122\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b8\u00107J\r\u00108\u001a\u00020\u0006¢\u0006\u0004\b8\u0010\u001bJ\u001d\u00108\u001a\u00020\u00062\u000e\u00105\u001a\n\u0018\u000109j\u0004\u0018\u0001`:¢\u0006\u0004\b8\u0010;J\u0019\u0010=\u001a\u00020\u00122\b\u00105\u001a\u0004\u0018\u000104H\u0010¢\u0006\u0004\b<\u00107J!\u0010>\u001a\u00020\u00122\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00108\u001a\u00020\u0012H\u0014¢\u0006\u0004\b>\u0010?J4\u0010C\u001a\u00020\u00062#\u0010B\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u000104¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(5\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u00020\u0012H\u0000¢\u0006\u0004\bE\u0010\u0018J\u000f\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010K\u001a\u00020GH\u0000¢\u0006\u0004\bJ\u0010IJ\r\u0010L\u001a\u00020\u0006¢\u0006\u0004\bL\u0010\u001bJ\u0018\u0010M\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0082@¢\u0006\u0004\bM\u0010\rJ6\u0010R\u001a\u00020\u00062\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0006\u0010P\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010Q\u001a\u00020$H\u0082@¢\u0006\u0004\bR\u0010SJ)\u0010U\u001a\u00020\u0006*\u00020T2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0006\u0010P\u001a\u00020\u0003H\u0002¢\u0006\u0004\bU\u0010VJ%\u0010Y\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00060WH\u0002¢\u0006\u0004\bY\u0010ZJG\u0010]\u001a\u00020\u00032\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0006\u0010P\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010Q\u001a\u00020$2\b\u0010[\u001a\u0004\u0018\u00010-2\u0006\u0010\\\u001a\u00020\u0012H\u0002¢\u0006\u0004\b]\u0010^JG\u0010_\u001a\u00020\u00032\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0006\u0010P\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010Q\u001a\u00020$2\b\u0010[\u001a\u0004\u0018\u00010-2\u0006\u0010\\\u001a\u00020\u0012H\u0002¢\u0006\u0004\b_\u0010^J\u0017\u0010a\u001a\u00020\u00122\u0006\u0010`\u001a\u00020$H\u0003¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020\u00122\u0006\u0010c\u001a\u00020$H\u0002¢\u0006\u0004\bd\u0010bJ\u001b\u0010e\u001a\u00020\u0012*\u00020-2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\be\u0010fJ.\u0010h\u001a\u00028\u00002\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0006\u0010P\u001a\u00020\u00032\u0006\u0010g\u001a\u00020$H\u0082@¢\u0006\u0004\bh\u0010iJ)\u0010j\u001a\u00020\u0006*\u00020T2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0006\u0010P\u001a\u00020\u0003H\u0002¢\u0006\u0004\bj\u0010VJ\u001d\u0010k\u001a\u00020\u00062\f\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00000WH\u0002¢\u0006\u0004\bk\u0010lJ4\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0006\u0010P\u001a\u00020\u00032\u0006\u0010g\u001a\u00020$H\u0082@¢\u0006\u0004\bm\u0010iJ#\u0010n\u001a\u00020\u00062\u0012\u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0WH\u0002¢\u0006\u0004\bn\u0010lJ9\u0010o\u001a\u0004\u0018\u00010-2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0006\u0010P\u001a\u00020\u00032\u0006\u0010g\u001a\u00020$2\b\u0010[\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\bo\u0010pJ9\u0010q\u001a\u0004\u0018\u00010-2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0006\u0010P\u001a\u00020\u00032\u0006\u0010g\u001a\u00020$2\b\u0010[\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\bq\u0010pJ)\u0010r\u001a\u00020\u0012*\u00020-2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0006\u0010P\u001a\u00020\u0003H\u0002¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u0006H\u0002¢\u0006\u0004\bt\u0010\u001bJ-\u0010v\u001a\u00020\u00122\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0006\u0010P\u001a\u00020\u00032\u0006\u0010u\u001a\u00020$H\u0002¢\u0006\u0004\bv\u0010wJ-\u0010x\u001a\u00020\u00122\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0006\u0010P\u001a\u00020\u00032\u0006\u0010u\u001a\u00020$H\u0002¢\u0006\u0004\bx\u0010wJ\u0019\u0010z\u001a\u00020\u00062\b\b\u0002\u0010y\u001a\u00020$H\u0002¢\u0006\u0004\bz\u0010'J#\u0010{\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\n\u0010,\u001a\u0006\u0012\u0002\b\u00030+H\u0002¢\u0006\u0004\b{\u0010|J&\u0010\u007f\u001a\u0004\u0018\u00010-2\b\u0010}\u001a\u0004\u0018\u00010-2\b\u0010~\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J'\u0010\u0081\u0001\u001a\u00020\u00062\n\u0010,\u001a\u0006\u0012\u0002\b\u00030+2\b\u0010}\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0005\b\u0081\u0001\u0010/J\u001e\u0010\u0082\u0001\u001a\u00020\u00062\n\u0010,\u001a\u0006\u0012\u0002\b\u00030+H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J(\u0010\u0084\u0001\u001a\u0004\u0018\u00010-2\b\u0010}\u001a\u0004\u0018\u00010-2\b\u0010~\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0080\u0001J(\u0010\u0085\u0001\u001a\u0004\u0018\u00010-2\b\u0010}\u001a\u0004\u0018\u00010-2\b\u0010~\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0080\u0001J(\u0010\u0086\u0001\u001a\u0004\u0018\u00010-2\b\u0010}\u001a\u0004\u0018\u00010-2\b\u0010~\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0080\u0001J\u000f\u0010\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0001\u0010\u001bJ\u0011\u0010\u0087\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0087\u0001\u0010\u001bJ\u0011\u0010\u0088\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u001bJ\u0011\u0010\u0089\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u001bJ\u0011\u0010\u008a\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u001bJ!\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0007\u0010\u008b\u0001\u001a\u00020$H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001a\u0010\u008e\u0001\u001a\u00020\u00062\u0007\u0010\u008b\u0001\u001a\u00020$H\u0002¢\u0006\u0005\b\u008e\u0001\u0010'J\u0018\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000NH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J!\u0010\u0092\u0001\u001a\u00020$2\r\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000NH\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J!\u0010\u0094\u0001\u001a\u00020\u00062\r\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000NH\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J*\u0010\u0097\u0001\u001a\u00020\u00062\r\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0007\u0010\u0096\u0001\u001a\u00020$H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0016\u0010\u0099\u0001\u001a\u00020\u0006*\u00020TH\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0016\u0010\u009b\u0001\u001a\u00020\u0006*\u00020TH\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009a\u0001J\u001f\u0010\u009d\u0001\u001a\u00020\u0006*\u00020T2\u0007\u0010\u009c\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J$\u0010¡\u0001\u001a\u00020\u00122\u0007\u0010\u009f\u0001\u001a\u00020$2\u0007\u0010 \u0001\u001a\u00020\u0012H\u0002¢\u0006\u0006\b¡\u0001\u0010¢\u0001J/\u0010£\u0001\u001a\u00020\u00122\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0006\u0010P\u001a\u00020\u00032\u0006\u0010(\u001a\u00020$H\u0002¢\u0006\u0005\b£\u0001\u0010wJ2\u0010¦\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010N2\u0007\u0010¤\u0001\u001a\u00020$2\r\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000NH\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J2\u0010¨\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010N2\u0007\u0010¤\u0001\u001a\u00020$2\r\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000NH\u0002¢\u0006\u0006\b¨\u0001\u0010§\u0001J;\u0010ª\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010N2\u0007\u0010¤\u0001\u001a\u00020$2\r\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000N2\u0007\u0010©\u0001\u001a\u00020$H\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001J*\u0010¬\u0001\u001a\u00020\u00062\u0007\u0010¤\u0001\u001a\u00020$2\r\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000NH\u0002¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001a\u0010¯\u0001\u001a\u00020\u00062\u0007\u0010®\u0001\u001a\u00020$H\u0002¢\u0006\u0005\b¯\u0001\u0010'J\u001a\u0010°\u0001\u001a\u00020\u00062\u0007\u0010®\u0001\u001a\u00020$H\u0002¢\u0006\u0005\b°\u0001\u0010'JL\u0010³\u0001\u001a\"\u0012\u0004\u0012\u000204\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0005\u0012\u00030²\u0001\u0012\u0004\u0012\u00020\u00060±\u0001*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0006\b³\u0001\u0010´\u0001J2\u0010¶\u0001\u001a\u00020\u00062\u0006\u00105\u001a\u0002042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\b\u0010µ\u0001\u001a\u00030²\u0001H\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001JP\u0010¹\u0001\u001a\u001e\u0012\u0004\u0012\u000204\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0005\u0012\u00030²\u0001\u0012\u0004\u0012\u00020\u00060¸\u0001*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0006\b¹\u0001\u0010º\u0001JF\u0010»\u0001\u001a\u001c\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030²\u0001\u0012\u0004\u0012\u00020\u00060±\u0001*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0006\b»\u0001\u0010´\u0001J,\u0010¼\u0001\u001a\u00020\u00062\u0006\u00105\u001a\u0002042\u0006\u0010\u000b\u001a\u00028\u00002\b\u0010µ\u0001\u001a\u00030²\u0001H\u0002¢\u0006\u0006\b¼\u0001\u0010·\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R/\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00078\u0000X\u0081\u0004¢\u0006\u0007\n\u0005\b\b\u0010¿\u0001R\u0092\u0001\u0010Å\u0001\u001aw\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030+¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(,\u0012\u0016\u0012\u0014\u0018\u00010-¢\u0006\r\b@\u0012\t\bA\u0012\u0005\b\b(À\u0001\u0012\u0016\u0012\u0014\u0018\u00010-¢\u0006\r\b@\u0012\t\bA\u0012\u0005\b\b(Á\u0001\u0012 \u0012\u001e\u0012\u0004\u0012\u000204\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0005\u0012\u00030²\u0001\u0012\u0004\u0012\u00020\u00060¸\u0001\u0018\u00010¸\u0001j\u0005\u0018\u0001`Â\u00018\u0002X\u0082\u0004¢\u0006\u000e\n\u0005\bu\u0010Ã\u0001\u0012\u0005\bÄ\u0001\u0010\u001bR\u0017\u0010\u0096\u0001\u001a\u00020$8@X\u0080\u0004¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u0017\u0010É\u0001\u001a\u00020$8@X\u0080\u0004¢\u0006\b\u001a\u0006\bÈ\u0001\u0010Ç\u0001R1\u0010Î\u0001\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000Ê\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bÍ\u0001\u0010\u001b\u001a\u0006\bË\u0001\u0010Ì\u0001R%\u0010Ó\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000Ï\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bÒ\u0001\u0010\u001b\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R+\u0010Ö\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0Ï\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bÕ\u0001\u0010\u001b\u001a\u0006\bÔ\u0001\u0010Ñ\u0001R'\u0010Ù\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000Ï\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bØ\u0001\u0010\u001b\u001a\u0006\b×\u0001\u0010Ñ\u0001R\u0019\u0010Ü\u0001\u001a\u0004\u0018\u0001048DX\u0084\u0004¢\u0006\b\u001a\u0006\bÚ\u0001\u0010Û\u0001R\u0017\u0010Þ\u0001\u001a\u0002048DX\u0084\u0004¢\u0006\b\u001a\u0006\bÝ\u0001\u0010Û\u0001R\u0016\u0010ß\u0001\u001a\u00020\u00128TX\u0094\u0004¢\u0006\u0007\u001a\u0005\bß\u0001\u0010\u0018R\u001d\u0010à\u0001\u001a\u00020\u00128VX\u0097\u0004¢\u0006\u000e\u0012\u0005\bá\u0001\u0010\u001b\u001a\u0005\bà\u0001\u0010\u0018R\u001d\u0010 \u0001\u001a\u00020\u00128VX\u0097\u0004¢\u0006\u000e\u0012\u0005\bâ\u0001\u0010\u001b\u001a\u0005\b \u0001\u0010\u0018R\u001d\u0010ã\u0001\u001a\u00020\u00128VX\u0097\u0004¢\u0006\u000e\u0012\u0005\bä\u0001\u0010\u001b\u001a\u0005\bã\u0001\u0010\u0018R\u0016\u0010å\u0001\u001a\u00020$8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bQ\u0010Ç\u0001R\u0016\u0010ç\u0001\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bæ\u0001\u0010\u0018R\u0017\u0010é\u0001\u001a\u0002048BX\u0082\u0004¢\u0006\b\u001a\u0006\bè\u0001\u0010Û\u0001R\u001a\u0010ê\u0001\u001a\u00020\u0012*\u00020$8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010bR\u001a\u0010ì\u0001\u001a\u00020\u0012*\u00020$8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bë\u0001\u0010bR\r\u0010î\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004R\r\u0010ï\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004R\r\u0010ð\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004R\r\u0010ñ\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004R\u0019\u0010ó\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000N0ò\u00018\u0002X\u0082\u0004R\u0019\u0010ô\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000N0ò\u00018\u0002X\u0082\u0004R\u0019\u0010õ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000N0ò\u00018\u0002X\u0082\u0004R\u0015\u0010ö\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010-0ò\u00018\u0002X\u0082\u0004R\u0015\u0010÷\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010-0ò\u00018\u0002X\u0082\u0004¨\u0006ú\u0001"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel;", "E", "Lkotlinx/coroutines/channels/Channel;", "", "capacity", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "element", "send", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ChannelResult;", "trySend-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "trySend", "", "sendBroadcast$kotlinx_coroutines_core", "sendBroadcast", "trySendDropOldest-JP2dKIU", "trySendDropOldest", "shouldSendSuspend$kotlinx_coroutines_core", "()Z", "shouldSendSuspend", "onReceiveEnqueued", "()V", "onReceiveDequeued", "receive", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveCatching-JP2dKIU", "receiveCatching", "tryReceive-PtdJZtk", "()Ljava/lang/Object;", "tryReceive", "", "globalCellIndex", "dropFirstElementUntilTheSpecifiedCellIsInTheBuffer", "(J)V", "globalIndex", "waitExpandBufferCompletion$kotlinx_coroutines_core", "waitExpandBufferCompletion", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "", "registerSelectForSend", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", "Lkotlinx/coroutines/channels/ChannelIterator;", "iterator", "()Lkotlinx/coroutines/channels/ChannelIterator;", "onClosedIdempotent", "", "cause", "close", "(Ljava/lang/Throwable;)Z", "cancel", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "(Ljava/util/concurrent/CancellationException;)V", "cancelImpl$kotlinx_coroutines_core", "cancelImpl", "closeOrCancelImpl", "(Ljava/lang/Throwable;Z)Z", "Lkotlin/ParameterName;", "name", "handler", "invokeOnClose", "(Lkotlin/jvm/functions/Function1;)V", "hasElements$kotlinx_coroutines_core", "hasElements", "", "toString", "()Ljava/lang/String;", "toStringDebug$kotlinx_coroutines_core", "toStringDebug", "checkSegmentStructureInvariants", "V", "Lkotlinx/coroutines/channels/ChannelSegment;", "segment", "index", "s", "q0", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/Waiter;", "a0", "(Lkotlinx/coroutines/Waiter;Lkotlinx/coroutines/channels/ChannelSegment;I)V", "Lkotlinx/coroutines/CancellableContinuation;", "cont", "W", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "waiter", "closed", "y0", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLjava/lang/Object;Z)I", "z0", "curSendersAndCloseStatus", "r0", "(J)Z", "curSenders", "h", "s0", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "r", "i0", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Z", "S", "(Lkotlinx/coroutines/CancellableContinuation;)V", "h0", "R", "w0", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLjava/lang/Object;)Ljava/lang/Object;", "x0", "t0", "(Ljava/lang/Object;Lkotlinx/coroutines/channels/ChannelSegment;I)Z", "n", "b", "u0", "(Lkotlinx/coroutines/channels/ChannelSegment;IJ)Z", "v0", "nAttempts", "C", "U", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)V", "ignoredParam", "selectResult", "e0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "j0", "T", "(Lkotlinx/coroutines/selects/SelectInstance;)V", "b0", "d0", "c0", "N", "M", "L", "m", "sendersCur", "l", "(J)Lkotlinx/coroutines/channels/ChannelSegment;", "k", "j", "()Lkotlinx/coroutines/channels/ChannelSegment;", "lastSegment", "K", "(Lkotlinx/coroutines/channels/ChannelSegment;)J", "k0", "(Lkotlinx/coroutines/channels/ChannelSegment;)V", "sendersCounter", "i", "(Lkotlinx/coroutines/channels/ChannelSegment;J)V", "l0", "(Lkotlinx/coroutines/Waiter;)V", "m0", "receiver", "n0", "(Lkotlinx/coroutines/Waiter;Z)V", "sendersAndCloseStatusCur", "isClosedForReceive", "G", "(JZ)Z", "F", "id", "startFrom", "q", "(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", "p", "currentBufferEndCounter", "o", "(JLkotlinx/coroutines/channels/ChannelSegment;J)Lkotlinx/coroutines/channels/ChannelSegment;", "O", "(JLkotlinx/coroutines/channels/ChannelSegment;)V", "value", "B0", "A0", "Lkotlin/reflect/KFunction3;", "Lkotlin/coroutines/CoroutineContext;", "g", "(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/KFunction;", "context", "P", "(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/Function3;", "d", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lkotlin/jvm/functions/Function3;", "e", "Q", "a", "I", "Lkotlin/jvm/functions/Function1;", "param", "internalResult", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "Lkotlin/jvm/functions/Function3;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "onUndeliveredElementReceiveCancellationConstructor", "getSendersCounter$kotlinx_coroutines_core", "()J", "getReceiversCounter$kotlinx_coroutines_core", "receiversCounter", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend$annotations", "onSend", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnReceive", "()Lkotlinx/coroutines/selects/SelectClause1;", "getOnReceive$annotations", "onReceive", "getOnReceiveCatching", "getOnReceiveCatching$annotations", "onReceiveCatching", "getOnReceiveOrNull", "getOnReceiveOrNull$annotations", "onReceiveOrNull", "getCloseCause", "()Ljava/lang/Throwable;", "closeCause", "getSendException", "sendException", "isConflatedDropOldest", "isClosedForSend", "isClosedForSend$annotations", "isClosedForReceive$annotations", "isEmpty", "isEmpty$annotations", "bufferEndCounter", "J", "isRendezvousOrUnlimited", "w", "receiveException", "isClosedForSend0", "H", "isClosedForReceive0", "Lkotlinx/atomicfu/AtomicLong;", "sendersAndCloseStatus", "receivers", "bufferEnd", "completedExpandBuffersAndPauseFlag", "Lkotlinx/atomicfu/AtomicRef;", "sendSegment", "receiveSegment", "bufferEndSegment", "_closeCause", "closeHandler", "SendBroadcast", "BufferedChannelIterator", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannelKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 6 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 7 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$sendImpl$1\n+ 8 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 9 InlineList.kt\nkotlinx/coroutines/internal/InlineList\n+ 10 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3116:1\n270#1,6:3119\n277#1,68:3126\n394#1,18:3217\n241#1:3235\n266#1,10:3236\n277#1,48:3247\n415#1:3295\n331#1,14:3296\n419#1,3:3311\n241#1:3324\n266#1,10:3325\n277#1,68:3336\n241#1:3414\n266#1,10:3415\n277#1,68:3426\n241#1:3498\n266#1,10:3499\n277#1,68:3510\n241#1:3579\n266#1,10:3580\n277#1,68:3591\n906#1,52:3661\n984#1,8:3717\n878#1:3725\n902#1,33:3726\n994#1:3759\n936#1,14:3760\n955#1,3:3775\n999#1,6:3778\n906#1,52:3792\n984#1,8:3848\n878#1:3856\n902#1,33:3857\n994#1:3890\n936#1,14:3891\n955#1,3:3906\n999#1,6:3909\n878#1:3924\n902#1,48:3925\n955#1,3:3974\n878#1:3977\n902#1,48:3978\n955#1,3:4027\n241#1:4039\n266#1,10:4040\n277#1,68:4051\n878#1:4120\n902#1,48:4121\n955#1,3:4170\n1#2:3117\n3099#3:3118\n3099#3:3125\n3099#3:3246\n3099#3:3335\n3099#3:3425\n3099#3:3497\n3099#3:3509\n3099#3:3590\n3099#3:3660\n3099#3:3923\n3099#3:4030\n3099#3:4031\n3113#3:4032\n3113#3:4033\n3112#3:4034\n3112#3:4035\n3112#3:4036\n3113#3:4037\n3112#3:4038\n3099#3:4050\n3100#3:4173\n3099#3:4174\n3099#3:4175\n3099#3:4176\n3100#3:4177\n3099#3:4178\n3100#3:4201\n3099#3:4202\n3099#3:4203\n3100#3:4204\n3099#3:4254\n3100#3:4255\n3100#3:4256\n3100#3:4274\n3100#3:4275\n426#4,9:3194\n435#4,2:3211\n444#4,4:3213\n448#4,8:3314\n426#4,9:3405\n435#4,2:3495\n444#4,4:3713\n448#4,8:3784\n444#4,4:3844\n448#4,8:3915\n204#5:3203\n205#5:3206\n204#5:3207\n205#5:3210\n57#6,2:3204\n57#6,2:3208\n57#6,2:3322\n266#7:3310\n266#7:3404\n266#7:3494\n266#7:3578\n266#7:3659\n266#7:4119\n902#8:3774\n902#8:3905\n902#8:3973\n902#8:4026\n902#8:4169\n33#9,11:4179\n33#9,11:4190\n68#10,3:4205\n42#10,8:4208\n68#10,3:4216\n42#10,8:4219\n42#10,8:4227\n68#10,3:4235\n42#10,8:4238\n42#10,8:4246\n774#11:4257\n865#11,2:4258\n2318#11,14:4260\n774#11:4276\n865#11,2:4277\n2318#11,14:4279\n774#11:4293\n865#11,2:4294\n2318#11,14:4296\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n*L\n110#1:3119,6\n110#1:3126,68\n151#1:3217,18\n151#1:3235\n151#1:3236,10\n151#1:3247,48\n151#1:3295\n151#1:3296,14\n151#1:3311,3\n191#1:3324\n191#1:3325,10\n191#1:3336,68\n222#1:3414\n222#1:3415,10\n222#1:3426,68\n353#1:3498\n353#1:3499,10\n353#1:3510,68\n411#1:3579\n411#1:3580,10\n411#1:3591,68\n687#1:3661,52\n716#1:3717,8\n716#1:3725\n716#1:3726,33\n716#1:3759\n716#1:3760,14\n716#1:3775,3\n716#1:3778,6\n752#1:3792,52\n768#1:3848,8\n768#1:3856\n768#1:3857,33\n768#1:3890\n768#1:3891,14\n768#1:3906,3\n768#1:3909,6\n801#1:3924\n801#1:3925,48\n801#1:3974,3\n991#1:3977\n991#1:3978,48\n991#1:4027,3\n1484#1:4039\n1484#1:4040,10\n1484#1:4051,68\n1532#1:4120\n1532#1:4121,48\n1532#1:4170,3\n67#1:3118\n110#1:3125\n151#1:3246\n191#1:3335\n222#1:3425\n275#1:3497\n353#1:3509\n411#1:3590\n626#1:3660\n791#1:3923\n1027#1:4030\n1076#1:4031\n1394#1:4032\n1396#1:4033\n1426#1:4034\n1436#1:4035\n1445#1:4036\n1446#1:4037\n1453#1:4038\n1484#1:4050\n1898#1:4173\n1900#1:4174\n1902#1:4175\n1915#1:4176\n1926#1:4177\n1927#1:4178\n2229#1:4201\n2242#1:4202\n2252#1:4203\n2255#1:4204\n2572#1:4254\n2574#1:4255\n2599#1:4256\n2661#1:4274\n2662#1:4275\n131#1:3194,9\n131#1:3211,2\n150#1:3213,4\n150#1:3314,8\n218#1:3405,9\n218#1:3495,2\n715#1:3713,4\n715#1:3784,8\n766#1:3844,4\n766#1:3915,8\n135#1:3203\n135#1:3206\n138#1:3207\n138#1:3210\n135#1:3204,2\n138#1:3208,2\n180#1:3322,2\n151#1:3310\n191#1:3404\n222#1:3494\n353#1:3578\n411#1:3659\n1484#1:4119\n716#1:3774\n768#1:3905\n801#1:3973\n991#1:4026\n1532#1:4169\n2131#1:4179,11\n2186#1:4190,11\n2394#1:4205,3\n2394#1:4208,8\n2449#1:4216,3\n2449#1:4219,8\n2468#1:4227,8\n2498#1:4235,3\n2498#1:4238,8\n2559#1:4246,8\n2608#1:4257\n2608#1:4258,2\n2609#1:4260,14\n2673#1:4276\n2673#1:4277,2\n2674#1:4279,14\n2714#1:4293\n2714#1:4294,2\n2715#1:4296,14\n*E\n"})
public class BufferedChannel<E> implements Channel<E> {
    public static final /* synthetic */ AtomicLongFieldUpdater c = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final Function3<SelectInstance<?>, Object, Object, Function3<Throwable, Object, CoroutineContext, Unit>> onUndeliveredElementReceiveCancellationConstructor;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    @JvmField
    @Nullable
    public final Function1<E, Unit> onUndeliveredElement;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0096B¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J.\u0010\u001b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0015R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator;", "Lkotlinx/coroutines/channels/ChannelIterator;", "Lkotlinx/coroutines/Waiter;", "<init>", "(Lkotlinx/coroutines/channels/BufferedChannel;)V", "", "hasNext", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/Segment;", "segment", "", "index", "", "invokeOnCancellation", "(Lkotlinx/coroutines/internal/Segment;I)V", "next", "()Ljava/lang/Object;", "element", "g", "(Ljava/lang/Object;)Z", "h", "()V", "e", "()Z", "Lkotlinx/coroutines/channels/ChannelSegment;", "", "r", "d", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "", "a", "Ljava/lang/Object;", "receiveResult", "Lkotlinx/coroutines/CancellableContinuationImpl;", "b", "Lkotlinx/coroutines/CancellableContinuationImpl;", "continuation", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n+ 2 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3116:1\n906#2,52:3117\n984#2,8:3173\n878#2:3181\n902#2,33:3182\n994#2:3215\n936#2,14:3216\n955#2,3:3231\n999#2,6:3234\n444#3,4:3169\n448#3,8:3240\n902#4:3230\n57#5,2:3248\n57#5,2:3251\n1#6:3250\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n*L\n1619#1:3117,52\n1657#1:3173,8\n1657#1:3181\n1657#1:3182,33\n1657#1:3215\n1657#1:3216,14\n1657#1:3231,3\n1657#1:3234,6\n1655#1:3169,4\n1655#1:3240,8\n1657#1:3230\n1693#1:3248,2\n1741#1:3251,2\n*E\n"})
    public final class BufferedChannelIterator implements ChannelIterator<E>, Waiter {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        public Object receiveResult = BufferedChannelKt.n;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public CancellableContinuationImpl<? super Boolean> continuation;

        public BufferedChannelIterator() {
        }

        public final Object d(ChannelSegment<E> channelSegment, int i, long j, Continuation<? super Boolean> continuation) {
            Boolean boolBoxBoolean;
            BufferedChannel<E> bufferedChannel = BufferedChannel.this;
            CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(continuation));
            try {
                this.continuation = orCreateCancellableContinuation;
                Object objW0 = bufferedChannel.w0(channelSegment, i, j, this);
                if (objW0 != BufferedChannelKt.k) {
                    Function3 function3D = null;
                    if (objW0 == BufferedChannelKt.m) {
                        if (j < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                            channelSegment.cleanPrev();
                        }
                        ChannelSegment channelSegment2 = (ChannelSegment) BufferedChannel.x().get(bufferedChannel);
                        while (true) {
                            if (bufferedChannel.isClosedForReceive()) {
                                f();
                                break;
                            }
                            long andIncrement = BufferedChannel.y().getAndIncrement(bufferedChannel);
                            int i2 = BufferedChannelKt.SEGMENT_SIZE;
                            long j2 = andIncrement / ((long) i2);
                            int i3 = (int) (andIncrement % ((long) i2));
                            if (channelSegment2.id != j2) {
                                ChannelSegment channelSegmentP = bufferedChannel.p(j2, channelSegment2);
                                if (channelSegmentP != null) {
                                    channelSegment2 = channelSegmentP;
                                }
                            }
                            Object objW1 = bufferedChannel.w0(channelSegment2, i3, andIncrement, this);
                            if (objW1 == BufferedChannelKt.k) {
                                bufferedChannel.Z(this, channelSegment2, i3);
                                break;
                            }
                            if (objW1 == BufferedChannelKt.m) {
                                if (andIncrement < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                                    channelSegment2.cleanPrev();
                                }
                            } else {
                                if (objW1 == BufferedChannelKt.l) {
                                    throw new IllegalStateException("unexpected");
                                }
                                channelSegment2.cleanPrev();
                                this.receiveResult = objW1;
                                this.continuation = null;
                                boolBoxBoolean = Boxing.boxBoolean(true);
                                Function1<E, Unit> function1 = bufferedChannel.onUndeliveredElement;
                                if (function1 != null) {
                                    function3D = bufferedChannel.d(function1, objW1);
                                }
                            }
                        }
                    } else {
                        channelSegment.cleanPrev();
                        this.receiveResult = objW0;
                        this.continuation = null;
                        boolBoxBoolean = Boxing.boxBoolean(true);
                        Function1<E, Unit> function2 = bufferedChannel.onUndeliveredElement;
                        if (function2 != null) {
                            function3D = bufferedChannel.d(function2, objW0);
                        }
                    }
                    orCreateCancellableContinuation.resume(boolBoxBoolean, (Function3<? super Throwable, ? super Boolean, ? super CoroutineContext, Unit>) function3D);
                    break;
                }
                bufferedChannel.Z(this, channelSegment, i);
                Object result = orCreateCancellableContinuation.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return result;
            } catch (Throwable th) {
                orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                throw th;
            }
        }

        public final boolean e() throws Throwable {
            this.receiveResult = BufferedChannelKt.getCHANNEL_CLOSED();
            Throwable closeCause = BufferedChannel.this.getCloseCause();
            if (closeCause == null) {
                return false;
            }
            throw StackTraceRecoveryKt.recoverStackTrace(closeCause);
        }

        public final void f() {
            CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl = this.continuation;
            Intrinsics.checkNotNull(cancellableContinuationImpl);
            this.continuation = null;
            this.receiveResult = BufferedChannelKt.getCHANNEL_CLOSED();
            Throwable closeCause = BufferedChannel.this.getCloseCause();
            if (closeCause == null) {
                Result.Companion companion = Result.Companion;
                cancellableContinuationImpl.resumeWith(Result.constructor-impl(Boolean.FALSE));
            } else {
                Result.Companion companion2 = Result.Companion;
                cancellableContinuationImpl.resumeWith(Result.constructor-impl(ResultKt.createFailure(closeCause)));
            }
        }

        public final boolean g(E element) {
            CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl = this.continuation;
            Intrinsics.checkNotNull(cancellableContinuationImpl);
            this.continuation = null;
            this.receiveResult = element;
            Boolean bool = Boolean.TRUE;
            BufferedChannel<E> bufferedChannel = BufferedChannel.this;
            Function1<E, Unit> function1 = bufferedChannel.onUndeliveredElement;
            return BufferedChannelKt.e(cancellableContinuationImpl, bool, function1 != null ? bufferedChannel.d(function1, element) : null);
        }

        public final void h() {
            CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl = this.continuation;
            Intrinsics.checkNotNull(cancellableContinuationImpl);
            this.continuation = null;
            this.receiveResult = BufferedChannelKt.getCHANNEL_CLOSED();
            Throwable closeCause = BufferedChannel.this.getCloseCause();
            if (closeCause == null) {
                Result.Companion companion = Result.Companion;
                cancellableContinuationImpl.resumeWith(Result.constructor-impl(Boolean.FALSE));
            } else {
                Result.Companion companion2 = Result.Companion;
                cancellableContinuationImpl.resumeWith(Result.constructor-impl(ResultKt.createFailure(closeCause)));
            }
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        @Nullable
        public Object hasNext(@NotNull Continuation<? super Boolean> continuation) throws Throwable {
            boolean zE = true;
            if (this.receiveResult == BufferedChannelKt.n || this.receiveResult == BufferedChannelKt.getCHANNEL_CLOSED()) {
                BufferedChannel<E> bufferedChannel = BufferedChannel.this;
                ChannelSegment<E> channelSegment = (ChannelSegment) BufferedChannel.x().get(bufferedChannel);
                while (!bufferedChannel.isClosedForReceive()) {
                    long andIncrement = BufferedChannel.y().getAndIncrement(bufferedChannel);
                    int i = BufferedChannelKt.SEGMENT_SIZE;
                    long j = andIncrement / ((long) i);
                    int i2 = (int) (andIncrement % ((long) i));
                    if (channelSegment.id != j) {
                        ChannelSegment<E> channelSegmentP = bufferedChannel.p(j, channelSegment);
                        if (channelSegmentP == null) {
                            continue;
                        } else {
                            channelSegment = channelSegmentP;
                        }
                    }
                    Object objW0 = bufferedChannel.w0(channelSegment, i2, andIncrement, null);
                    if (objW0 == BufferedChannelKt.k) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objW0 == BufferedChannelKt.m) {
                        if (andIncrement < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                            channelSegment.cleanPrev();
                        }
                    } else {
                        if (objW0 == BufferedChannelKt.l) {
                            return d(channelSegment, i2, andIncrement, continuation);
                        }
                        channelSegment.cleanPrev();
                        this.receiveResult = objW0;
                    }
                }
                zE = e();
            }
            return Boxing.boxBoolean(zE);
        }

        @Override // kotlinx.coroutines.Waiter
        public void invokeOnCancellation(@NotNull Segment<?> segment, int index) {
            CancellableContinuationImpl<? super Boolean> cancellableContinuationImpl = this.continuation;
            if (cancellableContinuationImpl != null) {
                cancellableContinuationImpl.invokeOnCancellation(segment, index);
            }
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        @JvmName(name = "next")
        public /* synthetic */ Object next(Continuation continuation) {
            return ChannelIterator.DefaultImpls.next(this, continuation);
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public E next() throws Throwable {
            E e = (E) this.receiveResult;
            if (e == BufferedChannelKt.n) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.receiveResult = BufferedChannelKt.n;
            if (e != BufferedChannelKt.getCHANNEL_CLOSED()) {
                return e;
            }
            throw StackTraceRecoveryKt.recoverStackTrace(BufferedChannel.this.w());
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\f\u001a\u00020\u000b2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\n\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel$SendBroadcast;", "Lkotlinx/coroutines/Waiter;", "Lkotlinx/coroutines/CancellableContinuation;", "", "cont", "<init>", "(Lkotlinx/coroutines/CancellableContinuation;)V", "Lkotlinx/coroutines/internal/Segment;", "segment", "", "index", "", "invokeOnCancellation", "(Lkotlinx/coroutines/internal/Segment;I)V", "b", "Lkotlinx/coroutines/CancellableContinuation;", "a", "()Lkotlinx/coroutines/CancellableContinuation;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SendBroadcast implements Waiter {
        public final /* synthetic */ CancellableContinuationImpl<Boolean> a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final CancellableContinuation<Boolean> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public SendBroadcast(@NotNull CancellableContinuation<? super Boolean> cancellableContinuation) {
            Intrinsics.checkNotNull(cancellableContinuation, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>");
            this.a = (CancellableContinuationImpl) cancellableContinuation;
            this.cont = cancellableContinuation;
        }

        @NotNull
        public final CancellableContinuation<Boolean> a() {
            return this.cont;
        }

        @Override // kotlinx.coroutines.Waiter
        public void invokeOnCancellation(@NotNull Segment<?> segment, int index) {
            this.a.invokeOnCancellation(segment, index);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BufferedChannel(int i2, @Nullable Function1<? super E, Unit> function1) {
        this.capacity = i2;
        this.onUndeliveredElement = function1;
        if (i2 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i2 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = BufferedChannelKt.d(i2);
        this.completedExpandBuffersAndPauseFlag$volatile = s();
        ChannelSegment channelSegment = new ChannelSegment(0L, null, this, 3);
        this.sendSegment$volatile = channelSegment;
        this.receiveSegment$volatile = channelSegment;
        if (J()) {
            channelSegment = BufferedChannelKt.a;
            Intrinsics.checkNotNull(channelSegment, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = channelSegment;
        this.onUndeliveredElementReceiveCancellationConstructor = function1 != 0 ? new Function3() { // from class: kotlinx.coroutines.channels.b
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BufferedChannel.X(this.a, (SelectInstance) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = BufferedChannelKt.q;
    }

    public static /* synthetic */ void D(BufferedChannel bufferedChannel, long j2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i2 & 1) != 0) {
            j2 = 1;
        }
        bufferedChannel.C(j2);
    }

    public static final Function3 X(final BufferedChannel bufferedChannel, final SelectInstance selectInstance, Object obj, final Object obj2) {
        return new Function3() { // from class: kotlinx.coroutines.channels.d
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return BufferedChannel.Y(obj2, bufferedChannel, selectInstance, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    public static final Unit Y(Object obj, BufferedChannel bufferedChannel, SelectInstance selectInstance, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        if (obj != BufferedChannelKt.getCHANNEL_CLOSED()) {
            OnUndeliveredElementKt.callUndeliveredElement(bufferedChannel.onUndeliveredElement, obj, selectInstance.getContext());
        }
        return Unit.INSTANCE;
    }

    public static final Unit f(Function1 function1, Object obj, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        OnUndeliveredElementKt.callUndeliveredElement(function1, obj, coroutineContext);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ <E> Object f0(BufferedChannel<E> bufferedChannel, Continuation<? super E> continuation) throws Throwable {
        ChannelSegment<E> channelSegment = (ChannelSegment) x().get(bufferedChannel);
        while (!bufferedChannel.isClosedForReceive()) {
            long andIncrement = y().getAndIncrement(bufferedChannel);
            int i2 = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (channelSegment.id != j2) {
                ChannelSegment<E> channelSegmentP = bufferedChannel.p(j2, channelSegment);
                if (channelSegmentP == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentP;
                }
            }
            Object objW0 = bufferedChannel.w0(channelSegment, i3, andIncrement, null);
            if (objW0 == BufferedChannelKt.k) {
                throw new IllegalStateException("unexpected");
            }
            if (objW0 != BufferedChannelKt.m) {
                if (objW0 == BufferedChannelKt.l) {
                    return bufferedChannel.i0(channelSegment, i3, andIncrement, continuation);
                }
                channelSegment.cleanPrev();
                return objW0;
            }
            if (andIncrement < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                channelSegment.cleanPrev();
            }
        }
        throw StackTraceRecoveryKt.recoverStackTrace(bufferedChannel.w());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ <E> Object g0(BufferedChannel<E> bufferedChannel, Continuation<? super ChannelResult<? extends E>> continuation) {
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$1;
        if (continuation instanceof BufferedChannel$receiveCatching$1) {
            bufferedChannel$receiveCatching$1 = (BufferedChannel$receiveCatching$1) continuation;
            int i2 = bufferedChannel$receiveCatching$1.label;
            if ((i2 & Queues.CAPACITY_UNSURE) != 0) {
                bufferedChannel$receiveCatching$1.label = i2 - Queues.CAPACITY_UNSURE;
            } else {
                bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bufferedChannel, continuation);
            }
        } else {
            bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bufferedChannel, continuation);
        }
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$2 = bufferedChannel$receiveCatching$1;
        Object obj = bufferedChannel$receiveCatching$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bufferedChannel$receiveCatching$2.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((ChannelResult) obj).getHolder();
        }
        ResultKt.throwOnFailure(obj);
        ChannelSegment<E> channelSegment = (ChannelSegment) x().get(bufferedChannel);
        while (!bufferedChannel.isClosedForReceive()) {
            long andIncrement = y().getAndIncrement(bufferedChannel);
            int i4 = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = andIncrement / ((long) i4);
            int i5 = (int) (andIncrement % ((long) i4));
            if (channelSegment.id != j2) {
                ChannelSegment<E> channelSegmentP = bufferedChannel.p(j2, channelSegment);
                if (channelSegmentP == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentP;
                }
            }
            Object objW0 = bufferedChannel.w0(channelSegment, i5, andIncrement, null);
            if (objW0 == BufferedChannelKt.k) {
                throw new IllegalStateException("unexpected");
            }
            if (objW0 != BufferedChannelKt.m) {
                if (objW0 != BufferedChannelKt.l) {
                    channelSegment.cleanPrev();
                    return ChannelResult.INSTANCE.m391successJP2dKIU(objW0);
                }
                bufferedChannel$receiveCatching$2.label = 1;
                Object objH0 = bufferedChannel.h0(channelSegment, i5, andIncrement, bufferedChannel$receiveCatching$2);
                return objH0 == coroutine_suspended ? coroutine_suspended : objH0;
            }
            if (andIncrement < bufferedChannel.getSendersCounter$kotlinx_coroutines_core()) {
                channelSegment.cleanPrev();
            }
        }
        return ChannelResult.INSTANCE.m389closedJP2dKIU(bufferedChannel.getCloseCause());
    }

    public static /* synthetic */ <E> Object o0(BufferedChannel<E> bufferedChannel, E e3, Continuation<? super Unit> continuation) {
        ChannelSegment<E> channelSegment = (ChannelSegment) g.get(bufferedChannel);
        while (true) {
            long andIncrement = c.getAndIncrement(bufferedChannel);
            long j2 = 1152921504606846975L & andIncrement;
            boolean zI = bufferedChannel.I(andIncrement);
            int i2 = BufferedChannelKt.SEGMENT_SIZE;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (channelSegment.id != j3) {
                ChannelSegment<E> channelSegmentQ = bufferedChannel.q(j3, channelSegment);
                if (channelSegmentQ != null) {
                    channelSegment = channelSegmentQ;
                } else if (zI) {
                    Object objV = bufferedChannel.V(e3, continuation);
                    if (objV != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objV;
                }
            }
            int iY0 = bufferedChannel.y0(channelSegment, i3, e3, j2, null, zI);
            if (iY0 == 0) {
                channelSegment.cleanPrev();
                break;
            }
            if (iY0 != 1) {
                if (iY0 == 2) {
                    if (!zI) {
                        break;
                    }
                    channelSegment.onSlotCleaned();
                    Object objV2 = bufferedChannel.V(e3, continuation);
                    if (objV2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objV2;
                }
                if (iY0 == 3) {
                    Object objQ0 = bufferedChannel.q0(channelSegment, i3, e3, j2, continuation);
                    if (objQ0 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objQ0;
                }
                if (iY0 == 4) {
                    if (j2 < bufferedChannel.getReceiversCounter$kotlinx_coroutines_core()) {
                        channelSegment.cleanPrev();
                    }
                    Object objV3 = bufferedChannel.V(e3, continuation);
                    if (objV3 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objV3;
                }
                if (iY0 == 5) {
                    channelSegment.cleanPrev();
                }
            } else {
                break;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ <E> Object p0(BufferedChannel<E> bufferedChannel, E e3, Continuation<? super Boolean> continuation) {
        ChannelSegment channelSegment;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (bufferedChannel.onUndeliveredElement != null) {
            throw new IllegalStateException("the `onUndeliveredElement` feature is unsupported for `sendBroadcast(e)`");
        }
        SendBroadcast sendBroadcast = new SendBroadcast(cancellableContinuationImpl);
        ChannelSegment channelSegment2 = (ChannelSegment) g.get(bufferedChannel);
        while (true) {
            long andIncrement = c.getAndIncrement(bufferedChannel);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zI = bufferedChannel.I(andIncrement);
            int i2 = BufferedChannelKt.SEGMENT_SIZE;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (channelSegment2.id != j3) {
                ChannelSegment channelSegmentQ = bufferedChannel.q(j3, channelSegment2);
                if (channelSegmentQ != null) {
                    channelSegment = channelSegmentQ;
                } else if (zI) {
                    Result.Companion companion = Result.Companion;
                    cancellableContinuationImpl.resumeWith(Result.constructor-impl(Boxing.boxBoolean(false)));
                    break;
                }
            } else {
                channelSegment = channelSegment2;
            }
            ChannelSegment channelSegment3 = channelSegment;
            int iY0 = bufferedChannel.y0(channelSegment, i3, e3, j2, sendBroadcast, zI);
            if (iY0 == 0) {
                channelSegment3.cleanPrev();
            } else if (iY0 != 1) {
                if (iY0 == 2) {
                    if (!zI) {
                        bufferedChannel.a0(sendBroadcast, channelSegment3, i3);
                        break;
                    }
                    channelSegment3.onSlotCleaned();
                } else {
                    if (iY0 == 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iY0 != 4) {
                        if (iY0 == 5) {
                            channelSegment3.cleanPrev();
                        }
                        channelSegment2 = channelSegment3;
                    } else if (j2 < bufferedChannel.getReceiversCounter$kotlinx_coroutines_core()) {
                        channelSegment3.cleanPrev();
                    }
                }
                Result.Companion companion2 = Result.Companion;
                cancellableContinuationImpl.resumeWith(Result.constructor-impl(Boxing.boxBoolean(false)));
                break;
            }
            Result.Companion companion3 = Result.Companion;
            cancellableContinuationImpl.resumeWith(Result.constructor-impl(Boxing.boxBoolean(true)));
            break;
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater x() {
        return h;
    }

    public static final /* synthetic */ AtomicLongFieldUpdater y() {
        return d;
    }

    public final void A0(long value) {
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            if (j2 >= value) {
                return;
            }
        } while (!d.compareAndSet(this, j2, value));
    }

    public final void B0(long value) {
        long j2;
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            j3 = 1152921504606846975L & j2;
            if (j3 >= value) {
                return;
            }
        } while (!c.compareAndSet(this, j2, BufferedChannelKt.b(j3, (int) (j2 >> 60))));
    }

    public final void C(long nAttempts) {
        if ((f.addAndGet(this, nAttempts) & 4611686018427387904L) != 0) {
            while ((f.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final void E() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, obj, obj == null ? BufferedChannelKt.o : BufferedChannelKt.p));
        if (obj == null) {
            return;
        }
        ((Function1) obj).invoke(getCloseCause());
    }

    public final boolean F(ChannelSegment<E> segment, int index, long globalIndex) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = segment.getState$kotlinx_coroutines_core(index);
            if (state$kotlinx_coroutines_core != null && state$kotlinx_coroutines_core != BufferedChannelKt.c) {
                if (state$kotlinx_coroutines_core == BufferedChannelKt.BUFFERED) {
                    return true;
                }
                if (state$kotlinx_coroutines_core == BufferedChannelKt.h || state$kotlinx_coroutines_core == BufferedChannelKt.getCHANNEL_CLOSED() || state$kotlinx_coroutines_core == BufferedChannelKt.g || state$kotlinx_coroutines_core == BufferedChannelKt.f) {
                    return false;
                }
                if (state$kotlinx_coroutines_core == BufferedChannelKt.e) {
                    return true;
                }
                return state$kotlinx_coroutines_core != BufferedChannelKt.d && globalIndex == getReceiversCounter$kotlinx_coroutines_core();
            }
        } while (!segment.casState$kotlinx_coroutines_core(index, state$kotlinx_coroutines_core, BufferedChannelKt.f));
        n();
        return false;
    }

    public final boolean G(long sendersAndCloseStatusCur, boolean isClosedForReceive) {
        int i2 = (int) (sendersAndCloseStatusCur >> 60);
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        if (i2 == 2) {
            l(sendersAndCloseStatusCur & 1152921504606846975L);
            if (isClosedForReceive && hasElements$kotlinx_coroutines_core()) {
                return false;
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException(("unexpected close status: " + i2).toString());
            }
            k(sendersAndCloseStatusCur & 1152921504606846975L);
        }
        return true;
    }

    public final boolean H(long j2) {
        return G(j2, true);
    }

    public final boolean I(long j2) {
        return G(j2, false);
    }

    public final boolean J() {
        long jS = s();
        return jS == 0 || jS == Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long K(ChannelSegment<E> lastSegment) {
        do {
            int i2 = BufferedChannelKt.SEGMENT_SIZE;
            while (true) {
                i2--;
                if (-1 < i2) {
                    long j2 = (lastSegment.id * ((long) BufferedChannelKt.SEGMENT_SIZE)) + ((long) i2);
                    if (j2 >= getReceiversCounter$kotlinx_coroutines_core()) {
                        while (true) {
                            Object state$kotlinx_coroutines_core = lastSegment.getState$kotlinx_coroutines_core(i2);
                            if (state$kotlinx_coroutines_core != null && state$kotlinx_coroutines_core != BufferedChannelKt.c) {
                                if (state$kotlinx_coroutines_core != BufferedChannelKt.BUFFERED) {
                                    break;
                                }
                                return j2;
                            }
                            if (lastSegment.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, BufferedChannelKt.getCHANNEL_CLOSED())) {
                                lastSegment.onSlotCleaned();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            lastSegment = (ChannelSegment) lastSegment.getPrev();
        } while (lastSegment != null);
        return -1L;
    }

    public final void L() {
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            if (((int) (j2 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, BufferedChannelKt.b(1152921504606846975L & j2, 1)));
    }

    public final void M() {
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c;
        do {
            j2 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, BufferedChannelKt.b(1152921504606846975L & j2, 3)));
    }

    public final void N() {
        long j2;
        long jB;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            int i2 = (int) (j2 >> 60);
            if (i2 == 0) {
                jB = BufferedChannelKt.b(j2 & 1152921504606846975L, 2);
            } else if (i2 != 1) {
                return;
            } else {
                jB = BufferedChannelKt.b(j2 & 1152921504606846975L, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, jB));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(long id, ChannelSegment<E> startFrom) {
        ChannelSegment<E> channelSegment;
        ChannelSegment<E> channelSegment2;
        while (startFrom.id < id && (channelSegment2 = (ChannelSegment) startFrom.getNext()) != null) {
            startFrom = channelSegment2;
        }
        while (true) {
            if (!startFrom.isRemoved() || (channelSegment = (ChannelSegment) startFrom.getNext()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= startFrom.id) {
                        return;
                    }
                    if (!startFrom.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, segment, startFrom)) {
                        if (segment.decPointers$kotlinx_coroutines_core()) {
                            segment.remove();
                            return;
                        }
                        return;
                    } else if (startFrom.decPointers$kotlinx_coroutines_core()) {
                        startFrom.remove();
                    }
                }
            } else {
                startFrom = channelSegment;
            }
        }
    }

    public final void P(Throwable cause, Object element, CoroutineContext context) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        Intrinsics.checkNotNull(function1);
        Object objM381getOrNullimpl = ChannelResult.m381getOrNullimpl(element);
        Intrinsics.checkNotNull(objM381getOrNullimpl);
        OnUndeliveredElementKt.callUndeliveredElement(function1, objM381getOrNullimpl, context);
    }

    public final void Q(Throwable cause, E element, CoroutineContext context) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        Intrinsics.checkNotNull(function1);
        OnUndeliveredElementKt.callUndeliveredElement(function1, element, context);
    }

    public final void R(CancellableContinuation<? super ChannelResult<? extends E>> cont) {
        Result.Companion companion = Result.Companion;
        cont.resumeWith(Result.constructor-impl(ChannelResult.m376boximpl(ChannelResult.INSTANCE.m389closedJP2dKIU(getCloseCause()))));
    }

    public final void S(CancellableContinuation<? super E> cont) {
        Result.Companion companion = Result.Companion;
        cont.resumeWith(Result.constructor-impl(ResultKt.createFailure(w())));
    }

    public final void T(SelectInstance<?> select) {
        select.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
    }

    public final void U(E element, SelectInstance<?> select) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 != null) {
            OnUndeliveredElementKt.callUndeliveredElement(function1, element, select.getContext());
        }
        select.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
    }

    public final Object V(E e3, Continuation<? super Unit> continuation) {
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 == null || (undeliveredElementExceptionCallUndeliveredElementCatchingException$default = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(function1, e3, null, 2, null)) == null) {
            Throwable sendException = getSendException();
            Result.Companion companion = Result.Companion;
            cancellableContinuationImpl.resumeWith(Result.constructor-impl(ResultKt.createFailure(sendException)));
        } else {
            ExceptionsKt.addSuppressed(undeliveredElementExceptionCallUndeliveredElementCatchingException$default, getSendException());
            Result.Companion companion2 = Result.Companion;
            cancellableContinuationImpl.resumeWith(Result.constructor-impl(ResultKt.createFailure(undeliveredElementExceptionCallUndeliveredElementCatchingException$default)));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public final void W(E element, CancellableContinuation<? super Unit> cont) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 != null) {
            OnUndeliveredElementKt.callUndeliveredElement(function1, element, cont.getContext());
        }
        Throwable sendException = getSendException();
        Result.Companion companion = Result.Companion;
        cont.resumeWith(Result.constructor-impl(ResultKt.createFailure(sendException)));
    }

    public final void Z(Waiter waiter, ChannelSegment<E> channelSegment, int i2) {
        onReceiveEnqueued();
        waiter.invokeOnCancellation(channelSegment, i2);
    }

    public final void a0(Waiter waiter, ChannelSegment<E> channelSegment, int i2) {
        waiter.invokeOnCancellation(channelSegment, i2 + BufferedChannelKt.SEGMENT_SIZE);
    }

    public final Object b0(Object ignoredParam, Object selectResult) throws Throwable {
        if (selectResult != BufferedChannelKt.getCHANNEL_CLOSED()) {
            return selectResult;
        }
        throw w();
    }

    public final Object c0(Object ignoredParam, Object selectResult) {
        return ChannelResult.m376boximpl(selectResult == BufferedChannelKt.getCHANNEL_CLOSED() ? ChannelResult.INSTANCE.m389closedJP2dKIU(getCloseCause()) : ChannelResult.INSTANCE.m391successJP2dKIU(selectResult));
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final boolean cancel(@Nullable Throwable cause) {
        return cancelImpl$kotlinx_coroutines_core(cause);
    }

    public boolean cancelImpl$kotlinx_coroutines_core(@Nullable Throwable cause) {
        if (cause == null) {
            cause = new CancellationException("Channel was cancelled");
        }
        return closeOrCancelImpl(cause, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void checkSegmentStructureInvariants() {
        if (J()) {
            if (i.get(this) != BufferedChannelKt.a) {
                throw new IllegalStateException(("bufferEndSegment must be NULL_SEGMENT for rendezvous and unlimited channels; they do not manipulate it.\nChannel state: " + this).toString());
            }
        } else if (((ChannelSegment) h.get(this)).id > ((ChannelSegment) i.get(this)).id) {
            throw new IllegalStateException(("bufferEndSegment should not have lower id than receiveSegment.\nChannel state: " + this).toString());
        }
        List listListOf = CollectionsKt.listOf(new ChannelSegment[]{h.get(this), g.get(this), i.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((ChannelSegment) obj) != BufferedChannelKt.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((ChannelSegment) next).id;
            do {
                Object next2 = it.next();
                long j3 = ((ChannelSegment) next2).id;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        ChannelSegment channelSegment = (ChannelSegment) next;
        if (channelSegment.getPrev() != 0) {
            throw new IllegalStateException(("All processed segments should be unreachable from the data structure, but the `prev` link of the leftmost segment is non-null.\nChannel state: " + this).toString());
        }
        while (channelSegment.getNext() != 0) {
            S next3 = channelSegment.getNext();
            Intrinsics.checkNotNull(next3);
            if (((ChannelSegment) next3).getPrev() != 0) {
                S next4 = channelSegment.getNext();
                Intrinsics.checkNotNull(next4);
                if (((ChannelSegment) next4).getPrev() != channelSegment) {
                    throw new IllegalStateException(("The `segment.next.prev === segment` invariant is violated.\nChannel state: " + this).toString());
                }
            }
            int i2 = BufferedChannelKt.SEGMENT_SIZE;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object state$kotlinx_coroutines_core = channelSegment.getState$kotlinx_coroutines_core(i4);
                if (!Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.BUFFERED) && !(state$kotlinx_coroutines_core instanceof Waiter)) {
                    if (Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.i) || Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.h) || Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.getCHANNEL_CLOSED())) {
                        if (channelSegment.getElement$kotlinx_coroutines_core(i4) != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        i3++;
                    } else {
                        if (!Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.f) && !Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.g)) {
                            throw new IllegalStateException(("Unexpected segment cell state: " + state$kotlinx_coroutines_core + ".\nChannel state: " + this).toString());
                        }
                        if (channelSegment.getElement$kotlinx_coroutines_core(i4) != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                    }
                }
            }
            if (i3 == BufferedChannelKt.SEGMENT_SIZE && channelSegment != h.get(this) && channelSegment != g.get(this) && channelSegment != i.get(this)) {
                throw new IllegalStateException(("Logically removed segment is reachable.\nChannel state: " + this).toString());
            }
            S next5 = channelSegment.getNext();
            Intrinsics.checkNotNull(next5);
            channelSegment = (ChannelSegment) next5;
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public boolean close(@Nullable Throwable cause) {
        return closeOrCancelImpl(cause, false);
    }

    public boolean closeOrCancelImpl(@Nullable Throwable cause, boolean cancel) {
        if (cancel) {
            L();
        }
        boolean zA = androidx.concurrent.futures.a.a(j, this, BufferedChannelKt.q, cause);
        if (cancel) {
            M();
        } else {
            N();
        }
        m();
        onClosedIdempotent();
        if (zA) {
            E();
        }
        return zA;
    }

    public final Function3<Throwable, Object, CoroutineContext, Unit> d(final Function1<? super E, Unit> function1, final E e3) {
        return new Function3() { // from class: kotlinx.coroutines.channels.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BufferedChannel.f(function1, e3, (Throwable) obj, obj2, (CoroutineContext) obj3);
            }
        };
    }

    public final Object d0(Object ignoredParam, Object selectResult) throws Throwable {
        if (selectResult != BufferedChannelKt.getCHANNEL_CLOSED()) {
            return selectResult;
        }
        if (getCloseCause() == null) {
            return null;
        }
        throw w();
    }

    public final void dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(long globalCellIndex) {
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
        ChannelSegment<E> channelSegment = (ChannelSegment) h.get(this);
        while (true) {
            long j2 = d.get(this);
            if (globalCellIndex < Math.max(((long) this.capacity) + j2, s())) {
                return;
            }
            if (d.compareAndSet(this, j2, j2 + 1)) {
                int i2 = BufferedChannelKt.SEGMENT_SIZE;
                long j3 = j2 / ((long) i2);
                int i3 = (int) (j2 % ((long) i2));
                if (channelSegment.id != j3) {
                    ChannelSegment<E> channelSegmentP = p(j3, channelSegment);
                    if (channelSegmentP == null) {
                        continue;
                    } else {
                        channelSegment = channelSegmentP;
                    }
                }
                Object objW0 = w0(channelSegment, i3, j2, null);
                if (objW0 != BufferedChannelKt.m) {
                    channelSegment.cleanPrev();
                    Function1<E, Unit> function1 = this.onUndeliveredElement;
                    if (function1 != null && (undeliveredElementExceptionCallUndeliveredElementCatchingException$default = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(function1, objW0, null, 2, null)) != null) {
                        throw undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
                    }
                } else if (j2 < getSendersCounter$kotlinx_coroutines_core()) {
                    channelSegment.cleanPrev();
                }
            }
        }
    }

    public final KFunction<Unit> e(Function1<? super E, Unit> function1) {
        return new BufferedChannel$bindCancellationFun$2(this);
    }

    public final Object e0(Object ignoredParam, Object selectResult) throws Throwable {
        if (selectResult != BufferedChannelKt.getCHANNEL_CLOSED()) {
            return this;
        }
        throw getSendException();
    }

    public final KFunction<Unit> g(Function1<? super E, Unit> function1) {
        return new BufferedChannel$bindCancellationFunResult$1(this);
    }

    @Nullable
    public final Throwable getCloseCause() {
        return (Throwable) j.get(this);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public SelectClause1<E> getOnReceive() {
        BufferedChannel$onReceive$1 bufferedChannel$onReceive$1 = BufferedChannel$onReceive$1.a;
        Intrinsics.checkNotNull(bufferedChannel$onReceive$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceive$1, 3);
        BufferedChannel$onReceive$2 bufferedChannel$onReceive$2 = BufferedChannel$onReceive$2.a;
        Intrinsics.checkNotNull(bufferedChannel$onReceive$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new SelectClause1Impl(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceive$2, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public SelectClause1<ChannelResult<E>> getOnReceiveCatching() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.a;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveCatching$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveCatching$1, 3);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.a;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveCatching$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new SelectClause1Impl(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveCatching$2, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public SelectClause1<E> getOnReceiveOrNull() {
        BufferedChannel$onReceiveOrNull$1 bufferedChannel$onReceiveOrNull$1 = BufferedChannel$onReceiveOrNull$1.a;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveOrNull$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveOrNull$1, 3);
        BufferedChannel$onReceiveOrNull$2 bufferedChannel$onReceiveOrNull$2 = BufferedChannel$onReceiveOrNull$2.a;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveOrNull$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new SelectClause1Impl(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveOrNull$2, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @NotNull
    public SelectClause2<E, BufferedChannel<E>> getOnSend() {
        BufferedChannel$onSend$1 bufferedChannel$onSend$1 = BufferedChannel$onSend$1.a;
        Intrinsics.checkNotNull(bufferedChannel$onSend$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onSend$1, 3);
        BufferedChannel$onSend$2 bufferedChannel$onSend$2 = BufferedChannel$onSend$2.a;
        Intrinsics.checkNotNull(bufferedChannel$onSend$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new SelectClause2Impl(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onSend$2, 3), null, 8, null);
    }

    public final long getReceiversCounter$kotlinx_coroutines_core() {
        return d.get(this);
    }

    @NotNull
    public final Throwable getSendException() {
        Throwable closeCause = getCloseCause();
        return closeCause == null ? new ClosedSendChannelException(ChannelsKt.DEFAULT_CLOSE_MESSAGE) : closeCause;
    }

    public final long getSendersCounter$kotlinx_coroutines_core() {
        return c.get(this) & 1152921504606846975L;
    }

    public final boolean h(long curSenders) {
        return curSenders < s() || curSenders < getReceiversCounter$kotlinx_coroutines_core() + ((long) this.capacity);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object h0(ChannelSegment<E> channelSegment, int i2, long j2, Continuation<? super ChannelResult<? extends E>> continuation) {
        BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 bufferedChannel$receiveCatchingOnNoWaiterSuspend$1;
        ChannelResult channelResultM376boximpl;
        Function3 function3;
        if (continuation instanceof BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = (BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) continuation;
            int i3 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
            if ((i3 & Queues.CAPACITY_UNSURE) != 0) {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = i3 - Queues.CAPACITY_UNSURE;
            } else {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuation);
            }
        } else {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuation);
        }
        Object result = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(result);
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$0 = this;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$1 = channelSegment;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.I$0 = i2;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.J$0 = j2;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = 1;
            CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1));
            try {
                Intrinsics.checkNotNull(orCreateCancellableContinuation, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel>>");
                ReceiveCatching receiveCatching = new ReceiveCatching(orCreateCancellableContinuation);
                Object objW0 = w0(channelSegment, i2, j2, receiveCatching);
                if (objW0 != BufferedChannelKt.k) {
                    if (objW0 == BufferedChannelKt.m) {
                        if (j2 < getSendersCounter$kotlinx_coroutines_core()) {
                            channelSegment.cleanPrev();
                        }
                        ChannelSegment channelSegment2 = (ChannelSegment) x().get(this);
                        while (true) {
                            if (isClosedForReceive()) {
                                R(orCreateCancellableContinuation);
                                break;
                            }
                            long andIncrement = y().getAndIncrement(this);
                            int i5 = BufferedChannelKt.SEGMENT_SIZE;
                            long j3 = andIncrement / ((long) i5);
                            int i6 = (int) (andIncrement % ((long) i5));
                            if (channelSegment2.id != j3) {
                                ChannelSegment channelSegmentP = p(j3, channelSegment2);
                                if (channelSegmentP != null) {
                                    channelSegment2 = channelSegmentP;
                                }
                            }
                            Object objW1 = w0(channelSegment2, i6, andIncrement, receiveCatching);
                            if (objW1 == BufferedChannelKt.k) {
                                Z(receiveCatching, channelSegment2, i6);
                                break;
                            }
                            if (objW1 == BufferedChannelKt.m) {
                                if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                                    channelSegment2.cleanPrev();
                                }
                            } else {
                                if (objW1 == BufferedChannelKt.l) {
                                    throw new IllegalStateException("unexpected");
                                }
                                channelSegment2.cleanPrev();
                                channelResultM376boximpl = ChannelResult.m376boximpl(ChannelResult.INSTANCE.m391successJP2dKIU(objW1));
                                Function1<E, Unit> function1 = this.onUndeliveredElement;
                                function3 = (Function3) (function1 != null ? g(function1) : null);
                            }
                        }
                    } else {
                        channelSegment.cleanPrev();
                        channelResultM376boximpl = ChannelResult.m376boximpl(ChannelResult.INSTANCE.m391successJP2dKIU(objW0));
                        Function1<E, Unit> function2 = this.onUndeliveredElement;
                        function3 = (Function3) (function2 != null ? g(function2) : null);
                    }
                    orCreateCancellableContinuation.resume(channelResultM376boximpl, (Function3<? super Throwable, ? super ChannelResult, ? super CoroutineContext, Unit>) function3);
                    break;
                }
                Z(receiveCatching, channelSegment, i2);
                result = orCreateCancellableContinuation.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th) {
                orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(result);
        }
        return ((ChannelResult) result).getHolder();
    }

    public final boolean hasElements$kotlinx_coroutines_core() {
        while (true) {
            ChannelSegment<E> channelSegmentP = (ChannelSegment) h.get(this);
            long receiversCounter$kotlinx_coroutines_core = getReceiversCounter$kotlinx_coroutines_core();
            if (getSendersCounter$kotlinx_coroutines_core() <= receiversCounter$kotlinx_coroutines_core) {
                return false;
            }
            int i2 = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = receiversCounter$kotlinx_coroutines_core / ((long) i2);
            if (channelSegmentP.id == j2 || (channelSegmentP = p(j2, channelSegmentP)) != null) {
                channelSegmentP.cleanPrev();
                if (F(channelSegmentP, (int) (receiversCounter$kotlinx_coroutines_core % ((long) i2)), receiversCounter$kotlinx_coroutines_core)) {
                    return true;
                }
                d.compareAndSet(this, receiversCounter$kotlinx_coroutines_core, 1 + receiversCounter$kotlinx_coroutines_core);
            } else if (((ChannelSegment) h.get(this)).id < j2) {
                return false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(ChannelSegment<E> lastSegment, long sendersCounter) {
        Object objM404constructorimpl$default = InlineList.m404constructorimpl$default(null, 1, null);
        loop0: while (lastSegment != null) {
            for (int i2 = BufferedChannelKt.SEGMENT_SIZE - 1; -1 < i2; i2--) {
                if ((lastSegment.id * ((long) BufferedChannelKt.SEGMENT_SIZE)) + ((long) i2) < sendersCounter) {
                    break loop0;
                }
                while (true) {
                    Object state$kotlinx_coroutines_core = lastSegment.getState$kotlinx_coroutines_core(i2);
                    if (state$kotlinx_coroutines_core != null && state$kotlinx_coroutines_core != BufferedChannelKt.c) {
                        if (!(state$kotlinx_coroutines_core instanceof WaiterEB)) {
                            if (!(state$kotlinx_coroutines_core instanceof Waiter)) {
                                break;
                            }
                            if (lastSegment.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, BufferedChannelKt.getCHANNEL_CLOSED())) {
                                objM404constructorimpl$default = InlineList.m409plusFjFbRPM(objM404constructorimpl$default, state$kotlinx_coroutines_core);
                                lastSegment.onCancelledRequest(i2, true);
                                break;
                            }
                        } else {
                            if (lastSegment.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, BufferedChannelKt.getCHANNEL_CLOSED())) {
                                objM404constructorimpl$default = InlineList.m409plusFjFbRPM(objM404constructorimpl$default, ((WaiterEB) state$kotlinx_coroutines_core).waiter);
                                lastSegment.onCancelledRequest(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (lastSegment.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, BufferedChannelKt.getCHANNEL_CLOSED())) {
                            lastSegment.onSlotCleaned();
                            break;
                        }
                    }
                }
            }
            lastSegment = (ChannelSegment) lastSegment.getPrev();
        }
        if (objM404constructorimpl$default != null) {
            if (!(objM404constructorimpl$default instanceof ArrayList)) {
                l0((Waiter) objM404constructorimpl$default);
                return;
            }
            Intrinsics.checkNotNull(objM404constructorimpl$default, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objM404constructorimpl$default;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                l0((Waiter) arrayList.get(size));
            }
        }
    }

    public final Object i0(ChannelSegment<E> channelSegment, int i2, long j2, Continuation<? super E> continuation) {
        Function3 function3;
        KFunction orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(continuation));
        try {
            Object objW0 = w0(channelSegment, i2, j2, orCreateCancellableContinuation);
            if (objW0 != BufferedChannelKt.k) {
                if (objW0 == BufferedChannelKt.m) {
                    if (j2 < getSendersCounter$kotlinx_coroutines_core()) {
                        channelSegment.cleanPrev();
                    }
                    ChannelSegment channelSegment2 = (ChannelSegment) x().get(this);
                    while (true) {
                        if (isClosedForReceive()) {
                            S(orCreateCancellableContinuation);
                            break;
                        }
                        long andIncrement = y().getAndIncrement(this);
                        int i3 = BufferedChannelKt.SEGMENT_SIZE;
                        long j3 = andIncrement / ((long) i3);
                        int i4 = (int) (andIncrement % ((long) i3));
                        if (channelSegment2.id != j3) {
                            ChannelSegment channelSegmentP = p(j3, channelSegment2);
                            if (channelSegmentP != null) {
                                channelSegment2 = channelSegmentP;
                            }
                        }
                        objW0 = w0(channelSegment2, i4, andIncrement, orCreateCancellableContinuation);
                        if (objW0 == BufferedChannelKt.k) {
                            KFunction kFunction = orCreateCancellableContinuation != null ? orCreateCancellableContinuation : null;
                            if (kFunction == null) {
                                break;
                            }
                            Z(kFunction, channelSegment2, i4);
                            break;
                        }
                        if (objW0 == BufferedChannelKt.m) {
                            if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                                channelSegment2.cleanPrev();
                            }
                        } else {
                            if (objW0 == BufferedChannelKt.l) {
                                throw new IllegalStateException("unexpected");
                            }
                            channelSegment2.cleanPrev();
                            Function1<E, Unit> function1 = this.onUndeliveredElement;
                            function3 = (Function3) (function1 != null ? e(function1) : null);
                        }
                    }
                } else {
                    channelSegment.cleanPrev();
                    Function1<E, Unit> function2 = this.onUndeliveredElement;
                    function3 = (Function3) (function2 != null ? e(function2) : null);
                }
                orCreateCancellableContinuation.resume(objW0, function3);
                break;
            }
            Z(orCreateCancellableContinuation, channelSegment, i2);
            Object result = orCreateCancellableContinuation.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return result;
        } catch (Throwable th) {
            orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public void invokeOnClose(@NotNull Function1<? super Throwable, Unit> handler) {
        if (androidx.concurrent.futures.a.a(k, this, (Object) null, handler)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != BufferedChannelKt.o) {
                if (obj == BufferedChannelKt.p) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!androidx.concurrent.futures.a.a(k, this, BufferedChannelKt.o, BufferedChannelKt.p));
        handler.invoke(getCloseCause());
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public boolean isClosedForReceive() {
        return H(c.get(this));
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public boolean isClosedForSend() {
        return I(c.get(this));
    }

    public boolean isConflatedDropOldest() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public boolean isEmpty() {
        if (isClosedForReceive() || hasElements$kotlinx_coroutines_core()) {
            return false;
        }
        return !isClosedForReceive();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public ChannelIterator<E> iterator() {
        return new BufferedChannelIterator();
    }

    public final ChannelSegment<E> j() {
        Object obj = i.get(this);
        ChannelSegment channelSegment = (ChannelSegment) g.get(this);
        if (channelSegment.id > ((ChannelSegment) obj).id) {
            obj = channelSegment;
        }
        ChannelSegment channelSegment2 = (ChannelSegment) h.get(this);
        if (channelSegment2.id > ((ChannelSegment) obj).id) {
            obj = channelSegment2;
        }
        return (ChannelSegment) ConcurrentLinkedListKt.close((ConcurrentLinkedListNode) obj);
    }

    public final void j0(SelectInstance<?> select, Object ignoredParam) {
        ChannelSegment channelSegment = (ChannelSegment) x().get(this);
        while (!isClosedForReceive()) {
            long andIncrement = y().getAndIncrement(this);
            int i2 = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (channelSegment.id != j2) {
                ChannelSegment channelSegmentP = p(j2, channelSegment);
                if (channelSegmentP == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentP;
                }
            }
            Object objW0 = w0(channelSegment, i3, andIncrement, select);
            if (objW0 == BufferedChannelKt.k) {
                Waiter waiter = select instanceof Waiter ? (Waiter) select : null;
                if (waiter != null) {
                    Z(waiter, channelSegment, i3);
                    return;
                }
                return;
            }
            if (objW0 != BufferedChannelKt.m) {
                if (objW0 == BufferedChannelKt.l) {
                    throw new IllegalStateException("unexpected");
                }
                channelSegment.cleanPrev();
                select.selectInRegistrationPhase(objW0);
                return;
            }
            if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                channelSegment.cleanPrev();
            }
        }
        T(select);
    }

    public final void k(long sendersCur) {
        k0(l(sendersCur));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(ChannelSegment<E> lastSegment) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException = null;
        Object objM404constructorimpl$default = InlineList.m404constructorimpl$default(null, 1, null);
        loop0: do {
            for (int i2 = BufferedChannelKt.SEGMENT_SIZE - 1; -1 < i2; i2--) {
                long j2 = (lastSegment.id * ((long) BufferedChannelKt.SEGMENT_SIZE)) + ((long) i2);
                while (true) {
                    Object state$kotlinx_coroutines_core = lastSegment.getState$kotlinx_coroutines_core(i2);
                    if (state$kotlinx_coroutines_core == BufferedChannelKt.g) {
                        break loop0;
                    }
                    if (state$kotlinx_coroutines_core != BufferedChannelKt.BUFFERED) {
                        if (state$kotlinx_coroutines_core != BufferedChannelKt.c && state$kotlinx_coroutines_core != null) {
                            if (!(state$kotlinx_coroutines_core instanceof Waiter) && !(state$kotlinx_coroutines_core instanceof WaiterEB)) {
                                if (state$kotlinx_coroutines_core != BufferedChannelKt.e && state$kotlinx_coroutines_core != BufferedChannelKt.d) {
                                    if (state$kotlinx_coroutines_core != BufferedChannelKt.e) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j2 < getReceiversCounter$kotlinx_coroutines_core()) {
                                    break loop0;
                                }
                                Waiter waiter = state$kotlinx_coroutines_core instanceof WaiterEB ? ((WaiterEB) state$kotlinx_coroutines_core).waiter : (Waiter) state$kotlinx_coroutines_core;
                                if (lastSegment.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, BufferedChannelKt.getCHANNEL_CLOSED())) {
                                    if (function1 != null) {
                                        undeliveredElementExceptionCallUndeliveredElementCatchingException = OnUndeliveredElementKt.callUndeliveredElementCatchingException(function1, lastSegment.getElement$kotlinx_coroutines_core(i2), undeliveredElementExceptionCallUndeliveredElementCatchingException);
                                    }
                                    objM404constructorimpl$default = InlineList.m409plusFjFbRPM(objM404constructorimpl$default, waiter);
                                    lastSegment.cleanElement$kotlinx_coroutines_core(i2);
                                    lastSegment.onSlotCleaned();
                                    break;
                                }
                            }
                        } else {
                            if (lastSegment.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, BufferedChannelKt.getCHANNEL_CLOSED())) {
                                lastSegment.onSlotCleaned();
                                break;
                            }
                        }
                    } else {
                        if (j2 < getReceiversCounter$kotlinx_coroutines_core()) {
                            break loop0;
                        }
                        if (lastSegment.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, BufferedChannelKt.getCHANNEL_CLOSED())) {
                            if (function1 != null) {
                                undeliveredElementExceptionCallUndeliveredElementCatchingException = OnUndeliveredElementKt.callUndeliveredElementCatchingException(function1, lastSegment.getElement$kotlinx_coroutines_core(i2), undeliveredElementExceptionCallUndeliveredElementCatchingException);
                            }
                            lastSegment.cleanElement$kotlinx_coroutines_core(i2);
                            lastSegment.onSlotCleaned();
                            break;
                        }
                    }
                }
            }
            lastSegment = (ChannelSegment) lastSegment.getPrev();
        } while (lastSegment != null);
        if (objM404constructorimpl$default != null) {
            if (objM404constructorimpl$default instanceof ArrayList) {
                Intrinsics.checkNotNull(objM404constructorimpl$default, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
                ArrayList arrayList = (ArrayList) objM404constructorimpl$default;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    m0((Waiter) arrayList.get(size));
                }
            } else {
                m0((Waiter) objM404constructorimpl$default);
            }
        }
        if (undeliveredElementExceptionCallUndeliveredElementCatchingException != null) {
            throw undeliveredElementExceptionCallUndeliveredElementCatchingException;
        }
    }

    public final ChannelSegment<E> l(long sendersCur) {
        ChannelSegment<E> channelSegmentJ = j();
        if (isConflatedDropOldest()) {
            long jK = K(channelSegmentJ);
            if (jK != -1) {
                dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(jK);
            }
        }
        i(channelSegmentJ, sendersCur);
        return channelSegmentJ;
    }

    public final void l0(Waiter waiter) {
        n0(waiter, true);
    }

    public final void m() {
        isClosedForSend();
    }

    public final void m0(Waiter waiter) {
        n0(waiter, false);
    }

    public final void n() {
        if (J()) {
            return;
        }
        ChannelSegment<E> channelSegment = (ChannelSegment) i.get(this);
        while (true) {
            long andIncrement = e.getAndIncrement(this);
            int i2 = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = andIncrement / ((long) i2);
            if (getSendersCounter$kotlinx_coroutines_core() <= andIncrement) {
                if (channelSegment.id < j2 && channelSegment.getNext() != 0) {
                    O(j2, channelSegment);
                }
                D(this, 0L, 1, null);
                return;
            }
            if (channelSegment.id != j2) {
                ChannelSegment<E> channelSegmentO = o(j2, channelSegment, andIncrement);
                if (channelSegmentO == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentO;
                }
            }
            if (u0(channelSegment, (int) (andIncrement % ((long) i2)), andIncrement)) {
                D(this, 0L, 1, null);
                return;
            }
            D(this, 0L, 1, null);
        }
    }

    public final void n0(Waiter waiter, boolean z) {
        if (waiter instanceof SendBroadcast) {
            CancellableContinuation<Boolean> cancellableContinuationA = ((SendBroadcast) waiter).a();
            Result.Companion companion = Result.Companion;
            cancellableContinuationA.resumeWith(Result.constructor-impl(Boolean.FALSE));
            return;
        }
        if (waiter instanceof CancellableContinuation) {
            Continuation continuation = (Continuation) waiter;
            Result.Companion companion2 = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(z ? w() : getSendException())));
        } else if (waiter instanceof ReceiveCatching) {
            CancellableContinuationImpl<ChannelResult<? extends E>> cancellableContinuationImpl = ((ReceiveCatching) waiter).cont;
            Result.Companion companion3 = Result.Companion;
            cancellableContinuationImpl.resumeWith(Result.constructor-impl(ChannelResult.m376boximpl(ChannelResult.INSTANCE.m389closedJP2dKIU(getCloseCause()))));
        } else if (waiter instanceof BufferedChannelIterator) {
            ((BufferedChannelIterator) waiter).h();
        } else {
            if (waiter instanceof SelectInstance) {
                ((SelectInstance) waiter).trySelect(this, BufferedChannelKt.getCHANNEL_CLOSED());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + waiter).toString());
        }
    }

    public final ChannelSegment<E> o(long id, ChannelSegment<E> startFrom, long currentBufferEndCounter) {
        Object objFindSegmentInternal;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
        Function2 function2CreateSegmentFunction = BufferedChannelKt.createSegmentFunction();
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(startFrom, id, function2CreateSegmentFunction);
            if (!SegmentOrClosed.m419isClosedimpl(objFindSegmentInternal)) {
                Segment segmentM417getSegmentimpl = SegmentOrClosed.m417getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= segmentM417getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!segmentM417getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, segment, segmentM417getSegmentimpl)) {
                        if (!segment.decPointers$kotlinx_coroutines_core()) {
                            break loop0;
                        }
                        segment.remove();
                        break loop0;
                    }
                    if (segmentM417getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        segmentM417getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        if (SegmentOrClosed.m419isClosedimpl(objFindSegmentInternal)) {
            m();
            O(id, startFrom);
            D(this, 0L, 1, null);
            return null;
        }
        ChannelSegment<E> channelSegment = (ChannelSegment) SegmentOrClosed.m417getSegmentimpl(objFindSegmentInternal);
        if (channelSegment.id <= id) {
            return channelSegment;
        }
        long j2 = channelSegment.id;
        int i2 = BufferedChannelKt.SEGMENT_SIZE;
        if (e.compareAndSet(this, currentBufferEndCounter + 1, j2 * ((long) i2))) {
            C((channelSegment.id * ((long) i2)) - currentBufferEndCounter);
            return null;
        }
        D(this, 0L, 1, null);
        return null;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e3) {
        return Channel.DefaultImpls.offer(this, e3);
    }

    public final ChannelSegment<E> p(long id, ChannelSegment<E> startFrom) {
        Object objFindSegmentInternal;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        Function2 function2CreateSegmentFunction = BufferedChannelKt.createSegmentFunction();
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(startFrom, id, function2CreateSegmentFunction);
            if (!SegmentOrClosed.m419isClosedimpl(objFindSegmentInternal)) {
                Segment segmentM417getSegmentimpl = SegmentOrClosed.m417getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= segmentM417getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!segmentM417getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, segment, segmentM417getSegmentimpl)) {
                        if (!segment.decPointers$kotlinx_coroutines_core()) {
                            break loop0;
                        }
                        segment.remove();
                        break loop0;
                    }
                    if (segmentM417getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        segmentM417getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        if (SegmentOrClosed.m419isClosedimpl(objFindSegmentInternal)) {
            m();
            if (startFrom.id * ((long) BufferedChannelKt.SEGMENT_SIZE) >= getSendersCounter$kotlinx_coroutines_core()) {
                return null;
            }
            startFrom.cleanPrev();
            return null;
        }
        ChannelSegment<E> channelSegment = (ChannelSegment) SegmentOrClosed.m417getSegmentimpl(objFindSegmentInternal);
        if (!J() && id <= s() / ((long) BufferedChannelKt.SEGMENT_SIZE)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = i;
            while (true) {
                Segment segment2 = (Segment) atomicReferenceFieldUpdater2.get(this);
                if (segment2.id >= channelSegment.id || !channelSegment.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater2, this, segment2, channelSegment)) {
                    if (!segment2.decPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    segment2.remove();
                    break;
                }
                if (channelSegment.decPointers$kotlinx_coroutines_core()) {
                    channelSegment.remove();
                }
            }
        }
        long j2 = channelSegment.id;
        if (j2 <= id) {
            return channelSegment;
        }
        int i2 = BufferedChannelKt.SEGMENT_SIZE;
        A0(j2 * ((long) i2));
        if (channelSegment.id * ((long) i2) >= getSendersCounter$kotlinx_coroutines_core()) {
            return null;
        }
        channelSegment.cleanPrev();
        return null;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @ReplaceWith(expression = "tryReceive().getOrNull()", imports = {}))
    @Nullable
    public E poll() {
        return (E) Channel.DefaultImpls.poll(this);
    }

    public final ChannelSegment<E> q(long id, ChannelSegment<E> startFrom) {
        Object objFindSegmentInternal;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        Function2 function2CreateSegmentFunction = BufferedChannelKt.createSegmentFunction();
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(startFrom, id, function2CreateSegmentFunction);
            if (!SegmentOrClosed.m419isClosedimpl(objFindSegmentInternal)) {
                Segment segmentM417getSegmentimpl = SegmentOrClosed.m417getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= segmentM417getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!segmentM417getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, segment, segmentM417getSegmentimpl)) {
                        if (!segment.decPointers$kotlinx_coroutines_core()) {
                            break loop0;
                        }
                        segment.remove();
                        break loop0;
                    }
                    if (segmentM417getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        segmentM417getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        if (SegmentOrClosed.m419isClosedimpl(objFindSegmentInternal)) {
            m();
            if (startFrom.id * ((long) BufferedChannelKt.SEGMENT_SIZE) >= getReceiversCounter$kotlinx_coroutines_core()) {
                return null;
            }
            startFrom.cleanPrev();
            return null;
        }
        ChannelSegment<E> channelSegment = (ChannelSegment) SegmentOrClosed.m417getSegmentimpl(objFindSegmentInternal);
        long j2 = channelSegment.id;
        if (j2 <= id) {
            return channelSegment;
        }
        int i2 = BufferedChannelKt.SEGMENT_SIZE;
        B0(j2 * ((long) i2));
        if (channelSegment.id * ((long) i2) >= getReceiversCounter$kotlinx_coroutines_core()) {
            return null;
        }
        channelSegment.cleanPrev();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0112  */
    /* JADX WARN: Code duplicated, block: B:64:0x011b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x011c  */
    public final Object q0(ChannelSegment<E> channelSegment, int i2, E e3, long j2, Continuation<? super Unit> continuation) {
        Object obj;
        Object result;
        ChannelSegment channelSegment2;
        CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(continuation));
        try {
            int iY0 = y0(channelSegment, i2, e3, j2, orCreateCancellableContinuation, false);
            if (iY0 == 0) {
                channelSegment.cleanPrev();
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(Unit.INSTANCE);
            } else {
                if (iY0 != 1) {
                    if (iY0 != 2) {
                        if (iY0 != 4) {
                            if (iY0 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            channelSegment.cleanPrev();
                            ChannelSegment channelSegment3 = (ChannelSegment) g.get(this);
                            while (true) {
                                long andIncrement = c.getAndIncrement(this);
                                long j3 = andIncrement & 1152921504606846975L;
                                boolean zI = I(andIncrement);
                                int i3 = BufferedChannelKt.SEGMENT_SIZE;
                                long j4 = j3 / ((long) i3);
                                int i4 = (int) (j3 % ((long) i3));
                                if (channelSegment3.id != j4) {
                                    ChannelSegment channelSegmentQ = q(j4, channelSegment3);
                                    if (channelSegmentQ != null) {
                                        channelSegment2 = channelSegmentQ;
                                    } else if (zI) {
                                    }
                                } else {
                                    channelSegment2 = channelSegment3;
                                }
                                ChannelSegment channelSegment4 = channelSegment2;
                                int iY1 = y0(channelSegment2, i4, e3, j3, orCreateCancellableContinuation, zI);
                                if (iY1 == 0) {
                                    channelSegment4.cleanPrev();
                                    Result.Companion companion2 = Result.Companion;
                                    obj = Result.constructor-impl(Unit.INSTANCE);
                                } else if (iY1 == 1) {
                                    Result.Companion companion3 = Result.Companion;
                                    obj = Result.constructor-impl(Unit.INSTANCE);
                                } else if (iY1 == 2) {
                                    if (!zI) {
                                        CancellableContinuationImpl cancellableContinuationImpl = orCreateCancellableContinuation != null ? orCreateCancellableContinuation : null;
                                        if (cancellableContinuationImpl == null) {
                                            break;
                                        }
                                        a0(cancellableContinuationImpl, channelSegment4, i4);
                                        break;
                                    }
                                    channelSegment4.onSlotCleaned();
                                } else {
                                    if (iY1 == 3) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    if (iY1 != 4) {
                                        if (iY1 == 5) {
                                            channelSegment4.cleanPrev();
                                        }
                                        channelSegment3 = channelSegment4;
                                    } else if (j3 < getReceiversCounter$kotlinx_coroutines_core()) {
                                        channelSegment4.cleanPrev();
                                    }
                                }
                            }
                        } else if (j2 < getReceiversCounter$kotlinx_coroutines_core()) {
                            channelSegment.cleanPrev();
                        }
                        W(e3, orCreateCancellableContinuation);
                        break;
                    } else {
                        a0(orCreateCancellableContinuation, channelSegment, i2);
                    }
                    result = orCreateCancellableContinuation.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuation);
                    }
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return result;
                    }
                    return Unit.INSTANCE;
                }
                Result.Companion companion4 = Result.Companion;
                obj = Result.constructor-impl(Unit.INSTANCE);
            }
            orCreateCancellableContinuation.resumeWith(obj);
            result = orCreateCancellableContinuation.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return result;
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th;
        }
    }

    public final boolean r0(long curSendersAndCloseStatus) {
        if (I(curSendersAndCloseStatus)) {
            return false;
        }
        return !h(curSendersAndCloseStatus & 1152921504606846975L);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    public Object receive(@NotNull Continuation<? super E> continuation) {
        return f0(this, continuation);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    /* JADX INFO: renamed from: receiveCatching-JP2dKIU, reason: not valid java name */
    public Object mo369receiveCatchingJP2dKIU(@NotNull Continuation<? super ChannelResult<? extends E>> continuation) {
        return g0(this, continuation);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @ReplaceWith(expression = "receiveCatching().getOrNull()", imports = {}))
    @LowPriorityInOverloadResolution
    @Nullable
    public Object receiveOrNull(@NotNull Continuation<? super E> continuation) {
        return Channel.DefaultImpls.receiveOrNull(this, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void registerSelectForSend(@NotNull SelectInstance<?> select, @Nullable Object element) {
        ChannelSegment channelSegment = (ChannelSegment) g.get(this);
        while (true) {
            long andIncrement = c.getAndIncrement(this);
            long j2 = 1152921504606846975L & andIncrement;
            boolean zI = I(andIncrement);
            int i2 = BufferedChannelKt.SEGMENT_SIZE;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (channelSegment.id != j3) {
                ChannelSegment channelSegmentQ = q(j3, channelSegment);
                if (channelSegmentQ != null) {
                    channelSegment = channelSegmentQ;
                } else if (zI) {
                    break;
                }
            }
            int iY0 = y0(channelSegment, i3, element, j2, select, zI);
            if (iY0 == 0) {
                channelSegment.cleanPrev();
            } else if (iY0 != 1) {
                if (iY0 == 2) {
                    if (zI) {
                        channelSegment.onSlotCleaned();
                        break;
                    }
                    Waiter waiter = select instanceof Waiter ? (Waiter) select : null;
                    if (waiter != null) {
                        a0(waiter, channelSegment, i3);
                        return;
                    }
                    return;
                }
                if (iY0 == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iY0 == 4) {
                    if (j2 >= getReceiversCounter$kotlinx_coroutines_core()) {
                        break;
                    }
                    channelSegment.cleanPrev();
                    break;
                } else if (iY0 == 5) {
                    channelSegment.cleanPrev();
                }
            }
            select.selectInRegistrationPhase(Unit.INSTANCE);
            return;
        }
        U(element, select);
    }

    public final long s() {
        return e.get(this);
    }

    public final boolean s0(Object obj, E e3) {
        if (obj instanceof SelectInstance) {
            return ((SelectInstance) obj).trySelect(this, e3);
        }
        if (obj instanceof ReceiveCatching) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            CancellableContinuationImpl<ChannelResult<? extends E>> cancellableContinuationImpl = ((ReceiveCatching) obj).cont;
            ChannelResult channelResultM376boximpl = ChannelResult.m376boximpl(ChannelResult.INSTANCE.m391successJP2dKIU(e3));
            Function1<E, Unit> function1 = this.onUndeliveredElement;
            return BufferedChannelKt.e(cancellableContinuationImpl, channelResultM376boximpl, (Function3) (function1 != null ? g(function1) : null));
        }
        if (obj instanceof BufferedChannelIterator) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((BufferedChannelIterator) obj).g(e3);
        }
        if (obj instanceof CancellableContinuation) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            CancellableContinuation cancellableContinuation = (CancellableContinuation) obj;
            Function1<E, Unit> function2 = this.onUndeliveredElement;
            return BufferedChannelKt.e(cancellableContinuation, e3, (Function3) (function2 != null ? e(function2) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @Nullable
    public Object send(E e3, @NotNull Continuation<? super Unit> continuation) {
        return o0(this, e3, continuation);
    }

    @Nullable
    public Object sendBroadcast$kotlinx_coroutines_core(E e3, @NotNull Continuation<? super Boolean> continuation) {
        return p0(this, e3, continuation);
    }

    public boolean shouldSendSuspend$kotlinx_coroutines_core() {
        return r0(c.get(this));
    }

    public final boolean t0(Object obj, ChannelSegment<E> channelSegment, int i2) {
        if (obj instanceof CancellableContinuation) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return BufferedChannelKt.f((CancellableContinuation) obj, Unit.INSTANCE, null, 2, null);
        }
        if (obj instanceof SelectInstance) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            TrySelectDetailedResult trySelectDetailedResultTrySelectDetailed = ((SelectImplementation) obj).trySelectDetailed(this, Unit.INSTANCE);
            if (trySelectDetailedResultTrySelectDetailed == TrySelectDetailedResult.REREGISTER) {
                channelSegment.cleanElement$kotlinx_coroutines_core(i2);
            }
            return trySelectDetailedResultTrySelectDetailed == TrySelectDetailedResult.SUCCESSFUL;
        }
        if (obj instanceof SendBroadcast) {
            return BufferedChannelKt.f(((SendBroadcast) obj).a(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (c.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.capacity + AbstractJsonLexerKt.COMMA);
        sb.append("data=[");
        int i3 = 0;
        List listListOf = CollectionsKt.listOf(new ChannelSegment[]{h.get(this), g.get(this), i.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((ChannelSegment) obj) != BufferedChannelKt.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((ChannelSegment) next).id;
            do {
                Object next2 = it.next();
                long j3 = ((ChannelSegment) next2).id;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        ChannelSegment channelSegment = (ChannelSegment) next;
        long receiversCounter$kotlinx_coroutines_core = getReceiversCounter$kotlinx_coroutines_core();
        long sendersCounter$kotlinx_coroutines_core = getSendersCounter$kotlinx_coroutines_core();
        loop2: while (true) {
            int i4 = BufferedChannelKt.SEGMENT_SIZE;
            for (int i5 = i3; i5 < i4; i5++) {
                long j4 = (channelSegment.id * ((long) BufferedChannelKt.SEGMENT_SIZE)) + ((long) i5);
                if (j4 >= sendersCounter$kotlinx_coroutines_core && j4 >= receiversCounter$kotlinx_coroutines_core) {
                    break loop2;
                }
                Object state$kotlinx_coroutines_core = channelSegment.getState$kotlinx_coroutines_core(i5);
                Object element$kotlinx_coroutines_core = channelSegment.getElement$kotlinx_coroutines_core(i5);
                if (state$kotlinx_coroutines_core instanceof CancellableContinuation) {
                    string = (j4 >= receiversCounter$kotlinx_coroutines_core || j4 < sendersCounter$kotlinx_coroutines_core) ? (j4 >= sendersCounter$kotlinx_coroutines_core || j4 < receiversCounter$kotlinx_coroutines_core) ? "cont" : "send" : "receive";
                } else if (state$kotlinx_coroutines_core instanceof SelectInstance) {
                    string = (j4 >= receiversCounter$kotlinx_coroutines_core || j4 < sendersCounter$kotlinx_coroutines_core) ? (j4 >= sendersCounter$kotlinx_coroutines_core || j4 < receiversCounter$kotlinx_coroutines_core) ? "select" : "onSend" : "onReceive";
                } else if (state$kotlinx_coroutines_core instanceof ReceiveCatching) {
                    string = "receiveCatching";
                } else if (state$kotlinx_coroutines_core instanceof SendBroadcast) {
                    string = "sendBroadcast";
                } else if (state$kotlinx_coroutines_core instanceof WaiterEB) {
                    string = "EB(" + state$kotlinx_coroutines_core + ')';
                } else if (Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.d) || Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.e)) {
                    string = "resuming_sender";
                } else {
                    if (state$kotlinx_coroutines_core != null && !Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.c) && !Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.g) && !Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.f) && !Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.i) && !Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.h) && !Intrinsics.areEqual(state$kotlinx_coroutines_core, BufferedChannelKt.getCHANNEL_CLOSED())) {
                        string = state$kotlinx_coroutines_core.toString();
                    }
                }
                if (element$kotlinx_coroutines_core != null) {
                    sb.append('(' + string + AbstractJsonLexerKt.COMMA + element$kotlinx_coroutines_core + "),");
                } else {
                    sb.append(string + AbstractJsonLexerKt.COMMA);
                }
            }
            channelSegment = (ChannelSegment) channelSegment.getNext();
            if (channelSegment == null) {
                break;
            }
            i3 = 0;
        }
        if (StringsKt.last(sb) == ',') {
            Intrinsics.checkNotNullExpressionValue(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final String toStringDebug$kotlinx_coroutines_core() {
        String strValueOf;
        StringBuilder sb = new StringBuilder();
        sb.append("S=" + getSendersCounter$kotlinx_coroutines_core() + ",R=" + getReceiversCounter$kotlinx_coroutines_core() + ",B=" + s() + ",B'=" + f.get(this) + ",C=" + ((int) (c.get(this) >> 60)) + AbstractJsonLexerKt.COMMA);
        int i2 = (int) (c.get(this) >> 60);
        if (i2 == 1) {
            sb.append("CANCELLATION_STARTED,");
        } else if (i2 == 2) {
            sb.append("CLOSED,");
        } else if (i2 == 3) {
            sb.append("CANCELLED,");
        }
        sb.append("SEND_SEGM=" + DebugStringsKt.getHexAddress(g.get(this)) + ",RCV_SEGM=" + DebugStringsKt.getHexAddress(h.get(this)));
        if (!J()) {
            sb.append(",EB_SEGM=" + DebugStringsKt.getHexAddress(i.get(this)));
        }
        sb.append("  ");
        List listListOf = CollectionsKt.listOf(new ChannelSegment[]{h.get(this), g.get(this), i.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((ChannelSegment) obj) != BufferedChannelKt.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((ChannelSegment) next).id;
            do {
                Object next2 = it.next();
                long j3 = ((ChannelSegment) next2).id;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        ChannelSegment channelSegment = (ChannelSegment) next;
        do {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(DebugStringsKt.getHexAddress(channelSegment));
            sb2.append("=[");
            sb2.append(channelSegment.isRemoved() ? Marker.ANY_MARKER : "");
            sb2.append(channelSegment.id);
            sb2.append(",prev=");
            ChannelSegment channelSegment2 = (ChannelSegment) channelSegment.getPrev();
            sb2.append(channelSegment2 != null ? DebugStringsKt.getHexAddress(channelSegment2) : null);
            sb2.append(AbstractJsonLexerKt.COMMA);
            sb.append(sb2.toString());
            int i3 = BufferedChannelKt.SEGMENT_SIZE;
            for (int i4 = 0; i4 < i3; i4++) {
                Object state$kotlinx_coroutines_core = channelSegment.getState$kotlinx_coroutines_core(i4);
                Object element$kotlinx_coroutines_core = channelSegment.getElement$kotlinx_coroutines_core(i4);
                if (state$kotlinx_coroutines_core instanceof CancellableContinuation) {
                    strValueOf = "cont";
                } else if (state$kotlinx_coroutines_core instanceof SelectInstance) {
                    strValueOf = "select";
                } else if (state$kotlinx_coroutines_core instanceof ReceiveCatching) {
                    strValueOf = "receiveCatching";
                } else if (state$kotlinx_coroutines_core instanceof SendBroadcast) {
                    strValueOf = "send(broadcast)";
                } else if (state$kotlinx_coroutines_core instanceof WaiterEB) {
                    strValueOf = "EB(" + state$kotlinx_coroutines_core + ')';
                } else {
                    strValueOf = String.valueOf(state$kotlinx_coroutines_core);
                }
                sb.append(AbstractJsonLexerKt.BEGIN_LIST + i4 + "]=(" + strValueOf + AbstractJsonLexerKt.COMMA + element$kotlinx_coroutines_core + "),");
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("next=");
            ChannelSegment channelSegment3 = (ChannelSegment) channelSegment.getNext();
            sb3.append(channelSegment3 != null ? DebugStringsKt.getHexAddress(channelSegment3) : null);
            sb3.append("]  ");
            sb.append(sb3.toString());
            channelSegment = (ChannelSegment) channelSegment.getNext();
        } while (channelSegment != null);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    /* JADX INFO: renamed from: tryReceive-PtdJZtk, reason: not valid java name */
    public Object mo370tryReceivePtdJZtk() {
        ChannelSegment channelSegment;
        long j2 = d.get(this);
        long j3 = c.get(this);
        if (H(j3)) {
            return ChannelResult.INSTANCE.m389closedJP2dKIU(getCloseCause());
        }
        if (j2 >= (j3 & 1152921504606846975L)) {
            return ChannelResult.INSTANCE.m390failurePtdJZtk();
        }
        Object obj = BufferedChannelKt.i;
        ChannelSegment channelSegment2 = (ChannelSegment) x().get(this);
        while (!isClosedForReceive()) {
            long andIncrement = y().getAndIncrement(this);
            int i2 = BufferedChannelKt.SEGMENT_SIZE;
            long j4 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (channelSegment2.id != j4) {
                ChannelSegment channelSegmentP = p(j4, channelSegment2);
                if (channelSegmentP == null) {
                    continue;
                } else {
                    channelSegment = channelSegmentP;
                }
            } else {
                channelSegment = channelSegment2;
            }
            Object objW0 = w0(channelSegment, i3, andIncrement, obj);
            if (objW0 == BufferedChannelKt.k) {
                Waiter waiter = obj instanceof Waiter ? (Waiter) obj : null;
                if (waiter != null) {
                    Z(waiter, channelSegment, i3);
                }
                waitExpandBufferCompletion$kotlinx_coroutines_core(andIncrement);
                channelSegment.onSlotCleaned();
                return ChannelResult.INSTANCE.m390failurePtdJZtk();
            }
            if (objW0 != BufferedChannelKt.m) {
                if (objW0 == BufferedChannelKt.l) {
                    throw new IllegalStateException("unexpected");
                }
                channelSegment.cleanPrev();
                return ChannelResult.INSTANCE.m391successJP2dKIU(objW0);
            }
            if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                channelSegment.cleanPrev();
            }
            channelSegment2 = channelSegment;
        }
        return ChannelResult.INSTANCE.m389closedJP2dKIU(getCloseCause());
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @NotNull
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo366trySendJP2dKIU(E element) {
        ChannelSegment channelSegment;
        if (r0(c.get(this))) {
            return ChannelResult.INSTANCE.m390failurePtdJZtk();
        }
        Object obj = BufferedChannelKt.h;
        ChannelSegment channelSegment2 = (ChannelSegment) g.get(this);
        while (true) {
            long andIncrement = c.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zI = I(andIncrement);
            int i2 = BufferedChannelKt.SEGMENT_SIZE;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (channelSegment2.id != j3) {
                ChannelSegment channelSegmentQ = q(j3, channelSegment2);
                if (channelSegmentQ != null) {
                    channelSegment = channelSegmentQ;
                } else if (zI) {
                    break;
                }
            } else {
                channelSegment = channelSegment2;
            }
            int iY0 = y0(channelSegment, i3, element, j2, obj, zI);
            if (iY0 == 0) {
                channelSegment.cleanPrev();
            } else if (iY0 != 1) {
                if (iY0 == 2) {
                    if (zI) {
                        channelSegment.onSlotCleaned();
                        break;
                    }
                    Waiter waiter = obj instanceof Waiter ? (Waiter) obj : null;
                    if (waiter != null) {
                        a0(waiter, channelSegment, i3);
                    }
                    channelSegment.onSlotCleaned();
                    return ChannelResult.INSTANCE.m390failurePtdJZtk();
                }
                if (iY0 == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iY0 == 4) {
                    if (j2 >= getReceiversCounter$kotlinx_coroutines_core()) {
                        break;
                    }
                    channelSegment.cleanPrev();
                    break;
                }
                if (iY0 == 5) {
                    channelSegment.cleanPrev();
                }
                channelSegment2 = channelSegment;
            }
            return ChannelResult.INSTANCE.m391successJP2dKIU(Unit.INSTANCE);
        }
        return ChannelResult.INSTANCE.m389closedJP2dKIU(getSendException());
    }

    @NotNull
    /* JADX INFO: renamed from: trySendDropOldest-JP2dKIU, reason: not valid java name */
    public final Object m371trySendDropOldestJP2dKIU(E element) {
        ChannelSegment channelSegment;
        Object obj = BufferedChannelKt.BUFFERED;
        ChannelSegment channelSegment2 = (ChannelSegment) g.get(this);
        while (true) {
            long andIncrement = c.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zI = I(andIncrement);
            int i2 = BufferedChannelKt.SEGMENT_SIZE;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (channelSegment2.id != j3) {
                ChannelSegment channelSegmentQ = q(j3, channelSegment2);
                if (channelSegmentQ != null) {
                    channelSegment = channelSegmentQ;
                } else if (zI) {
                    return ChannelResult.INSTANCE.m389closedJP2dKIU(getSendException());
                }
            } else {
                channelSegment = channelSegment2;
            }
            int iY0 = y0(channelSegment, i3, element, j2, obj, zI);
            if (iY0 == 0) {
                channelSegment.cleanPrev();
                return ChannelResult.INSTANCE.m391successJP2dKIU(Unit.INSTANCE);
            }
            if (iY0 == 1) {
                return ChannelResult.INSTANCE.m391successJP2dKIU(Unit.INSTANCE);
            }
            if (iY0 == 2) {
                if (zI) {
                    channelSegment.onSlotCleaned();
                    return ChannelResult.INSTANCE.m389closedJP2dKIU(getSendException());
                }
                Waiter waiter = obj instanceof Waiter ? (Waiter) obj : null;
                if (waiter != null) {
                    a0(waiter, channelSegment, i3);
                }
                dropFirstElementUntilTheSpecifiedCellIsInTheBuffer((channelSegment.id * ((long) i2)) + ((long) i3));
                return ChannelResult.INSTANCE.m391successJP2dKIU(Unit.INSTANCE);
            }
            if (iY0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iY0 == 4) {
                if (j2 < getReceiversCounter$kotlinx_coroutines_core()) {
                    channelSegment.cleanPrev();
                }
                return ChannelResult.INSTANCE.m389closedJP2dKIU(getSendException());
            }
            if (iY0 == 5) {
                channelSegment.cleanPrev();
            }
            channelSegment2 = channelSegment;
        }
    }

    public final boolean u0(ChannelSegment<E> segment, int index, long b) {
        Object state$kotlinx_coroutines_core = segment.getState$kotlinx_coroutines_core(index);
        if (!(state$kotlinx_coroutines_core instanceof Waiter) || b < d.get(this) || !segment.casState$kotlinx_coroutines_core(index, state$kotlinx_coroutines_core, BufferedChannelKt.e)) {
            return v0(segment, index, b);
        }
        if (t0(state$kotlinx_coroutines_core, segment, index)) {
            segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.BUFFERED);
            return true;
        }
        segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.h);
        segment.onCancelledRequest(index, false);
        return false;
    }

    public final boolean v0(ChannelSegment<E> segment, int index, long b) {
        while (true) {
            Object state$kotlinx_coroutines_core = segment.getState$kotlinx_coroutines_core(index);
            if (state$kotlinx_coroutines_core instanceof Waiter) {
                if (b < d.get(this)) {
                    if (segment.casState$kotlinx_coroutines_core(index, state$kotlinx_coroutines_core, new WaiterEB((Waiter) state$kotlinx_coroutines_core))) {
                        return true;
                    }
                } else if (segment.casState$kotlinx_coroutines_core(index, state$kotlinx_coroutines_core, BufferedChannelKt.e)) {
                    if (t0(state$kotlinx_coroutines_core, segment, index)) {
                        segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.BUFFERED);
                        return true;
                    }
                    segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.h);
                    segment.onCancelledRequest(index, false);
                    return false;
                }
            } else {
                if (state$kotlinx_coroutines_core == BufferedChannelKt.h) {
                    return false;
                }
                if (state$kotlinx_coroutines_core == null) {
                    if (segment.casState$kotlinx_coroutines_core(index, state$kotlinx_coroutines_core, BufferedChannelKt.c)) {
                        return true;
                    }
                } else {
                    if (state$kotlinx_coroutines_core == BufferedChannelKt.BUFFERED || state$kotlinx_coroutines_core == BufferedChannelKt.f || state$kotlinx_coroutines_core == BufferedChannelKt.g || state$kotlinx_coroutines_core == BufferedChannelKt.i || state$kotlinx_coroutines_core == BufferedChannelKt.getCHANNEL_CLOSED()) {
                        return true;
                    }
                    if (state$kotlinx_coroutines_core != BufferedChannelKt.d) {
                        throw new IllegalStateException(("Unexpected cell state: " + state$kotlinx_coroutines_core).toString());
                    }
                }
            }
        }
    }

    public final Throwable w() {
        Throwable closeCause = getCloseCause();
        return closeCause == null ? new ClosedReceiveChannelException(ChannelsKt.DEFAULT_CLOSE_MESSAGE) : closeCause;
    }

    public final Object w0(ChannelSegment<E> segment, int index, long r, Object waiter) {
        Object state$kotlinx_coroutines_core = segment.getState$kotlinx_coroutines_core(index);
        if (state$kotlinx_coroutines_core == null) {
            if (r >= (c.get(this) & 1152921504606846975L)) {
                if (waiter == null) {
                    return BufferedChannelKt.l;
                }
                if (segment.casState$kotlinx_coroutines_core(index, state$kotlinx_coroutines_core, waiter)) {
                    n();
                    return BufferedChannelKt.k;
                }
            }
        } else if (state$kotlinx_coroutines_core == BufferedChannelKt.BUFFERED && segment.casState$kotlinx_coroutines_core(index, state$kotlinx_coroutines_core, BufferedChannelKt.g)) {
            n();
            return segment.retrieveElement$kotlinx_coroutines_core(index);
        }
        return x0(segment, index, r, waiter);
    }

    public final void waitExpandBufferCompletion$kotlinx_coroutines_core(long globalIndex) {
        long j2;
        long j3;
        if (J()) {
            return;
        }
        while (s() <= globalIndex) {
        }
        int i2 = BufferedChannelKt.b;
        for (int i3 = 0; i3 < i2; i3++) {
            long jS = s();
            if (jS == (f.get(this) & DurationKt.MAX_MILLIS) && jS == s()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f;
        do {
            j2 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, BufferedChannelKt.a(j2 & DurationKt.MAX_MILLIS, true)));
        while (true) {
            long jS2 = s();
            long j4 = f.get(this);
            long j5 = j4 & DurationKt.MAX_MILLIS;
            boolean z = (4611686018427387904L & j4) != 0;
            if (jS2 == j5 && jS2 == s()) {
                break;
            } else if (!z) {
                f.compareAndSet(this, j4, BufferedChannelKt.a(j5, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f;
        do {
            j3 = atomicLongFieldUpdater2.get(this);
        } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, BufferedChannelKt.a(j3 & DurationKt.MAX_MILLIS, false)));
    }

    public final Object x0(ChannelSegment<E> segment, int index, long r, Object waiter) {
        while (true) {
            Object state$kotlinx_coroutines_core = segment.getState$kotlinx_coroutines_core(index);
            if (state$kotlinx_coroutines_core == null || state$kotlinx_coroutines_core == BufferedChannelKt.c) {
                if (r < (c.get(this) & 1152921504606846975L)) {
                    if (segment.casState$kotlinx_coroutines_core(index, state$kotlinx_coroutines_core, BufferedChannelKt.f)) {
                        n();
                        return BufferedChannelKt.m;
                    }
                } else {
                    if (waiter == null) {
                        return BufferedChannelKt.l;
                    }
                    if (segment.casState$kotlinx_coroutines_core(index, state$kotlinx_coroutines_core, waiter)) {
                        n();
                        return BufferedChannelKt.k;
                    }
                }
            } else {
                if (state$kotlinx_coroutines_core != BufferedChannelKt.BUFFERED) {
                    if (state$kotlinx_coroutines_core != BufferedChannelKt.h && state$kotlinx_coroutines_core != BufferedChannelKt.f) {
                        if (state$kotlinx_coroutines_core == BufferedChannelKt.getCHANNEL_CLOSED()) {
                            n();
                            return BufferedChannelKt.m;
                        }
                        if (state$kotlinx_coroutines_core != BufferedChannelKt.e && segment.casState$kotlinx_coroutines_core(index, state$kotlinx_coroutines_core, BufferedChannelKt.d)) {
                            boolean z = state$kotlinx_coroutines_core instanceof WaiterEB;
                            if (z) {
                                state$kotlinx_coroutines_core = ((WaiterEB) state$kotlinx_coroutines_core).waiter;
                            }
                            if (t0(state$kotlinx_coroutines_core, segment, index)) {
                                segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.g);
                                n();
                                return segment.retrieveElement$kotlinx_coroutines_core(index);
                            }
                            segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.h);
                            segment.onCancelledRequest(index, false);
                            if (z) {
                                n();
                            }
                            return BufferedChannelKt.m;
                        }
                    }
                    return BufferedChannelKt.m;
                }
                if (segment.casState$kotlinx_coroutines_core(index, state$kotlinx_coroutines_core, BufferedChannelKt.g)) {
                    n();
                    return segment.retrieveElement$kotlinx_coroutines_core(index);
                }
            }
        }
    }

    public final int y0(ChannelSegment<E> segment, int index, E element, long s, Object waiter, boolean closed) {
        segment.storeElement$kotlinx_coroutines_core(index, element);
        if (closed) {
            return z0(segment, index, element, s, waiter, closed);
        }
        Object state$kotlinx_coroutines_core = segment.getState$kotlinx_coroutines_core(index);
        if (state$kotlinx_coroutines_core == null) {
            if (h(s)) {
                if (segment.casState$kotlinx_coroutines_core(index, null, BufferedChannelKt.BUFFERED)) {
                    return 1;
                }
            } else {
                if (waiter == null) {
                    return 3;
                }
                if (segment.casState$kotlinx_coroutines_core(index, null, waiter)) {
                    return 2;
                }
            }
        } else if (state$kotlinx_coroutines_core instanceof Waiter) {
            segment.cleanElement$kotlinx_coroutines_core(index);
            if (s0(state$kotlinx_coroutines_core, element)) {
                segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.g);
                onReceiveDequeued();
                return 0;
            }
            if (segment.getAndSetState$kotlinx_coroutines_core(index, BufferedChannelKt.i) != BufferedChannelKt.i) {
                segment.onCancelledRequest(index, true);
            }
            return 5;
        }
        return z0(segment, index, element, s, waiter, closed);
    }

    public final int z0(ChannelSegment<E> segment, int index, E element, long s, Object waiter, boolean closed) {
        while (true) {
            Object state$kotlinx_coroutines_core = segment.getState$kotlinx_coroutines_core(index);
            if (state$kotlinx_coroutines_core == null) {
                if (!h(s) || closed) {
                    if (closed) {
                        if (segment.casState$kotlinx_coroutines_core(index, null, BufferedChannelKt.h)) {
                            segment.onCancelledRequest(index, false);
                            return 4;
                        }
                    } else {
                        if (waiter == null) {
                            return 3;
                        }
                        if (segment.casState$kotlinx_coroutines_core(index, null, waiter)) {
                            return 2;
                        }
                    }
                } else if (segment.casState$kotlinx_coroutines_core(index, null, BufferedChannelKt.BUFFERED)) {
                    return 1;
                }
            } else {
                if (state$kotlinx_coroutines_core != BufferedChannelKt.c) {
                    if (state$kotlinx_coroutines_core == BufferedChannelKt.i) {
                        segment.cleanElement$kotlinx_coroutines_core(index);
                        return 5;
                    }
                    if (state$kotlinx_coroutines_core == BufferedChannelKt.f) {
                        segment.cleanElement$kotlinx_coroutines_core(index);
                        return 5;
                    }
                    if (state$kotlinx_coroutines_core == BufferedChannelKt.getCHANNEL_CLOSED()) {
                        segment.cleanElement$kotlinx_coroutines_core(index);
                        m();
                        return 4;
                    }
                    segment.cleanElement$kotlinx_coroutines_core(index);
                    if (state$kotlinx_coroutines_core instanceof WaiterEB) {
                        state$kotlinx_coroutines_core = ((WaiterEB) state$kotlinx_coroutines_core).waiter;
                    }
                    if (s0(state$kotlinx_coroutines_core, element)) {
                        segment.setState$kotlinx_coroutines_core(index, BufferedChannelKt.g);
                        onReceiveDequeued();
                        return 0;
                    }
                    if (segment.getAndSetState$kotlinx_coroutines_core(index, BufferedChannelKt.i) != BufferedChannelKt.i) {
                        segment.onCancelledRequest(index, true);
                    }
                    return 5;
                }
                if (segment.casState$kotlinx_coroutines_core(index, state$kotlinx_coroutines_core, BufferedChannelKt.BUFFERED)) {
                    return 1;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final void cancel() {
        cancelImpl$kotlinx_coroutines_core(null);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final void cancel(@Nullable CancellationException cause) {
        cancelImpl$kotlinx_coroutines_core(cause);
    }

    public /* synthetic */ BufferedChannel(int i2, Function1 function1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? null : function1);
    }

    public static /* synthetic */ void getOnReceive$annotations() {
    }

    public static /* synthetic */ void getOnReceiveCatching$annotations() {
    }

    public static /* synthetic */ void getOnReceiveOrNull$annotations() {
    }

    public static /* synthetic */ void getOnSend$annotations() {
    }

    @ExperimentalCoroutinesApi
    public static /* synthetic */ void isClosedForReceive$annotations() {
    }

    @ExperimentalCoroutinesApi
    public static /* synthetic */ void isClosedForSend$annotations() {
    }

    @ExperimentalCoroutinesApi
    public static /* synthetic */ void isEmpty$annotations() {
    }

    public void onClosedIdempotent() {
    }

    public void onReceiveDequeued() {
    }

    public void onReceiveEnqueued() {
    }
}
