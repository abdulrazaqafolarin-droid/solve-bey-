package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.StreamReadCapability;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ContainerNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.RawValue;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: JsonNodeDeserializer.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
abstract class BaseNodeDeserializer<T extends JsonNode> extends StdDeserializer<T> {
    protected final Boolean _supportsUpdates;

    /* JADX INFO: compiled from: JsonNodeDeserializer.java */
    public static final class ContainerStack {
        public ContainerNode[] a;
        public int b;
        public int c;

        public ContainerNode a() {
            int i = this.b;
            if (i == 0) {
                return null;
            }
            ContainerNode[] containerNodeArr = this.a;
            int i2 = i - 1;
            this.b = i2;
            return containerNodeArr[i2];
        }

        public void b(ContainerNode containerNode) {
            int i = this.b;
            int i2 = this.c;
            if (i < i2) {
                ContainerNode[] containerNodeArr = this.a;
                this.b = i + 1;
                containerNodeArr[i] = containerNode;
                return;
            }
            if (this.a == null) {
                this.c = 10;
                this.a = new ContainerNode[10];
            } else {
                int iMin = i2 + Math.min(4000, Math.max(20, i2 >> 1));
                this.c = iMin;
                this.a = (ContainerNode[]) Arrays.copyOf(this.a, iMin);
            }
            ContainerNode[] containerNodeArr2 = this.a;
            int i3 = this.b;
            this.b = i3 + 1;
            containerNodeArr2[i3] = containerNode;
        }
    }

    public BaseNodeDeserializer(Class<T> cls, Boolean bool) {
        super((Class<?>) cls);
        this._supportsUpdates = bool;
    }

    public final JsonNode _deserializeAnyScalar(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        JsonNodeFactory nodeFactory = deserializationContext.getNodeFactory();
        int iCurrentTokenId = jsonParser.currentTokenId();
        if (iCurrentTokenId == 2) {
            return nodeFactory.objectNode();
        }
        switch (iCurrentTokenId) {
            case 6:
                return nodeFactory.textNode(jsonParser.getText());
            case 7:
                return _fromInt(jsonParser, deserializationContext, nodeFactory);
            case 8:
                return _fromFloat(jsonParser, deserializationContext, nodeFactory);
            case 9:
                return nodeFactory.booleanNode(true);
            case 10:
                return nodeFactory.booleanNode(false);
            case 11:
                return nodeFactory.nullNode();
            case 12:
                return _fromEmbedded(jsonParser, deserializationContext);
            default:
                return (JsonNode) deserializationContext.handleUnexpectedToken(handledType(), jsonParser);
        }
    }

