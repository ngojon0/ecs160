package javacson;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javacson.Annotations.CsonIgnore;
import javacson.Annotations.CsonName;

public class CsonObjectSerializer {

    public String serialize(List<Object> objects) {
        if (objects == null || objects.isEmpty()) {
            return ""; 
        }

        StringBuilder schemaBuilder = new StringBuilder();
        StringBuilder dataBuilder = new StringBuilder();
        Set<String> processedTypes = new HashSet<>();

        for (Object obj : objects) {
            processObject(obj, schemaBuilder, dataBuilder, processedTypes);
        }

        return schemaBuilder.toString() 
            + CsonCodepoints.CSON_SCHEMA_DATA_SEP 
            + dataBuilder.toString();
    }

    public String serialize(Object object) {
        return serialize(List.of(object));
    }

    private void processObject(Object obj, StringBuilder schemaBuilder, 
        StringBuilder dataBuilder, Set<String> processedTypes) {
        if (obj == null) {
            throw new CsonSerializationError("Null object cannot be serialized.");
        }

        String typeName = obj.getClass().getSimpleName();
        if (processedTypes.contains(typeName)) {
            return; // remove duplicates
        }

        processedTypes.add(typeName);
        schemaBuilder.append(CsonCodepoints.TYPE_DEF)
                .append(typeName);

        Field[] fields = obj.getClass().getFields();
        Arrays.sort(fields, Comparator.comparing(Field::getName));

        for (Field field : fields) {
            if (java.lang.reflect.Modifier.isStatic(field.getModifiers())) {
                continue; // skip static fields
            }

            if (field.isAnnotationPresent(CsonIgnore.class)) {
                continue; // skip fields marked with @CsonIgnore
            }

            String fieldName = field.getName();
            CsonName csonName = field.getAnnotation(CsonName.class);
            if (csonName != null) {
                fieldName = csonName.value();
            }

            String fieldType = getFieldType(field);
            schemaBuilder.append(CsonCodepoints.FIELD_DEF)
                    .append(fieldName)
                    .append(CsonCodepoints.FIELD_DEF_TYPE)
                    .append(fieldType);

        }

        dataBuilder.append(CsonCodepoints.OBJECT_VAL)
                .append(typeName);

        for (Field field : fields) { //redundant loop 
            if (field.isAnnotationPresent(CsonIgnore.class)) {
                continue; 
            }
            
            if (java.lang.reflect.Modifier.isStatic(field.getModifiers())) {
                continue; 
            }

            String fieldName = field.getName();
            CsonName csonName = field.getAnnotation(CsonName.class);
            if (csonName != null) {
                fieldName = csonName.value();
            }

            try {
                Object value = field.get(obj);
                String fieldValue = getFieldValue(value);
                dataBuilder.append(CsonCodepoints.FIELD_VAL)
                        .append(fieldValue);
            } catch (IllegalAccessException e) {
                throw new CsonSerializationError("Failed to access field value for serialization.");
            }
        }

    }


    private String getFieldType(Field field) {
        Class<?> fieldType = field.getType();
        if (fieldType == int.class || fieldType == Integer.class) {
            return "int32";
        } else if (fieldType == long.class || fieldType == Long.class) {
            return "int64";
        } else if (fieldType == float.class || fieldType == Float.class) {
            return "float32";
        } else if (fieldType == double.class || fieldType == Double.class) {
            return "float64";
        } else if (fieldType == boolean.class || fieldType == Boolean.class) {
            return "boolean";
        } else if (fieldType == String.class) {
            return "string";
        } else {
            throw new CsonSerializationError("Unsupported field type: " + fieldType.getName());
        }
    }

    private String getFieldValue(Object value) {
        if (value instanceof String) {
            return Util.escapeString((String) value);
        } else if (value instanceof Boolean) {
            return (Boolean) value ? CsonCodepoints.TRUE : CsonCodepoints.FALSE;
        } else {
            return value.toString(); 
        }
    }
}
