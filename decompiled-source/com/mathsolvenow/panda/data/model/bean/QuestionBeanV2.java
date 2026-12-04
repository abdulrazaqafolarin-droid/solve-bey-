package com.mathsolvenow.panda.data.model.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuestionBean.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\bR\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\u001b\u0010\u0013\u001a\u0017\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0014¢\u0006\u0002\b\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012#\b\u0002\u0010\u001e\u001a\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0018\u00010\u001f¢\u0006\u0002\b\u0016\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005\u0012#\b\u0002\u0010!\u001a\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0018\u00010\u001f¢\u0006\u0002\b\u0016\u0012\u0015\b\u0002\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001f¢\u0006\u0002\b\u0016\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0005\u0012#\b\u0002\u0010&\u001a\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0018\u00010\u001f¢\u0006\u0002\b\u0016\u0012\u000f\b\u0002\u0010'\u001a\t\u0018\u00010\u0015¢\u0006\u0002\b\u0016¢\u0006\u0004\b(\u0010)J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0005HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0005HÆ\u0003J\t\u0010V\u001a\u00020\u0005HÆ\u0003J\t\u0010W\u001a\u00020\nHÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00107J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\t\u0010\\\u001a\u00020\u0005HÆ\u0003J\t\u0010]\u001a\u00020\u0005HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001e\u0010_\u001a\u0017\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0014¢\u0006\u0002\b\u0016HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J$\u0010g\u001a\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0018\u00010\u001f¢\u0006\u0002\b\u0016HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0005HÆ\u0003J$\u0010i\u001a\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0018\u00010\u001f¢\u0006\u0002\b\u0016HÆ\u0003J\u0016\u0010j\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001f¢\u0006\u0002\b\u0016HÆ\u0003J\u0010\u0010k\u001a\u0004\u0018\u00010$HÆ\u0003¢\u0006\u0002\u0010LJ\u000b\u0010l\u001a\u0004\u0018\u00010\u0005HÆ\u0003J$\u0010m\u001a\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0018\u00010\u001f¢\u0006\u0002\b\u0016HÆ\u0003J\u0010\u0010n\u001a\t\u0018\u00010\u0015¢\u0006\u0002\b\u0016HÆ\u0003JÄ\u0003\u0010o\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u001d\b\u0002\u0010\u0013\u001a\u0017\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0014¢\u0006\u0002\b\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052#\b\u0002\u0010\u001e\u001a\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0018\u00010\u001f¢\u0006\u0002\b\u00162\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00052#\b\u0002\u0010!\u001a\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0018\u00010\u001f¢\u0006\u0002\b\u00162\u0015\b\u0002\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001f¢\u0006\u0002\b\u00162\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052#\b\u0002\u0010&\u001a\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0018\u00010\u001f¢\u0006\u0002\b\u00162\u000f\b\u0002\u0010'\u001a\t\u0018\u00010\u0015¢\u0006\u0002\b\u0016HÆ\u0001¢\u0006\u0002\u0010pJ\u0006\u0010q\u001a\u00020\u0003J\u0013\u0010r\u001a\u00020$2\b\u0010s\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010t\u001a\u00020\u0003HÖ\u0001J\t\u0010u\u001a\u00020\u0005HÖ\u0001J\u0016\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020y2\u0006\u0010z\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010+R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010-R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010-R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010-R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00108\u001a\u0004\b6\u00107R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010-R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010-R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010-R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010-R&\u0010\u0013\u001a\u0017\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0014¢\u0006\u0002\b\u0016¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010-R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b@\u0010-R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010-R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u0010-R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010-R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bD\u0010-R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bE\u0010-R,\u0010\u001e\u001a\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0018\u00010\u001f¢\u0006\u0002\b\u0016¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bH\u0010-R,\u0010!\u001a\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0018\u00010\u001f¢\u0006\u0002\b\u0016¢\u0006\b\n\u0000\u001a\u0004\bI\u0010GR\u001e\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001f¢\u0006\u0002\b\u0016¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010GR\u0015\u0010#\u001a\u0004\u0018\u00010$¢\u0006\n\n\u0002\u0010M\u001a\u0004\bK\u0010LR\u0013\u0010%\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bN\u0010-R,\u0010&\u001a\u001d\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0018\u00010\u001f¢\u0006\u0002\b\u0016¢\u0006\b\n\u0000\u001a\u0004\bO\u0010GR\u0018\u0010'\u001a\t\u0018\u00010\u0015¢\u0006\u0002\b\u0016¢\u0006\b\n\u0000\u001a\u0004\bP\u0010Q¨\u0006{"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/QuestionBeanV2;", "Landroid/os/Parcelable;", "messageType", "", "solvelyTime", "", "requestStatus", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "emoji", "responseTime", "", "questionText", "answer", "Lcom/mathsolvenow/panda/data/model/bean/Answer;", "answerStatus", "requestTime", "taskType", "content", "renderStyle", "answerJsonObject", "", "", "Lkotlinx/parcelize/RawValue;", "answerType", "answerId", V9EventType.ContentSection.THINKING, "htmlVideoStatus", "htmlVideoUrl", "htmlVideoCoverUrl", "htmlImageStatus", "htmlImages", "", "visualsStatus", "visualsImages", "displayModules", "hasHighlightAnnotation", "", "visualAnnotationsStatus", "visualAnnotations", "answerJsonWithReferences", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/Answer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/Object;)V", "getMessageType", "()I", "getSolvelyTime", "()Ljava/lang/String;", "getRequestStatus", "getQuestionId", "getEmoji", "getResponseTime", "()J", "getQuestionText", "getAnswer", "()Lcom/mathsolvenow/panda/data/model/bean/Answer;", "getAnswerStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRequestTime", "getTaskType", "getContent", "getRenderStyle", "getAnswerJsonObject", "()Ljava/util/Map;", "getAnswerType", "getAnswerId", "getThinking", "getHtmlVideoStatus", "getHtmlVideoUrl", "getHtmlVideoCoverUrl", "getHtmlImageStatus", "getHtmlImages", "()Ljava/util/List;", "getVisualsStatus", "getVisualsImages", "getDisplayModules", "getHasHighlightAnnotation", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getVisualAnnotationsStatus", "getVisualAnnotations", "getAnswerJsonWithReferences", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "copy", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/Answer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/Object;)Lcom/mathsolvenow/panda/data/model/bean/QuestionBeanV2;", "describeContents", "equals", "other", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class QuestionBeanV2 implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<QuestionBeanV2> CREATOR = new Creator();

    @Nullable
    private final Answer answer;

    @Nullable
    private final String answerId;

    @Nullable
    private final Map<String, Object> answerJsonObject;

    @Nullable
    private final Object answerJsonWithReferences;

    @Nullable
    private final Integer answerStatus;

    @Nullable
    private final String answerType;

    @NotNull
    private final String content;

    @Nullable
    private final List<String> displayModules;

    @NotNull
    private final String emoji;

    @Nullable
    private final Boolean hasHighlightAnnotation;

    @Nullable
    private final String htmlImageStatus;

    @Nullable
    private final List<Map<String, Object>> htmlImages;

    @Nullable
    private final String htmlVideoCoverUrl;

    @Nullable
    private final String htmlVideoStatus;

    @Nullable
    private final String htmlVideoUrl;
    private final int messageType;

    @NotNull
    private final String questionId;

    @NotNull
    private final String questionText;

    @Nullable
    private final String renderStyle;
    private final int requestStatus;

    @NotNull
    private final String requestTime;
    private final long responseTime;

    @NotNull
    private final String solvelyTime;

    @NotNull
    private final String taskType;

    @Nullable
    private final String thinking;

    @Nullable
    private final List<Map<String, Object>> visualAnnotations;

    @Nullable
    private final String visualAnnotationsStatus;

    @Nullable
    private final List<Map<String, Object>> visualsImages;

    @Nullable
    private final String visualsStatus;

    /* JADX INFO: compiled from: QuestionBean.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<QuestionBeanV2> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuestionBeanV2 createFromParcel(Parcel parcel) {
            String str;
            LinkedHashMap linkedHashMap;
            LinkedHashMap linkedHashMap2;
            Integer num;
            String str2;
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            Boolean boolValueOf;
            ArrayList arrayList4;
            ArrayList arrayList5;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            int i2 = parcel.readInt();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            long j = parcel.readLong();
            String string4 = parcel.readString();
            Answer answerCreateFromParcel = parcel.readInt() == 0 ? null : Answer.CREATOR.createFromParcel(parcel);
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            if (parcel.readInt() == 0) {
                str = string6;
                linkedHashMap = null;
            } else {
                int i3 = parcel.readInt();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(i3);
                int i4 = 0;
                while (i4 != i3) {
                    linkedHashMap3.put(parcel.readString(), parcel.readValue(QuestionBeanV2.class.getClassLoader()));
                    i4++;
                    i3 = i3;
                    string6 = string6;
                }
                str = string6;
                linkedHashMap = linkedHashMap3;
            }
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap2 = linkedHashMap;
                num = numValueOf;
                str2 = string5;
                arrayList = null;
            } else {
                int i5 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i5);
                int i6 = 0;
                while (i6 != i5) {
                    int i7 = i5;
                    int i8 = parcel.readInt();
                    LinkedHashMap linkedHashMap4 = linkedHashMap;
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap(i8);
                    String str3 = string5;
                    int i9 = 0;
                    while (i9 != i8) {
                        linkedHashMap5.put(parcel.readString(), parcel.readValue(QuestionBeanV2.class.getClassLoader()));
                        i9++;
                        i8 = i8;
                        numValueOf = numValueOf;
                    }
                    arrayList6.add(linkedHashMap5);
                    i6++;
                    i5 = i7;
                    linkedHashMap = linkedHashMap4;
                    string5 = str3;
                }
                linkedHashMap2 = linkedHashMap;
                num = numValueOf;
                str2 = string5;
                arrayList = arrayList6;
            }
            String string16 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList2 = arrayList;
                arrayList3 = null;
            } else {
                int i10 = parcel.readInt();
                ArrayList arrayList7 = new ArrayList(i10);
                int i11 = 0;
                while (i11 != i10) {
                    int i12 = parcel.readInt();
                    LinkedHashMap linkedHashMap6 = new LinkedHashMap(i12);
                    int i13 = i10;
                    int i14 = 0;
                    while (i14 != i12) {
                        linkedHashMap6.put(parcel.readString(), parcel.readValue(QuestionBeanV2.class.getClassLoader()));
                        i14++;
                        i12 = i12;
                        arrayList = arrayList;
                    }
                    arrayList7.add(linkedHashMap6);
                    i11++;
                    i10 = i13;
                }
                arrayList2 = arrayList;
                arrayList3 = arrayList7;
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string17 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList4 = arrayList3;
                arrayList5 = null;
            } else {
                int i15 = parcel.readInt();
                ArrayList arrayList8 = new ArrayList(i15);
                int i16 = 0;
                while (i16 != i15) {
                    int i17 = parcel.readInt();
                    LinkedHashMap linkedHashMap7 = new LinkedHashMap(i17);
                    int i18 = i15;
                    int i19 = 0;
                    while (i19 != i17) {
                        linkedHashMap7.put(parcel.readString(), parcel.readValue(QuestionBeanV2.class.getClassLoader()));
                        i19++;
                        i17 = i17;
                        arrayList3 = arrayList3;
                    }
                    arrayList8.add(linkedHashMap7);
                    i16++;
                    i15 = i18;
                }
                arrayList4 = arrayList3;
                arrayList5 = arrayList8;
            }
            return new QuestionBeanV2(i, string, i2, string2, string3, j, string4, answerCreateFromParcel, num, str2, str, string7, string8, linkedHashMap2, string9, string10, string11, string12, string13, string14, string15, arrayList2, string16, arrayList4, arrayListCreateStringArrayList, boolValueOf, string17, arrayList5, parcel.readValue(QuestionBeanV2.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuestionBeanV2[] newArray(int i) {
            return new QuestionBeanV2[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QuestionBeanV2(int i, @NotNull String str, int i2, @NotNull String str2, @NotNull String str3, long j, @NotNull String str4, @Nullable Answer answer, @Nullable Integer num, @NotNull String str5, @NotNull String str6, @NotNull String str7, @Nullable String str8, @Nullable Map<String, ? extends Object> map, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable List<? extends Map<String, ? extends Object>> list, @Nullable String str16, @Nullable List<? extends Map<String, ? extends Object>> list2, @Nullable List<String> list3, @Nullable Boolean bool, @Nullable String str17, @Nullable List<? extends Map<String, ? extends Object>> list4, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(str, "solvelyTime");
        Intrinsics.checkNotNullParameter(str2, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str3, "emoji");
        Intrinsics.checkNotNullParameter(str4, "questionText");
        Intrinsics.checkNotNullParameter(str5, "requestTime");
        Intrinsics.checkNotNullParameter(str6, "taskType");
        Intrinsics.checkNotNullParameter(str7, "content");
        this.messageType = i;
        this.solvelyTime = str;
        this.requestStatus = i2;
        this.questionId = str2;
        this.emoji = str3;
        this.responseTime = j;
        this.questionText = str4;
        this.answer = answer;
        this.answerStatus = num;
        this.requestTime = str5;
        this.taskType = str6;
        this.content = str7;
        this.renderStyle = str8;
        this.answerJsonObject = map;
        this.answerType = str9;
        this.answerId = str10;
        this.thinking = str11;
        this.htmlVideoStatus = str12;
        this.htmlVideoUrl = str13;
        this.htmlVideoCoverUrl = str14;
        this.htmlImageStatus = str15;
        this.htmlImages = list;
        this.visualsStatus = str16;
        this.visualsImages = list2;
        this.displayModules = list3;
        this.hasHighlightAnnotation = bool;
        this.visualAnnotationsStatus = str17;
        this.visualAnnotations = list4;
        this.answerJsonWithReferences = obj;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMessageType() {
        return this.messageType;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRequestTime() {
        return this.requestTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTaskType() {
        return this.taskType;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getRenderStyle() {
        return this.renderStyle;
    }

    @Nullable
    public final Map<String, Object> component14() {
        return this.answerJsonObject;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getAnswerType() {
        return this.answerType;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getAnswerId() {
        return this.answerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getThinking() {
        return this.thinking;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getHtmlVideoStatus() {
        return this.htmlVideoStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getHtmlVideoUrl() {
        return this.htmlVideoUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSolvelyTime() {
        return this.solvelyTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getHtmlVideoCoverUrl() {
        return this.htmlVideoCoverUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getHtmlImageStatus() {
        return this.htmlImageStatus;
    }

    @Nullable
    public final List<Map<String, Object>> component22() {
        return this.htmlImages;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getVisualsStatus() {
        return this.visualsStatus;
    }

    @Nullable
    public final List<Map<String, Object>> component24() {
        return this.visualsImages;
    }

    @Nullable
    public final List<String> component25() {
        return this.displayModules;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Boolean getHasHighlightAnnotation() {
        return this.hasHighlightAnnotation;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getVisualAnnotationsStatus() {
        return this.visualAnnotationsStatus;
    }

    @Nullable
    public final List<Map<String, Object>> component28() {
        return this.visualAnnotations;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Object getAnswerJsonWithReferences() {
        return this.answerJsonWithReferences;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRequestStatus() {
        return this.requestStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEmoji() {
        return this.emoji;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getResponseTime() {
        return this.responseTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Answer getAnswer() {
        return this.answer;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getAnswerStatus() {
        return this.answerStatus;
    }

    @NotNull
    public final QuestionBeanV2 copy(int messageType, @NotNull String solvelyTime, int requestStatus, @NotNull String questionId, @NotNull String emoji, long responseTime, @NotNull String questionText, @Nullable Answer answer, @Nullable Integer answerStatus, @NotNull String requestTime, @NotNull String taskType, @NotNull String content, @Nullable String renderStyle, @Nullable Map<String, ? extends Object> answerJsonObject, @Nullable String answerType, @Nullable String answerId, @Nullable String thinking, @Nullable String htmlVideoStatus, @Nullable String htmlVideoUrl, @Nullable String htmlVideoCoverUrl, @Nullable String htmlImageStatus, @Nullable List<? extends Map<String, ? extends Object>> htmlImages, @Nullable String visualsStatus, @Nullable List<? extends Map<String, ? extends Object>> visualsImages, @Nullable List<String> displayModules, @Nullable Boolean hasHighlightAnnotation, @Nullable String visualAnnotationsStatus, @Nullable List<? extends Map<String, ? extends Object>> visualAnnotations, @Nullable Object answerJsonWithReferences) {
        Intrinsics.checkNotNullParameter(solvelyTime, "solvelyTime");
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        Intrinsics.checkNotNullParameter(requestTime, "requestTime");
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Intrinsics.checkNotNullParameter(content, "content");
        return new QuestionBeanV2(messageType, solvelyTime, requestStatus, questionId, emoji, responseTime, questionText, answer, answerStatus, requestTime, taskType, content, renderStyle, answerJsonObject, answerType, answerId, thinking, htmlVideoStatus, htmlVideoUrl, htmlVideoCoverUrl, htmlImageStatus, htmlImages, visualsStatus, visualsImages, displayModules, hasHighlightAnnotation, visualAnnotationsStatus, visualAnnotations, answerJsonWithReferences);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionBeanV2)) {
            return false;
        }
        QuestionBeanV2 questionBeanV2 = (QuestionBeanV2) other;
        return this.messageType == questionBeanV2.messageType && Intrinsics.areEqual(this.solvelyTime, questionBeanV2.solvelyTime) && this.requestStatus == questionBeanV2.requestStatus && Intrinsics.areEqual(this.questionId, questionBeanV2.questionId) && Intrinsics.areEqual(this.emoji, questionBeanV2.emoji) && this.responseTime == questionBeanV2.responseTime && Intrinsics.areEqual(this.questionText, questionBeanV2.questionText) && Intrinsics.areEqual(this.answer, questionBeanV2.answer) && Intrinsics.areEqual(this.answerStatus, questionBeanV2.answerStatus) && Intrinsics.areEqual(this.requestTime, questionBeanV2.requestTime) && Intrinsics.areEqual(this.taskType, questionBeanV2.taskType) && Intrinsics.areEqual(this.content, questionBeanV2.content) && Intrinsics.areEqual(this.renderStyle, questionBeanV2.renderStyle) && Intrinsics.areEqual(this.answerJsonObject, questionBeanV2.answerJsonObject) && Intrinsics.areEqual(this.answerType, questionBeanV2.answerType) && Intrinsics.areEqual(this.answerId, questionBeanV2.answerId) && Intrinsics.areEqual(this.thinking, questionBeanV2.thinking) && Intrinsics.areEqual(this.htmlVideoStatus, questionBeanV2.htmlVideoStatus) && Intrinsics.areEqual(this.htmlVideoUrl, questionBeanV2.htmlVideoUrl) && Intrinsics.areEqual(this.htmlVideoCoverUrl, questionBeanV2.htmlVideoCoverUrl) && Intrinsics.areEqual(this.htmlImageStatus, questionBeanV2.htmlImageStatus) && Intrinsics.areEqual(this.htmlImages, questionBeanV2.htmlImages) && Intrinsics.areEqual(this.visualsStatus, questionBeanV2.visualsStatus) && Intrinsics.areEqual(this.visualsImages, questionBeanV2.visualsImages) && Intrinsics.areEqual(this.displayModules, questionBeanV2.displayModules) && Intrinsics.areEqual(this.hasHighlightAnnotation, questionBeanV2.hasHighlightAnnotation) && Intrinsics.areEqual(this.visualAnnotationsStatus, questionBeanV2.visualAnnotationsStatus) && Intrinsics.areEqual(this.visualAnnotations, questionBeanV2.visualAnnotations) && Intrinsics.areEqual(this.answerJsonWithReferences, questionBeanV2.answerJsonWithReferences);
    }

    @Nullable
    public final Answer getAnswer() {
        return this.answer;
    }

    @Nullable
    public final String getAnswerId() {
        return this.answerId;
    }

    @Nullable
    public final Map<String, Object> getAnswerJsonObject() {
        return this.answerJsonObject;
    }

    @Nullable
    public final Object getAnswerJsonWithReferences() {
        return this.answerJsonWithReferences;
    }

    @Nullable
    public final Integer getAnswerStatus() {
        return this.answerStatus;
    }

    @Nullable
    public final String getAnswerType() {
        return this.answerType;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final List<String> getDisplayModules() {
        return this.displayModules;
    }

    @NotNull
    public final String getEmoji() {
        return this.emoji;
    }

    @Nullable
    public final Boolean getHasHighlightAnnotation() {
        return this.hasHighlightAnnotation;
    }

    @Nullable
    public final String getHtmlImageStatus() {
        return this.htmlImageStatus;
    }

    @Nullable
    public final List<Map<String, Object>> getHtmlImages() {
        return this.htmlImages;
    }

    @Nullable
    public final String getHtmlVideoCoverUrl() {
        return this.htmlVideoCoverUrl;
    }

    @Nullable
    public final String getHtmlVideoStatus() {
        return this.htmlVideoStatus;
    }

    @Nullable
    public final String getHtmlVideoUrl() {
        return this.htmlVideoUrl;
    }

    public final int getMessageType() {
        return this.messageType;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final String getQuestionText() {
        return this.questionText;
    }

    @Nullable
    public final String getRenderStyle() {
        return this.renderStyle;
    }

    public final int getRequestStatus() {
        return this.requestStatus;
    }

    @NotNull
    public final String getRequestTime() {
        return this.requestTime;
    }

    public final long getResponseTime() {
        return this.responseTime;
    }

    @NotNull
    public final String getSolvelyTime() {
        return this.solvelyTime;
    }

    @NotNull
    public final String getTaskType() {
        return this.taskType;
    }

    @Nullable
    public final String getThinking() {
        return this.thinking;
    }

    @Nullable
    public final List<Map<String, Object>> getVisualAnnotations() {
        return this.visualAnnotations;
    }

    @Nullable
    public final String getVisualAnnotationsStatus() {
        return this.visualAnnotationsStatus;
    }

    @Nullable
    public final List<Map<String, Object>> getVisualsImages() {
        return this.visualsImages;
    }

    @Nullable
    public final String getVisualsStatus() {
        return this.visualsStatus;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Integer.hashCode(this.messageType) * 31) + this.solvelyTime.hashCode()) * 31) + Integer.hashCode(this.requestStatus)) * 31) + this.questionId.hashCode()) * 31) + this.emoji.hashCode()) * 31) + Long.hashCode(this.responseTime)) * 31) + this.questionText.hashCode()) * 31;
        Answer answer = this.answer;
        int iHashCode2 = (iHashCode + (answer == null ? 0 : answer.hashCode())) * 31;
        Integer num = this.answerStatus;
        int iHashCode3 = (((((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.requestTime.hashCode()) * 31) + this.taskType.hashCode()) * 31) + this.content.hashCode()) * 31;
        String str = this.renderStyle;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map = this.answerJsonObject;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.answerType;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.answerId;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.thinking;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.htmlVideoStatus;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.htmlVideoUrl;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.htmlVideoCoverUrl;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.htmlImageStatus;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<Map<String, Object>> list = this.htmlImages;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        String str9 = this.visualsStatus;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List<Map<String, Object>> list2 = this.visualsImages;
        int iHashCode15 = (iHashCode14 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.displayModules;
        int iHashCode16 = (iHashCode15 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool = this.hasHighlightAnnotation;
        int iHashCode17 = (iHashCode16 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str10 = this.visualAnnotationsStatus;
        int iHashCode18 = (iHashCode17 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List<Map<String, Object>> list4 = this.visualAnnotations;
        int iHashCode19 = (iHashCode18 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Object obj = this.answerJsonWithReferences;
        return iHashCode19 + (obj != null ? obj.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "QuestionBeanV2(messageType=" + this.messageType + ", solvelyTime=" + this.solvelyTime + ", requestStatus=" + this.requestStatus + ", questionId=" + this.questionId + ", emoji=" + this.emoji + ", responseTime=" + this.responseTime + ", questionText=" + this.questionText + ", answer=" + this.answer + ", answerStatus=" + this.answerStatus + ", requestTime=" + this.requestTime + ", taskType=" + this.taskType + ", content=" + this.content + ", renderStyle=" + this.renderStyle + ", answerJsonObject=" + this.answerJsonObject + ", answerType=" + this.answerType + ", answerId=" + this.answerId + ", thinking=" + this.thinking + ", htmlVideoStatus=" + this.htmlVideoStatus + ", htmlVideoUrl=" + this.htmlVideoUrl + ", htmlVideoCoverUrl=" + this.htmlVideoCoverUrl + ", htmlImageStatus=" + this.htmlImageStatus + ", htmlImages=" + this.htmlImages + ", visualsStatus=" + this.visualsStatus + ", visualsImages=" + this.visualsImages + ", displayModules=" + this.displayModules + ", hasHighlightAnnotation=" + this.hasHighlightAnnotation + ", visualAnnotationsStatus=" + this.visualAnnotationsStatus + ", visualAnnotations=" + this.visualAnnotations + ", answerJsonWithReferences=" + this.answerJsonWithReferences + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.messageType);
        dest.writeString(this.solvelyTime);
        dest.writeInt(this.requestStatus);
        dest.writeString(this.questionId);
        dest.writeString(this.emoji);
        dest.writeLong(this.responseTime);
        dest.writeString(this.questionText);
        Answer answer = this.answer;
        if (answer == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            answer.writeToParcel(dest, flags);
        }
        Integer num = this.answerStatus;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.requestTime);
        dest.writeString(this.taskType);
        dest.writeString(this.content);
        dest.writeString(this.renderStyle);
        Map<String, Object> map = this.answerJsonObject;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeValue(entry.getValue());
            }
        }
        dest.writeString(this.answerType);
        dest.writeString(this.answerId);
        dest.writeString(this.thinking);
        dest.writeString(this.htmlVideoStatus);
        dest.writeString(this.htmlVideoUrl);
        dest.writeString(this.htmlVideoCoverUrl);
        dest.writeString(this.htmlImageStatus);
        List<Map<String, Object>> list = this.htmlImages;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            for (Map<String, Object> map2 : list) {
                dest.writeInt(map2.size());
                for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                    dest.writeString(entry2.getKey());
                    dest.writeValue(entry2.getValue());
                }
            }
        }
        dest.writeString(this.visualsStatus);
        List<Map<String, Object>> list2 = this.visualsImages;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            for (Map<String, Object> map3 : list2) {
                dest.writeInt(map3.size());
                for (Map.Entry<String, Object> entry3 : map3.entrySet()) {
                    dest.writeString(entry3.getKey());
                    dest.writeValue(entry3.getValue());
                }
            }
        }
        dest.writeStringList(this.displayModules);
        Boolean bool = this.hasHighlightAnnotation;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.visualAnnotationsStatus);
        List<Map<String, Object>> list3 = this.visualAnnotations;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            for (Map<String, Object> map4 : list3) {
                dest.writeInt(map4.size());
                for (Map.Entry<String, Object> entry4 : map4.entrySet()) {
                    dest.writeString(entry4.getKey());
                    dest.writeValue(entry4.getValue());
                }
            }
        }
        dest.writeValue(this.answerJsonWithReferences);
    }

    public /* synthetic */ QuestionBeanV2(int i, String str, int i2, String str2, String str3, long j, String str4, Answer answer, Integer num, String str5, String str6, String str7, String str8, Map map, String str9, String str10, String str11, String str12, String str13, String str14, String str15, List list, String str16, List list2, List list3, Boolean bool, String str17, List list4, Object obj, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, i2, str2, str3, j, str4, answer, num, str5, str6, str7, str8, map, str9, str10, (i3 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : str11, (i3 & 131072) != 0 ? null : str12, (i3 & 262144) != 0 ? null : str13, (i3 & 524288) != 0 ? null : str14, (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : str15, (i3 & 2097152) != 0 ? null : list, (i3 & 4194304) != 0 ? null : str16, (i3 & 8388608) != 0 ? null : list2, (i3 & C.DEFAULT_MUXED_BUFFER_SIZE) != 0 ? null : list3, (i3 & 33554432) != 0 ? null : bool, (i3 & 67108864) != 0 ? null : str17, (i3 & 134217728) != 0 ? null : list4, (i3 & 268435456) != 0 ? null : obj);
    }
}