    public final ContainerNode<?> _deserializeContainerNoRecursion(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory, ContainerStack containerStack, ContainerNode<?> containerNode) throws IOException {
        JsonNode jsonNodeTextNode;
        int deserializationFeatures = deserializationContext.getDeserializationFeatures() & StdDeserializer.F_MASK_INT_COERCIONS;
        ContainerNode containerNodeObjectNode = containerNode;
        do {
            boolean z2 = true;
            if (!(containerNodeObjectNode instanceof ObjectNode)) {
                ArrayNode arrayNode = (ArrayNode) containerNodeObjectNode;
                while (true) {
                    JsonToken jsonTokenNextToken = jsonParser.nextToken();
                    if (jsonTokenNextToken == null) {
                        jsonTokenNextToken = JsonToken.NOT_AVAILABLE;
                    }
                    switch (jsonTokenNextToken.id()) {
                        case 1:
                            containerStack.b(containerNodeObjectNode);
                            containerNodeObjectNode = jsonNodeFactory.objectNode();
                            arrayNode.add(containerNodeObjectNode);
                            break;
                        case 2:
                        case 5:
                        default:
                            arrayNode.add(_deserializeRareScalar(jsonParser, deserializationContext));
                            break;
                        case 3:
                            containerStack.b(containerNodeObjectNode);
                            containerNodeObjectNode = jsonNodeFactory.arrayNode();
                            arrayNode.add(containerNodeObjectNode);
                            break;
                        case 4:
                            containerNodeObjectNode = containerStack.a();
                            break;
                        case 6:
                            arrayNode.add(jsonNodeFactory.textNode(jsonParser.getText()));
                            break;
                        case 7:
                            arrayNode.add(_fromInt(jsonParser, deserializationFeatures, jsonNodeFactory));
                            break;
                        case 8:
                            arrayNode.add(_fromFloat(jsonParser, deserializationContext, jsonNodeFactory));
                            break;
                        case 9:
                            arrayNode.add(jsonNodeFactory.booleanNode(true));
                            break;
                        case 10:
                            arrayNode.add(jsonNodeFactory.booleanNode(false));
                            break;
                        case 11:
                            arrayNode.add(jsonNodeFactory.nullNode());
                            break;
                    }
                }
            } else {
                ContainerNode containerNode2 = containerNodeObjectNode;
                ObjectNode objectNode = (ObjectNode) containerNodeObjectNode;
                String strNextFieldName = jsonParser.nextFieldName();
                while (true) {
                    if (strNextFieldName == null) {
                        containerNodeObjectNode = containerStack.a();
                    } else {
                        JsonToken jsonTokenNextToken2 = jsonParser.nextToken();
                        if (jsonTokenNextToken2 == null) {
                            jsonTokenNextToken2 = JsonToken.NOT_AVAILABLE;
                        }
                        int iId = jsonTokenNextToken2.id();
                        if (iId == z2) {
                            ObjectNode objectNode2 = objectNode;
                            ObjectNode objectNode3 = jsonNodeFactory.objectNode();
                            JsonNode jsonNodeReplace = objectNode2.replace(strNextFieldName, objectNode3);
                            if (jsonNodeReplace != null) {
                                _handleDuplicateField(jsonParser, deserializationContext, jsonNodeFactory, strNextFieldName, objectNode2, jsonNodeReplace, objectNode3);
                            }
                            containerStack.b(containerNode2);
                            objectNode = objectNode3;
                            containerNode2 = objectNode;
                        } else if (iId != 3) {
                            switch (iId) {
                                case 6:
                                    jsonNodeTextNode = jsonNodeFactory.textNode(jsonParser.getText());
                                    break;
                                case 7:
                                    jsonNodeTextNode = _fromInt(jsonParser, deserializationFeatures, jsonNodeFactory);
                                    break;
                                case 8:
                                    jsonNodeTextNode = _fromFloat(jsonParser, deserializationContext, jsonNodeFactory);
                                    break;
                                case 9:
                                    jsonNodeTextNode = jsonNodeFactory.booleanNode(z2);
                                    break;
                                case 10:
                                    jsonNodeTextNode = jsonNodeFactory.booleanNode(false);
                                    break;
                                case 11:
                                    jsonNodeTextNode = jsonNodeFactory.nullNode();
                                    break;
                                default:
                                    jsonNodeTextNode = _deserializeRareScalar(jsonParser, deserializationContext);
                                    break;
                            }
                            JsonNode jsonNode = jsonNodeTextNode;
                            JsonNode jsonNodeReplace2 = objectNode.replace(strNextFieldName, jsonNode);
                            if (jsonNodeReplace2 != null) {
                                _handleDuplicateField(jsonParser, deserializationContext, jsonNodeFactory, strNextFieldName, objectNode, jsonNodeReplace2, jsonNode);
                            }
                            objectNode = objectNode;
                        } else {
                            ObjectNode objectNode4 = objectNode;
                            ContainerNode containerNodeArrayNode = jsonNodeFactory.arrayNode();
                            JsonNode jsonNodeReplace3 = objectNode4.replace(strNextFieldName, containerNodeArrayNode);
                            if (jsonNodeReplace3 != null) {
                                _handleDuplicateField(jsonParser, deserializationContext, jsonNodeFactory, strNextFieldName, objectNode4, jsonNodeReplace3, containerNodeArrayNode);
                            }
                            containerStack.b(containerNode2);
                            containerNodeObjectNode = containerNodeArrayNode;
                        }
                        strNextFieldName = jsonParser.nextFieldName();
                        z2 = true;
                    }
                }
            }
        } while (containerNodeObjectNode != null);
        return containerNode;
    }

