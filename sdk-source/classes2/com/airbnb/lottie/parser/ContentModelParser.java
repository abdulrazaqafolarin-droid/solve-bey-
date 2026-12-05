package com.airbnb.lottie.parser;

import androidx.annotation.Nullable;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class ContentModelParser {
    public static final JsonReader.Options a = JsonReader.Options.of("ty", "d");

    @Nullable
    public static ContentModel a(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        ContentModel contentModelA;
        String strNextString;
        byte b = 1;
        jsonReader.beginObject();
        int iNextInt = 2;
        while (true) {
            contentModelA = null;
            if (!jsonReader.hasNext()) {
                strNextString = null;
                break;
            }
            int iSelectName = jsonReader.selectName(a);
            if (iSelectName == 0) {
                strNextString = jsonReader.nextString();
                break;
            }
            if (iSelectName != 1) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else {
                iNextInt = jsonReader.nextInt();
            }
        }
        if (strNextString == null) {
            return null;
        }
        switch (strNextString.hashCode()) {
            case 3239:
                b = !strNextString.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                if (!strNextString.equals("fl")) {
                    b = -1;
                }
                break;
            case 3295:
                b = !strNextString.equals("gf") ? (byte) -1 : (byte) 2;
                break;
            case 3307:
                b = !strNextString.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b = !strNextString.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b = !strNextString.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b = !strNextString.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b = !strNextString.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b = !strNextString.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b = !strNextString.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b = !strNextString.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b = !strNextString.equals(CmcdConfiguration.KEY_STREAM_TYPE) ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b = !strNextString.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b = !strNextString.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                contentModelA = CircleShapeParser.a(jsonReader, lottieComposition, iNextInt);
                break;
            case 1:
                contentModelA = ShapeFillParser.a(jsonReader, lottieComposition);
                break;
            case 2:
                contentModelA = GradientFillParser.a(jsonReader, lottieComposition);
                break;
            case 3:
                contentModelA = ShapeGroupParser.a(jsonReader, lottieComposition);
                break;
            case 4:
                contentModelA = GradientStrokeParser.a(jsonReader, lottieComposition);
                break;
            case 5:
                contentModelA = MergePathsParser.a(jsonReader);
                lottieComposition.addWarning("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                contentModelA = RectangleShapeParser.a(jsonReader, lottieComposition);
                break;
            case 7:
                contentModelA = RoundedCornersParser.a(jsonReader, lottieComposition);
                break;
            case 8:
                contentModelA = RepeaterParser.a(jsonReader, lottieComposition);
                break;
            case 9:
                contentModelA = ShapePathParser.a(jsonReader, lottieComposition);
                break;
            case 10:
                contentModelA = PolystarShapeParser.a(jsonReader, lottieComposition, iNextInt);
                break;
            case 11:
                contentModelA = ShapeStrokeParser.a(jsonReader, lottieComposition);
                break;
            case 12:
                contentModelA = ShapeTrimPathParser.a(jsonReader, lottieComposition);
                break;
            case 13:
                contentModelA = AnimatableTransformParser.parse(jsonReader, lottieComposition);
                break;
            default:
                Logger.warning("Unknown shape type " + strNextString);
                break;
        }
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return contentModelA;
    }
}
