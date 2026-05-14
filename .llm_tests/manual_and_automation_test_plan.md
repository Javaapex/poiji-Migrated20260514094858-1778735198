**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Assert |
| --- | --- | --- |
| `DisableCellFormatXLS` | Annotation validation | `value()` returns `true` or `false` |
| `ExcelCell` | Annotation validation | `value()` returns valid column index, `mandatoryHeader()` and `mandatoryCell()` return `true` or `false` |
| `PoijiParser` | Parsing Excel data | Returns parsed data, throws exceptions on errors |
| `PoijiBinder` | Binding data to objects | Returns bound objects, throws exceptions on errors |

### Automated Test Plan

#### Integration/API Checks

* Verify Apache POI dependencies are correctly loaded
* Test Excel file parsing with various formats (xls, xlsx)
* Test data binding with different object types

#### Regression Suite

* Test `DisableCellFormatXLS` annotation with different values
* Test `ExcelCell` annotation with various column indices and header/cell requirements
* Test `PoijiParser` with different Excel file scenarios (empty, invalid, valid)
* Test `PoijiBinder` with different object types and data scenarios

### Manual Test Cases

#### Top User Flows

1. **Excel File Parsing**
 * Steps:
 1. Create an Excel file with sample data
 2. Use `PoijiParser` to parse the file
 3. Verify parsed data is correct
 * Expected Result: Parsed data matches sample data
2. **Data Binding**
 * Steps:
 1. Create an object with `ExcelCell` annotations
 2. Use `PoijiBinder` to bind data to the object
 3. Verify bound data is correct
 * Expected Result: Bound data matches sample data
3. **Disable Cell Format**
 * Steps:
 1. Create an object with `DisableCellFormatXLS` annotation
 2. Use `PoijiParser` to parse an Excel file with custom cell format
 3. Verify cell format is disabled
 * Expected Result: Cell format is disabled

### Version-Migration Focus

* Tests likely to break due to dependency/runtime version changes:
 * `Apache POI` dependencies (xls, xlsx parsing)
 * `Java XML` dependencies (XML parsing)
 * `Apache Commons Collections` dependencies (data binding)
 * `Java Reflection` dependencies (annotation processing)