    public final ObjectNode _deserializeObjectAtName(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory, ContainerStack containerStack) throws IOException {
        JsonNode jsonNode_deserializeContainerNoRecursion;
        ObjectNode objectNode = jsonNodeFactory.objectNode();
        String strCurrentName = jsonParser.currentName();
        while (strCurrentName != null) {
            JsonToken jsonTokenNextToken = jsonParser.nextToken();
            if (jsonTokenNextToken == null) {
                jsonTokenNextToken = JsonToken.NOT_AVAILABLE;
            }
            int iId = jsonTokenNextToken.id();
            if (iId != 1) {
                jsonNode_deserializeContainerNoRecursion = iId != 3 ? _deserializeAnyScalar(jsonParser, deserializationContext) : _deserializeContainerNoRecursion(jsonParser, deserializationContext, jsonNodeFactory, containerStack, jsonNodeFactory.arrayNode());
            } else {
                jsonNode_deserializeContainerNoRecursion = _deserializeContainerNoRecursion(jsonParser, deserializationContext, jsonNodeFactory, containerStack, jsonNodeFactory.objectNode());
            }
            JsonNode jsonNode = jsonNode_deserializeContainerNoRecursion;
            JsonNode jsonNodeReplace = objectNode.replace(strCurrentName, jsonNode);
            if (jsonNodeReplace != null) {
                _handleDuplicateField(jsonParser, deserializationContext, jsonNodeFactory, strCurrentName, objectNode, jsonNodeReplace, jsonNode);
            }
            strCurrentName = jsonParser.nextFieldName();
        }
        return objectNode;
    }

    public final JsonNode _deserializeRareScalar(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        int iCurrentTokenId = jsonParser.currentTokenId();
        if (iCurrentTokenId == 2) {
            return deserializationContext.getNodeFactory().objectNode();
        }
        if (iCurrentTokenId != 8) {
            return iCurrentTokenId != 12 ? (JsonNode) deserializationContext.handleUnexpectedToken(handledType(), jsonParser) : _fromEmbedded(jsonParser, deserializationContext);
        }
        return _fromFloat(jsonParser, deserializationContext, deserializationContext.getNodeFactory());
    }

    public final JsonNode _fromEmbedded(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        JsonNodeFactory nodeFactory = deserializationContext.getNodeFactory();
        Object embeddedObject = jsonParser.getEmbeddedObject();
        if (embeddedObject == null) {
            return nodeFactory.nullNode();
        }
        if (embeddedObject.getClass() == byte[].class) {
            return nodeFactory.binaryNode((byte[]) embeddedObject);
        }
        if (embeddedObject instanceof RawValue) {
            return nodeFactory.rawValueNode((RawValue) embeddedObject);
        }
        return embeddedObject instanceof JsonNode ? (JsonNode) embeddedObject : nodeFactory.pojoNode(embeddedObject);
    }

    public final JsonNode _fromFloat(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        JsonParser.NumberType numberType = jsonParser.getNumberType();
        if (numberType == JsonParser.NumberType.BIG_DECIMAL) {
            return jsonNodeFactory.numberNode(jsonParser.getDecimalValue());
        }
        if (deserializationContext.isEnabled(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)) {
            return jsonParser.isNaN() ? jsonNodeFactory.numberNode(jsonParser.getDoubleValue()) : jsonNodeFactory.numberNode(jsonParser.getDecimalValue());
        }
        return numberType == JsonParser.NumberType.FLOAT ? jsonNodeFactory.numberNode(jsonParser.getFloatValue()) : jsonNodeFactory.numberNode(jsonParser.getDoubleValue());
    }

    public final JsonNode _fromInt(JsonParser jsonParser, int i, JsonNodeFactory jsonNodeFactory) throws IOException {
        if (i != 0) {
            return DeserializationFeature.USE_BIG_INTEGER_FOR_INTS.enabledIn(i) ? jsonNodeFactory.numberNode(jsonParser.getBigIntegerValue()) : jsonNodeFactory.numberNode(jsonParser.getLongValue());
        }
        JsonParser.NumberType numberType = jsonParser.getNumberType();
        if (numberType == JsonParser.NumberType.INT) {
            return jsonNodeFactory.numberNode(jsonParser.getIntValue());
        }
        return numberType == JsonParser.NumberType.LONG ? jsonNodeFactory.numberNode(jsonParser.getLongValue()) : jsonNodeFactory.numberNode(jsonParser.getBigIntegerValue());
    }

