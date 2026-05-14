```java
package com.poiji.util;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.poiji.annotation.ExcelCellRange;
import com.poiji.exception.IllegalCastException;
import com.poiji.exception.PoijiInstantiationException;
import org.apache.commons.collections4.MultiValuedMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static org.apache.commons.collections4.MultiValuedMapBuilder.nCopies;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ReflectUtilTest {

    @Mock
    private Class<?> type;

    @Mock
    private Map<String, Object> recordValues;

    @Mock
    private Field field;

    @Mock
    private Object instance;

    @Mock
    private Annotation annotation;

    @Mock
    private ExcelCellRange excelCellRange;

    @InjectMocks
    private ReflectUtil reflectUtil;

    @BeforeEach
    public void setup() {
        when(type.getDeclaredConstructor()).thenReturn(type);
        when(type.getDeclaredConstructor(any(Class[].class))).thenReturn(type);
        when(field.getAnnotation(ExcelCellRange.class)).thenReturn(excelCellRange);
        when(field.getAnnotation(any(Class.class))).thenReturn(annotation);
    }

    @Test
    public void testNewInstanceOf() {
        when(type.getDeclaredConstructor()).thenReturn(type);
        when(type.newInstance()).thenReturn(new Object());
        assertEquals(new Object(), reflectUtil.newInstanceOf(type));
    }

    @Test
    public void testNewInstanceOfThrowsPoijiInstantiationException() {
        when(type.getDeclaredConstructor()).thenThrow(new NoSuchMethodException());
        assertThrows(PoijiInstantiationException.class, () -> reflectUtil.newInstanceOf(type));
    }

    @Test
    public void testNewRecordInstance() {
        when(recordValues.get(any(String.class))).thenReturn("value");
        when(type.getDeclaredConstructor(any(Class[].class))).thenReturn(type);
        when(type.newInstance(any(Object[].class))).thenReturn(new Object());
        assertEquals(new Object(), reflectUtil.newRecordInstance(type, recordValues));
    }

    @Test
    public void testNewRecordInstanceThrowsPoijiInstantiationException() {
        when(recordValues.get(any(String.class))).thenReturn("value");
        when(type.getDeclaredConstructor(any(Class[].class))).thenThrow(new NoSuchMethodException());
        assertThrows(PoijiInstantiationException.class, () -> reflectUtil.newRecordInstance(type, recordValues));
    }

    @Test
    public void testIsRecord() {
        when(Class.class.getMethod("isRecord")).thenReturn(type.getMethod("isRecord"));
        when(type.isRecord()).thenReturn(true);
        assertEquals(true, reflectUtil.isRecord(type));
    }

    @Test
    public void testIsRecordReturnsFalse() {
        when(Class.class.getMethod("isRecord")).thenReturn(type.getMethod("isRecord"));
        when(type.isRecord()).thenReturn(false);
        assertEquals(false, reflectUtil.isRecord(type));
    }

    @Test
    public void testFindRecursivePoijiAnnotations() {
        when(type.getDeclaredFields()).thenReturn(new Field[]{field});
        when(field.getAnnotation(ExcelCellRange.class)).thenReturn(excelCellRange);
        when(field.getType().getDeclaredFields()).thenReturn(new Field[]{field});
        when(field.getType().getDeclaredFields()[0].getAnnotation(ExcelCellRange.class)).thenReturn(excelCellRange);
        assertEquals(2, reflectUtil.findRecursivePoijiAnnotations(type, ExcelCellRange.class).size());
    }

    @Test
    public void testSetFieldData() {
        when(field.setAccessible(any(Boolean.class))).thenReturn(true);
        when(field.set(any(Object.class), any(Object.class))).thenReturn(true);
        assertDoesNotThrow(() -> reflectUtil.setFieldData(field, "value", instance));
    }

    @Test
    public void testPutFieldMultiValueMapData() {
        when(field.setAccessible(any(Boolean.class))).thenReturn(true);
        when(field.get(any(Object.class))).thenReturn(new MultiValuedMap<String, Object>(nCopies(1, new ArrayList<>())));
        when(field.set(any(Object.class), any(Object.class))).thenReturn(true);
        assertDoesNotThrow(() -> reflectUtil.putFieldMultiValueMapData(field, "columnName", "value", instance));
    }
}
```