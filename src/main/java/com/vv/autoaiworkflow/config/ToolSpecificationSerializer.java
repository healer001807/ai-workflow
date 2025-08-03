package com.vv.autoaiworkflow.config;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import dev.langchain4j.agent.tool.ToolSpecification;

import java.io.IOException;

/**
 * @author kw
 * @program auto-ai-workflow
 * @description
 * @create 2025 - 08 - 03 17:26
 **/
public class ToolSpecificationSerializer extends StdSerializer<ToolSpecification> {
    public ToolSpecificationSerializer() {
        this(null);
    }

    public ToolSpecificationSerializer(Class<ToolSpecification> t) {
        super(t);
    }

    @Override
    public void serialize(ToolSpecification spec, JsonGenerator gen, SerializerProvider provider) throws IOException {
        // Implement your custom serialization logic
        gen.writeStartObject();
        gen.writeStringField("name", spec.name());
        gen.writeStringField("description", spec.description());

        gen.writeObjectFieldStart("parameters");
        gen.writeStringField("type", "object");

        gen.writeObjectFieldStart("properties");
        // 这里需要根据实际参数名调整
        gen.writeObjectFieldStart("days");
        gen.writeStringField("type", "integer");
        gen.writeEndObject();

        gen.writeEndObject(); // end properties

        gen.writeArrayFieldStart("required");
        gen.writeString("days");
        gen.writeEndArray();

        gen.writeEndObject(); // end parameters
        gen.writeEndObject();
    }
}