    public void _handleDuplicateField(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory, String str, ObjectNode objectNode, JsonNode jsonNode, JsonNode jsonNode2) throws IOException {
        if (deserializationContext.isEnabled(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY)) {
            deserializationContext.reportInputMismatch(JsonNode.class, "Duplicate field '%s' for `ObjectNode`: not allowed when `DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY` enabled", str);
        }
        if (deserializationContext.isEnabled(StreamReadCapability.DUPLICATE_PROPERTIES)) {
            if (jsonNode.isArray()) {
                ((ArrayNode) jsonNode).add(jsonNode2);
                objectNode.replace(str, jsonNode);
            } else {
                ArrayNode arrayNode = jsonNodeFactory.arrayNode();
                arrayNode.add(jsonNode);
                arrayNode.add(jsonNode2);
                objectNode.replace(str, arrayNode);
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) throws IOException {
        return typeDeserializer.deserializeTypedFromAny(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Untyped;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return this._supportsUpdates;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    public final JsonNode updateObject(JsonParser jsonParser, DeserializationContext deserializationContext, ObjectNode objectNode, ContainerStack containerStack) throws IOException {
        String strCurrentName;
        int iId;
        JsonNode jsonNode_deserializeContainerNoRecursion;
        if (jsonParser.isExpectedStartObjectToken()) {
            strCurrentName = jsonParser.nextFieldName();
        } else {
            if (!jsonParser.hasToken(JsonToken.FIELD_NAME)) {
                return deserialize(jsonParser, deserializationContext);
            }
            strCurrentName = jsonParser.currentName();
        }
        JsonNodeFactory nodeFactory = deserializationContext.getNodeFactory();
        while (strCurrentName != null) {
            JsonToken jsonTokenNextToken = jsonParser.nextToken();
            JsonNode jsonNode = objectNode.get(strCurrentName);
            if (jsonNode == null) {
                if (jsonTokenNextToken == null) {
                    jsonTokenNextToken = JsonToken.NOT_AVAILABLE;
                }
                iId = jsonTokenNextToken.id();
                if (iId == 1) {
                    jsonNode_deserializeContainerNoRecursion = _deserializeContainerNoRecursion(jsonParser, deserializationContext, nodeFactory, containerStack, nodeFactory.objectNode());
                } else if (iId == 3) {
                    jsonNode_deserializeContainerNoRecursion = _deserializeContainerNoRecursion(jsonParser, deserializationContext, nodeFactory, containerStack, nodeFactory.arrayNode());
                } else if (iId == 6) {
                    jsonNode_deserializeContainerNoRecursion = nodeFactory.textNode(jsonParser.getText());
                } else if (iId != 7) {
                    switch (iId) {
                        case 9:
                            jsonNode_deserializeContainerNoRecursion = nodeFactory.booleanNode(true);
                            break;
                        case 10:
                            jsonNode_deserializeContainerNoRecursion = nodeFactory.booleanNode(false);
                            break;
                        case 11:
                            jsonNode_deserializeContainerNoRecursion = nodeFactory.nullNode();
                            break;
                        default:
                            jsonNode_deserializeContainerNoRecursion = _deserializeRareScalar(jsonParser, deserializationContext);
                            break;
                    }
                } else {
                    jsonNode_deserializeContainerNoRecursion = _fromInt(jsonParser, deserializationContext, nodeFactory);
                }
                objectNode.set(strCurrentName, jsonNode_deserializeContainerNoRecursion);
            } else if (jsonNode instanceof ObjectNode) {
                if (jsonTokenNextToken == JsonToken.START_OBJECT) {
                    JsonNode jsonNodeUpdateObject = updateObject(jsonParser, deserializationContext, (ObjectNode) jsonNode, containerStack);
                    if (jsonNodeUpdateObject != jsonNode) {
                        objectNode.set(strCurrentName, jsonNodeUpdateObject);
                    }
                } else {
                    if (jsonTokenNextToken == null) {
                        jsonTokenNextToken = JsonToken.NOT_AVAILABLE;
                    }
                    iId = jsonTokenNextToken.id();
                    if (iId == 1) {
                        jsonNode_deserializeContainerNoRecursion = _deserializeContainerNoRecursion(jsonParser, deserializationContext, nodeFactory, containerStack, nodeFactory.objectNode());
                    } else if (iId == 3) {
                        jsonNode_deserializeContainerNoRecursion = _deserializeContainerNoRecursion(jsonParser, deserializationContext, nodeFactory, containerStack, nodeFactory.arrayNode());
                    } else if (iId == 6) {
                        jsonNode_deserializeContainerNoRecursion = nodeFactory.textNode(jsonParser.getText());
                    } else if (iId != 7) {
                        switch (iId) {
                            case 9:
                                jsonNode_deserializeContainerNoRecursion = nodeFactory.booleanNode(true);
                                break;
                            case 10:
                                jsonNode_deserializeContainerNoRecursion = nodeFactory.booleanNode(false);
                                break;
                            case 11:
                                jsonNode_deserializeContainerNoRecursion = nodeFactory.nullNode();
                                break;
                            default:
                                jsonNode_deserializeContainerNoRecursion = _deserializeRareScalar(jsonParser, deserializationContext);
                                break;
                        }
                    } else {
                        jsonNode_deserializeContainerNoRecursion = _fromInt(jsonParser, deserializationContext, nodeFactory);
                    }
                    objectNode.set(strCurrentName, jsonNode_deserializeContainerNoRecursion);
                }
            } else if ((jsonNode instanceof ArrayNode) && jsonTokenNextToken == JsonToken.START_ARRAY) {
                _deserializeContainerNoRecursion(jsonParser, deserializationContext, nodeFactory, containerStack, (ArrayNode) jsonNode);
            } else {
                if (jsonTokenNextToken == null) {
                    jsonTokenNextToken = JsonToken.NOT_AVAILABLE;
                }
                iId = jsonTokenNextToken.id();
                if (iId == 1) {
                    jsonNode_deserializeContainerNoRecursion = _deserializeContainerNoRecursion(jsonParser, deserializationContext, nodeFactory, containerStack, nodeFactory.objectNode());
                } else if (iId == 3) {
                    jsonNode_deserializeContainerNoRecursion = _deserializeContainerNoRecursion(jsonParser, deserializationContext, nodeFactory, containerStack, nodeFactory.arrayNode());
                } else if (iId == 6) {
                    jsonNode_deserializeContainerNoRecursion = nodeFactory.textNode(jsonParser.getText());
                } else if (iId != 7) {
                    switch (iId) {
                        case 9:
                            jsonNode_deserializeContainerNoRecursion = nodeFactory.booleanNode(true);
                            break;
                        case 10:
                            jsonNode_deserializeContainerNoRecursion = nodeFactory.booleanNode(false);
                            break;
                        case 11:
                            jsonNode_deserializeContainerNoRecursion = nodeFactory.nullNode();
                            break;
                        default:
                            jsonNode_deserializeContainerNoRecursion = _deserializeRareScalar(jsonParser, deserializationContext);
                            break;
                    }
                } else {
                    jsonNode_deserializeContainerNoRecursion = _fromInt(jsonParser, deserializationContext, nodeFactory);
                }
                objectNode.set(strCurrentName, jsonNode_deserializeContainerNoRecursion);
            }
            strCurrentName = jsonParser.nextFieldName();
        }
        return objectNode;
    }

    public final JsonNode _fromInt(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) throws IOException {
        JsonParser.NumberType numberType;
        int deserializationFeatures = deserializationContext.getDeserializationFeatures();
        if ((StdDeserializer.F_MASK_INT_COERCIONS & deserializationFeatures) != 0) {
            if (DeserializationFeature.USE_BIG_INTEGER_FOR_INTS.enabledIn(deserializationFeatures)) {
                numberType = JsonParser.NumberType.BIG_INTEGER;
            } else if (DeserializationFeature.USE_LONG_FOR_INTS.enabledIn(deserializationFeatures)) {
                numberType = JsonParser.NumberType.LONG;
            } else {
                numberType = jsonParser.getNumberType();
            }
        } else {
            numberType = jsonParser.getNumberType();
        }
        if (numberType == JsonParser.NumberType.INT) {
            return jsonNodeFactory.numberNode(jsonParser.getIntValue());
        }
        if (numberType == JsonParser.NumberType.LONG) {
            return jsonNodeFactory.numberNode(jsonParser.getLongValue());
        }
        return jsonNodeFactory.numberNode(jsonParser.getBigIntegerValue());
    }
}
