package com.poiji.bind.mapping;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.poiji.option.PoijiOptions;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PoijiDataFormatterTest {

    @Mock
    private PoijiOptions options;

    @InjectMocks
    private PoijiDataFormatter poijiDataFormatter;

    @BeforeEach
    void setup() {
        poijiDataFormatter = new PoijiDataFormatter(options);
    }

    @Test
    void testFormatRawCellContents_RawDataEnabled() {
        when(options.isRawData()).thenReturn(true);
        double value = 123.45;
        int formatIndex = 0;
        String formatString = "";
        boolean use1904Windowing = false;
        String result = poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing);
        assertEquals(NumberToTextConverter.toText(value), result);
    }

    @Test
    void testFormatRawCellContents_RawDataDisabled() {
        when(options.isRawData()).thenReturn(false);
        double value = 123.45;
        int formatIndex = 0;
        String formatString = "";
        boolean use1904Windowing = false;
        String result = poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing);
        assertEquals(new DataFormatter().formatRawCellContents(value, formatIndex, formatString, use1904Windowing), result);
    }

    @Test
    void testFormatRawCellContents_DateFormat() {
        when(options.isRawData()).thenReturn(true);
        double value = 123.45;
        int formatIndex = 14; // date format
        String formatString = "yyyy-MM-dd";
        boolean use1904Windowing = false;
        String result = poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing);
        assertEquals(new DataFormatter().formatRawCellContents(value, formatIndex, formatString, use1904Windowing), result);
    }

    @Test
    void testFormatRawCellContents_NullOptions() {
        PoijiDataFormatter poijiDataFormatter = new PoijiDataFormatter(null);
        assertThrows(NullPointerException.class, () -> poijiDataFormatter.formatRawCellContents(123.45, 0, "", false));
    }

    @Test
    void testFormatRawCellContents_NullFormatString() {
        when(options.isRawData()).thenReturn(true);
        double value = 123.45;
        int formatIndex = 0;
        String formatString = null;
        boolean use1904Windowing = false;
        String result = poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing);
        assertEquals(NumberToTextConverter.toText(value), result);
    }

    @Test
    void testFormatRawCellContents_EmptyFormatString() {
        when(options.isRawData()).thenReturn(true);
        double value = 123.45;
        int formatIndex = 0;
        String formatString = "";
        boolean use1904Windowing = false;
        String result = poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing);
        assertEquals(NumberToTextConverter.toText(value), result);
    }

    @Test
    void testFormatRawCellContents_ZeroValue() {
        when(options.isRawData()).thenReturn(true);
        double value = 0;
        int formatIndex = 0;
        String formatString = "";
        boolean use1904Windowing = false;
        String result = poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing);
        assertEquals(NumberToTextConverter.toText(value), result);
    }

    @Test
    void testFormatRawCellContents_NegativeValue() {
        when(options.isRawData()).thenReturn(true);
        double value = -123.45;
        int formatIndex = 0;
        String formatString = "";
        boolean use1904Windowing = false;
        String result = poijiDataFormatter.formatRawCellContents(value, formatIndex, formatString, use1904Windowing);
        assertEquals(NumberToTextConverter.toText(value), result);
    }
}