package com.model.validations;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.model.exceptions.ModelException;

import java.io.IOException;

public class StrictIntegerDeserializer extends StdDeserializer<Integer> {


    public StrictIntegerDeserializer() {
        super(Integer.class);

    }

    @Override
    public Integer deserialize(JsonParser p, DeserializationContext ctxt) throws IOException, JacksonException {
        if (!p.hasToken(JsonToken.VALUE_NUMBER_INT)) {
            throw new JsonMappingException(p, ModelException.ID_MUST_BE + p.getText());
        }
        return p.getIntValue();
    }
}
